$ErrorActionPreference = 'Stop'
Set-Location $PSScriptRoot

$outputDirectory = Join-Path $PSScriptRoot 'out'
New-Item -ItemType Directory -Force -Path $outputDirectory | Out-Null
$sourceFiles = Get-ChildItem -LiteralPath (Join-Path $PSScriptRoot 'src') -Filter '*.java' | ForEach-Object { $_.FullName }
if ($sourceFiles.Count -eq 0) {
    throw 'No Java source files were found in src.'
}

& javac -d $outputDirectory @sourceFiles
if ($LASTEXITCODE -ne 0) {
    throw 'Java compilation failed.'
}

& java -cp $outputDirectory Main
if ($LASTEXITCODE -ne 0) {
    throw 'The Vehicle Management System did not run successfully.'
}

Start-Sleep -Milliseconds 500
& (Join-Path $PSScriptRoot 'capture-ide-screenshot.ps1')
Read-Host 'Press Enter to close this PowerShell window'
