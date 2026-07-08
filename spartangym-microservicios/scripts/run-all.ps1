$ErrorActionPreference = "Stop"

$startScript = Join-Path $PSScriptRoot "start-spartangym.ps1"

& $startScript -Local
