param(
    [switch]$Local,
    [switch]$NoBuild,
    [int]$DockerTimeoutSeconds = 900
)

$ErrorActionPreference = "Stop"

$root = Split-Path -Parent $PSScriptRoot
$runDir = Join-Path $root ".run"
$logDir = Join-Path $runDir "logs"
$pidFile = Join-Path $runDir "local-pids.txt"

New-Item -ItemType Directory -Force -Path $runDir, $logDir | Out-Null

function Test-Command($name) {
    return [bool](Get-Command $name -ErrorAction SilentlyContinue)
}

function Use-JavaHome($javaHome) {
    if (-not $javaHome) {
        return $false
    }

    $javaExe = Join-Path $javaHome "bin\java.exe"
    if (Test-Path $javaExe) {
        $env:JAVA_HOME = $javaHome
        $env:Path = "$javaHome\bin;$env:Path"
        return $true
    }

    return $false
}

function Configure-Java {
    if (Test-Command "java") {
        return
    }

    $javaHome = [Environment]::GetEnvironmentVariable("JAVA_HOME", "Process")
    if (Use-JavaHome $javaHome) {
        return
    }

    $javaHome = [Environment]::GetEnvironmentVariable("JAVA_HOME", "User")
    if (Use-JavaHome $javaHome) {
        return
    }

    $javaHome = [Environment]::GetEnvironmentVariable("JAVA_HOME", "Machine")
    if (Use-JavaHome $javaHome) {
        return
    }

    $bundledCandidate = Join-Path $env:USERPROFILE ".jdks\jdk-21.0.11+10"
    [void](Use-JavaHome $bundledCandidate)
}

function Test-DockerReady {
    if (-not (Test-Command "docker")) {
        return $false
    }

    try {
        docker version --format "{{.Server.Version}}" 2>$null | Out-Null
        return ($LASTEXITCODE -eq 0)
    } catch {
        return $false
    }
}

function Test-Java21 {
    if (-not (Test-Command "java")) {
        return $false
    }

    try {
        $versionOutput = (& java -version 2>&1) -join " "
        return ($versionOutput -match 'version "21\.')
    } catch {
        return $false
    }
}

function Stop-DockerStack {
    Push-Location $root
    try {
        docker compose down *> $null
    } catch {
        Write-Host "No se pudo detener Docker Compose antes del fallback local."
    } finally {
        Pop-Location
    }
}

function Invoke-DockerComposeUp {
    $composeArgs = if ($NoBuild) {
        @("compose", "up", "-d")
    } else {
        @("compose", "up", "--build", "-d")
    }

    $process = Start-Process -FilePath "docker" `
        -ArgumentList $composeArgs `
        -WorkingDirectory $root `
        -WindowStyle Hidden `
        -PassThru

    if (-not $process.WaitForExit($DockerTimeoutSeconds * 1000)) {
        try {
            Stop-Process -Id $process.Id -Force
        } catch {
            Write-Host "No se pudo detener el proceso de Docker Compose."
        }

        Write-Host "Docker Compose no termino en $DockerTimeoutSeconds segundos. Se usara el modo local con H2."
        return $false
    }

    return ($process.ExitCode -eq 0)
}

function Wait-Http($url, $seconds) {
    $limit = (Get-Date).AddSeconds($seconds)
    while ((Get-Date) -lt $limit) {
        try {
            $response = Invoke-WebRequest -UseBasicParsing -Uri $url -TimeoutSec 5
            if ($response.StatusCode -ge 200 -and $response.StatusCode -lt 500) {
                return $true
            }
        } catch {
            Start-Sleep -Seconds 3
        }
    }

    return $false
}

function Assert-ProjectPortsAvailable {
    $ports = @(8080, 8081, 8082, 8083, 8084, 8085, 8086, 8087, 8088, 8089, 8090, 8761)
    $conflicts = Get-NetTCPConnection -State Listen -ErrorAction SilentlyContinue |
        Where-Object { $ports -contains $_.LocalPort }

    if (-not $conflicts) {
        return
    }

    $details = $conflicts | ForEach-Object {
        $process = Get-Process -Id $_.OwningProcess -ErrorAction SilentlyContinue
        $name = if ($process) { $process.ProcessName } else { "PID $($_.OwningProcess)" }
        "puerto $($_.LocalPort): $name"
    }

    throw "Hay puertos ocupados. Ejecuta stop-spartangym.cmd si SpartanGym ya estaba iniciado o cierra el programa indicado: $($details -join ', ')"
}

