param([switch]$Pilot)
$ErrorActionPreference='Stop'
Set-Location (Split-Path $PSScriptRoot -Parent)
if(-not $env:JAVA_HOME){$jdk=Get-ChildItem 'C:\Program Files\Java' -Directory -ErrorAction SilentlyContinue | Where-Object Name -Like 'jdk-21*' | Select-Object -First 1;if($jdk){$env:JAVA_HOME=$jdk.FullName}}
$java=if($env:JAVA_HOME){Join-Path $env:JAVA_HOME 'bin\java.exe'}else{'java'}
if(-not (Test-Path 'target\comanda-0.1.0.jar')){throw 'Execute scripts\build.ps1 antes de iniciar.'}
if(-not $env:COMANDA_ADMIN_PASSWORD){$secure=Read-Host 'Senha inicial do proprietário (mínimo 12 caracteres; só usada na primeira inicialização)' -AsSecureString;$ptr=[Runtime.InteropServices.Marshal]::SecureStringToBSTR($secure);try{$env:COMANDA_ADMIN_PASSWORD=[Runtime.InteropServices.Marshal]::PtrToStringBSTR($ptr)}finally{[Runtime.InteropServices.Marshal]::ZeroFreeBSTR($ptr)}}
try{if($Pilot){& $java -jar target\comanda-0.1.0.jar '--spring.profiles.active=pilot'}else{& $java -jar target\comanda-0.1.0.jar}}finally{Remove-Item Env:\COMANDA_ADMIN_PASSWORD -ErrorAction SilentlyContinue}
