$ErrorActionPreference = "Stop"

$root = (Split-Path -Parent $PSScriptRoot).ToLowerInvariant()
$ports = @(8080, 8081, 8082, 8083, 8084, 8085, 8086, 8087, 8088, 8089, 8090, 8761)
$processIds = New-Object System.Collections.Generic.HashSet[int]

Get-CimInstance Win32_Process |
    Where-Object {
        $_.Name -eq "java.exe" -and
        $_.CommandLine -and
        $_.CommandLine.ToLowerInvariant().Contains($root)
    } |
    ForEach-Object {
        [void]$processIds.Add([int]$_.ProcessId)
    }

Get-NetTCPConnection -State Listen -ErrorAction SilentlyContinue |
    Where-Object { $ports -contains $_.LocalPort } |
    ForEach-Object {
        [void]$processIds.Add([int]$_.OwningProcess)
    }

foreach ($processId in $processIds) {
    try {
        Stop-Process -Id $processId -Force
        Write-Host "Proceso detenido: $processId"
    } catch {
        Write-Host "No se pudo detener el proceso ${processId}: $($_.Exception.Message)"
    }
}
