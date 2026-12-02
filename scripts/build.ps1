param([switch]$Offline)
$ErrorActionPreference='Stop'
Set-Location (Split-Path $PSScriptRoot -Parent)
if(-not $env:JAVA_HOME){$jdk=Get-ChildItem 'C:\Program Files\Java' -Directory -ErrorAction SilentlyContinue | Where-Object Name -Like 'jdk-21*' | Select-Object -First 1;if($jdk){$env:JAVA_HOME=$jdk.FullName}}
$maven=Get-Command mvn.cmd -ErrorAction SilentlyContinue
if($maven){$mvnPath=$maven.Source}else{$cached=Get-ChildItem (Join-Path $env:USERPROFILE '.m2\wrapper\dists') -Filter mvn.cmd -Recurse -ErrorAction SilentlyContinue | Select-Object -First 1;$mvnPath=$cached.FullName}
if(-not $mvnPath){throw 'Instale Maven 3.6.3 ou posterior e configure-o no PATH.'}
$arguments=@('clean','verify');if($Offline){$arguments=@('-o')+$arguments}
& $mvnPath @arguments
if($LASTEXITCODE -ne 0){throw 'Build ou testes falharam. Consulte a saída acima.'}
Write-Output 'Pacote gerado em target\comanda-0.1.0.jar'
