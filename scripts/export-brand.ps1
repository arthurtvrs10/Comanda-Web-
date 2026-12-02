$ErrorActionPreference='Stop'
Add-Type -AssemblyName System.Drawing
$root=Split-Path $PSScriptRoot -Parent
$folder=Join-Path $root 'docs\03-marca\comanda\identidade-v1'
New-Item -ItemType Directory -Path $folder -Force | Out-Null
$culture=[Globalization.CultureInfo]::InvariantCulture
function Outline([string]$text,[single]$size,[single]$x,[single]$y,[int]$style){
 $path=[Drawing.Drawing2D.GraphicsPath]::new()
 $font=[Drawing.FontFamily]::new('Segoe UI')
 $path.AddString($text,$font,$style,$size,[Drawing.PointF]::new($x,$y),[Drawing.StringFormat]::GenericTypographic)
 $points=$path.PathPoints;$types=$path.PathTypes;$builder=[Text.StringBuilder]::new()
 for($i=0;$i -lt $points.Length;$i++){
  $kind=$types[$i] -band 7
  $point=$points[$i].X.ToString('0.###',$culture)+','+$points[$i].Y.ToString('0.###',$culture)
  if($kind -eq 0){[void]$builder.Append('M'+$point)}elseif($kind -eq 1){[void]$builder.Append('L'+$point)}elseif($kind -eq 3){
   $p2=$points[$i+1].X.ToString('0.###',$culture)+','+$points[$i+1].Y.ToString('0.###',$culture)
   $p3=$points[$i+2].X.ToString('0.###',$culture)+','+$points[$i+2].Y.ToString('0.###',$culture)
   [void]$builder.Append('C'+$point+' '+$p2+' '+$p3);$i+=2
  }
  if(($types[$i] -band 128) -ne 0){[void]$builder.Append('Z')}
 }
 $font.Dispose();$path.Dispose();return $builder.ToString()
}
$word=Outline 'comanda' 39 77 13 1
$endorse=Outline 'by Varthex' 15 80 60 0
foreach($variant in @(@{Name='principal';Ink='#123E4A';Accent='#FF8A4C'},@{Name='monocromatica';Ink='#182C33';Accent='#182C33'},@{Name='negativa';Ink='#FFFFFF';Accent='#FFFFFF'})){
 $svg='<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 300 90" role="img"><title>Comanda by Varthex</title><g fill="none" stroke="'+$variant.Ink+'" stroke-width="8" stroke-linecap="round"><path d="M48 22a25 25 0 1 0 0 38"/><path d="M33 40h28" stroke="'+$variant.Accent+'"/></g><g fill="'+$variant.Ink+'"><path d="'+$word+'"/><path d="'+$endorse+'"/></g></svg>'
 [IO.File]::WriteAllText((Join-Path $folder ('comanda-'+$variant.Name+'.svg')),$svg,[Text.UTF8Encoding]::new($false))
}
$symbol='<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 80 80"><title>Símbolo Comanda</title><g fill="none" stroke="#123E4A" stroke-width="8" stroke-linecap="round"><path d="M48 22a25 25 0 1 0 0 38"/><path d="M33 40h28" stroke="#FF8A4C"/></g></svg>'
[IO.File]::WriteAllText((Join-Path $folder 'simbolo.svg'),$symbol,[Text.UTF8Encoding]::new($false))
Copy-Item -LiteralPath (Join-Path $folder 'comanda-principal.svg') -Destination (Join-Path $root 'src\main\resources\static\brand.svg')
Write-Output ('SVGs em contornos: '+$folder)
