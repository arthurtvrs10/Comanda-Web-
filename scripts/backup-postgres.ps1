param([Parameter(Mandatory=$true)][string]$Destination,[string]$PgDump='pg_dump')
$ErrorActionPreference='Stop'
if(-not $env:PGDATABASE -or -not $env:PGUSER){throw 'Configure PGHOST, PGPORT, PGDATABASE, PGUSER e autenticação via pgpass.'}
$folder=[IO.Path]::GetFullPath($Destination)
if(-not (Test-Path -LiteralPath $folder -PathType Container)){throw 'Crie e confira primeiro a pasta de destino em mídia separada.'}
$file=Join-Path $folder ('comanda-'+(Get-Date -Format 'yyyyMMdd-HHmmss')+'.dump')
if(Test-Path -LiteralPath $file){throw 'Arquivo já existe; nada foi sobrescrito.'}
& $PgDump --format=custom --no-owner --no-acl --file=$file
if($LASTEXITCODE -ne 0){throw 'Backup falhou. Não considere o arquivo parcial recuperável.'}
Get-FileHash -LiteralPath $file -Algorithm SHA256 | Format-List
Write-Output 'Backup criado. Faça o teste de restauração em um banco separado.'
