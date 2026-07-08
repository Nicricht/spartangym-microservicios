$ErrorActionPreference = "Stop"

$checks = @(
    @{ Name = "Swagger Gateway"; Url = "http://localhost:8090/swagger-ui.html" },
    @{ Name = "Eureka"; Url = "http://localhost:8761" },
    @{ Name = "Planes API"; Url = "http://localhost:8090/api/v1/planes" },
    @{ Name = "OpenAPI autentificacion"; Url = "http://localhost:8090/openapi/autentificacion" },
    @{ Name = "OpenAPI clase"; Url = "http://localhost:8090/openapi/clase" },
    @{ Name = "OpenAPI inventario"; Url = "http://localhost:8090/openapi/inventario" },
    @{ Name = "OpenAPI finanzas"; Url = "http://localhost:8090/openapi/finanzas" },
    @{ Name = "OpenAPI planes"; Url = "http://localhost:8090/openapi/planes" },
    @{ Name = "OpenAPI rutinas"; Url = "http://localhost:8090/openapi/rutinas" },
    @{ Name = "OpenAPI asistencia"; Url = "http://localhost:8090/openapi/asistencia" },
    @{ Name = "OpenAPI reservas"; Url = "http://localhost:8090/openapi/reservas" },
    @{ Name = "OpenAPI notificaciones"; Url = "http://localhost:8090/openapi/notificaciones" },
    @{ Name = "OpenAPI resenas"; Url = "http://localhost:8090/openapi/resenas" }
)

$failed = $false

foreach ($check in $checks) {
    try {
        $response = Invoke-WebRequest -UseBasicParsing -Uri $check.Url -TimeoutSec 20
        Write-Host ("OK   {0} -> {1}" -f $check.Name, $response.StatusCode)
    } catch {
        $failed = $true
        Write-Host ("FAIL {0} -> {1}" -f $check.Name, $_.Exception.Message)
    }
}

if ($failed) {
    exit 1
}

Write-Host "Verificacion finalizada correctamente."
