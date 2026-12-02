param([Parameter(Mandatory=$true)][string]$Backup,[Parameter(Mandatory=$true)][ValidatePattern('^comanda_restore_[a-z0-9_]+$')][string]$NewDatabase,[string]$Createdb='createdb',[string]$PgRestore='pg_restore')
$ErrorActionPreference='Stop'
if(-not(Test-Path -LiteralPath $Backup -PathType Leaf)){throw 'Backup não encontrado.'}
# createdb fails when the database already exists; never overwrite a live database.
& $Createdb $NewDatabase
if($LASTEXITCODE -ne 0){throw 'Banco não foi criado. Restauração cancelada para preservar os dados existentes.'}
& $PgRestore --exit-on-error --no-owner --no-acl --dbname=$NewDatabase $Backup
if($LASTEXITCODE -ne 0){throw 'Restauração falhou. Preserve o banco de teste para diagnóstico.'}
Write-Output ('Restauração concluída em '+$NewDatabase+'. Compare contagem, totais, pedidos, usuários e auditoria antes de aprovar.')