function Test-DockerPortsAvailable {
    $ports = @(8080, 8081, 8082, 8083, 8084, 8085, 8086, 8087, 8088, 8089, 8090, 8761, 3306)
    $conflicts = Get-NetTCPConnection -State Listen -ErrorAction SilentlyContinue |
        Where-Object { $ports -contains $_.LocalPort }

    if (-not $conflicts) {
        return $true
    }

    $details = $conflicts | ForEach-Object {
        $process = Get-Process -Id $_.OwningProcess -ErrorAction SilentlyContinue
        $name = if ($process) { $process.ProcessName } else { "PID $($_.OwningProcess)" }
        "puerto $($_.LocalPort): $name"
    }

    Write-Host "Docker no puede iniciar porque hay puertos ocupados: $($details -join ', ')"
    return $false
}

function Start-WithDocker {
    if (-not (Test-DockerReady)) {
        Write-Host "Docker no esta disponible. Se usara el modo local con H2."
        return $false
    }

    Stop-DockerStack

    if (-not (Test-DockerPortsAvailable)) {
        Write-Host "Se usara el modo local con H2."
        return $false
    }

    Write-Host "Iniciando SpartanGym con Docker Compose..."
    Push-Location $root
    try {
        if (-not (Invoke-DockerComposeUp)) {
            Write-Host "Docker Compose fallo. Se usara el modo local con H2."
            Stop-DockerStack
            return $false
        }
    } catch {
        Write-Host "Docker Compose no pudo ejecutarse. Se usara el modo local con H2."
        Stop-DockerStack
        return $false
    } finally {
        Pop-Location
    }

    if (Wait-Http "http://localhost:8090/swagger-ui.html" 600) {
        Write-Host "SpartanGym esta funcionando con Docker."
        Write-Host "Swagger: http://localhost:8090/swagger-ui.html"
        Write-Host "Eureka:  http://localhost:8761"
        return $true
    }

    Write-Host "Docker inicio contenedores, pero el Gateway no respondio a tiempo."
    Stop-DockerStack
    return $false
}

function Start-LocalService($service, $delaySeconds) {
    $servicePath = Join-Path $root $service
    $logPath = Join-Path $logDir "$service.log"

    $command = "cd '$servicePath'; `$env:SPRING_PROFILES_ACTIVE='local'; mvn spring-boot:run *> '$logPath'"
    $process = Start-Process powershell.exe -WindowStyle Hidden -PassThru -ArgumentList @(
        "-NoProfile",
        "-ExecutionPolicy",
        "Bypass",
        "-Command",
        $command
    )

    Add-Content -Path $pidFile -Value $process.Id
    Write-Host "Iniciado $service. Log: $logPath"
    Start-Sleep -Seconds $delaySeconds
}

function Start-WithLocalH2 {
    Configure-Java
    Assert-ProjectPortsAvailable

    if (-not (Test-Java21)) {
        throw "Java 21 no esta disponible. Para modo local instala JDK 21 o usa Docker Desktop."
    }

    if (-not (Test-Command "mvn")) {
        throw "Maven no esta disponible. Para modo local instala Maven o usa Docker Desktop."
    }

    if (Test-Path $pidFile) {
        Remove-Item $pidFile -Force
    }

    Write-Host "Iniciando SpartanGym en modo local con H2..."

    Start-LocalService "eureka-server" 20

    $services = @(
        "autentificacion",
        "clase",
        "inventario",
        "finanzas",
        "planes",
        "rutinas",
        "asistencia",
        "reservas",
        "notificaciones",
        "resenas",
        "api-gateway"
    )

    foreach ($service in $services) {
        $delay = if ($service -eq "api-gateway") { 10 } else { 3 }
        Start-LocalService $service $delay
    }

    if (Wait-Http "http://localhost:8090/swagger-ui.html" 180) {
        Write-Host "SpartanGym esta funcionando en modo local con H2."
        Write-Host "Swagger: http://localhost:8090/swagger-ui.html"
        Write-Host "Eureka:  http://localhost:8761"
        return
    }

    Write-Host "El modo local inicio procesos, pero el Gateway no respondio a tiempo."
    Write-Host "Revisa logs en: $logDir"
}

if (-not $Local) {
    $dockerOk = Start-WithDocker
    if ($dockerOk) {
        exit 0
    }
}

Start-WithLocalH2
