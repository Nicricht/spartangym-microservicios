$ErrorActionPreference = "Stop"

$root = (Split-Path -Parent $PSScriptRoot).ToLowerInvariant()
$rootPath = Split-Path -Parent $PSScriptRoot
$pidFile = Join-Path $rootPath ".run\local-pids.txt"
$processIds = New-Object System.Collections.Generic.HashSet[int]

if (Get-Command docker -ErrorAction SilentlyContinue) {
    Push-Location $rootPath
    try {
        docker compose down
    } catch {
        Write-Host "Docker Compose no estaba activo o no se pudo detener: $($_.Exception.Message)"
    } finally {
        Pop-Location
    }
}

if (Test-Path $pidFile) {
    Get-Content $pidFile |
        Where-Object { $_ -match '^\d+$' } |
        ForEach-Object {
            [void]$processIds.Add([int]$_)
        }
}

Get-CimInstance Win32_Process |
    Where-Object {
        $_.Name -eq "java.exe" -and
        $_.CommandLine -and
        $_.CommandLine.ToLowerInvariant().Contains($root)
    } |
    ForEach-Object {
        [void]$processIds.Add([int]$_.ProcessId)
    }

$projectPorts = @(8080, 8081, 8082, 8083, 8084, 8085, 8086, 8087, 8088, 8089, 8090, 8761)
Get-NetTCPConnection -State Listen -ErrorAction SilentlyContinue |
    Where-Object { $projectPorts -contains $_.LocalPort } |
    ForEach-Object {
        $process = Get-Process -Id $_.OwningProcess -ErrorAction SilentlyContinue
        if ($process -and $process.ProcessName -eq "java") {
            [void]$processIds.Add([int]$_.OwningProcess)
        }
    }

foreach ($processId in $processIds) {
    try {
        Stop-Process -Id $processId -Force
        Write-Host "Proceso detenido: $processId"
    } catch {
        Write-Host "No se pudo detener el proceso ${processId}: $($_.Exception.Message)"
    }
}

if (Test-Path $pidFile) {
    Remove-Item $pidFile -Force
}
