$ErrorActionPreference = "Stop"

$root = Split-Path -Parent $PSScriptRoot
$javaHome = [Environment]::GetEnvironmentVariable("JAVA_HOME", "User")

if (-not $javaHome) {
    $javaHome = "C:\Users\usuario\.jdks\jdk-21.0.11+10"
}

$env:JAVA_HOME = $javaHome
$env:Path = "$javaHome\bin;$env:Path"

$services = @(
    "eureka-server",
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
    $path = Join-Path $root $service
    $delaySeconds = if ($service -eq "eureka-server") { 20 } else { 2 }

    Start-Process powershell.exe -ArgumentList @(
        "-NoExit",
        "-Command",
        "cd '$path'; `$env:JAVA_HOME='$javaHome'; `$env:Path='$javaHome\bin;' + `$env:Path; mvn spring-boot:run"
    )

    Start-Sleep -Seconds $delaySeconds
}
