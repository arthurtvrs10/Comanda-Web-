$ErrorActionPreference='Stop'
Add-Type -AssemblyName System.Drawing
$root=Split-Path $PSScriptRoot -Parent
$folder=Join-Path $root 'docs/03-marca/comanda/identidade-v2-encontro'
New-Item -ItemType Directory -Path $folder -Force | Out-Null
$culture=[Globalization.CultureInfo]::InvariantCulture
function Outline([string]$text,[single]$size,[single]$x,[single]$y,[int]$style){
 $path=[Drawing.Drawing2D.GraphicsPath]::new();$font=[Drawing.FontFamily]::new('Segoe UI')
 $path.AddString($text,$font,$style,$size,[Drawing.PointF]::new($x,$y),[Drawing.StringFormat]::GenericTypographic)
 $points=$path.PathPoints;$types=$path.PathTypes;$b=[Text.StringBuilder]::new()
 for($i=0;$i -lt $points.Length;$i++){
  $kind=$types[$i] -band 7;$pt=$points[$i].X.ToString('0.###',$culture)+','+$points[$i].Y.ToString('0.###',$culture)
  if($kind -eq 0){[void]$b.Append('M'+$pt)}elseif($kind -eq 1){[void]$b.Append('L'+$pt)}elseif($kind -eq 3){
   $p2=$points[$i+1].X.ToString('0.###',$culture)+','+$points[$i+1].Y.ToString('0.###',$culture)
   $p3=$points[$i+2].X.ToString('0.###',$culture)+','+$points[$i+2].Y.ToString('0.###',$culture)
   [void]$b.Append('C'+$pt+' '+$p2+' '+$p3);$i+=2
  };if(($types[$i] -band 128) -ne 0){[void]$b.Append('Z')}
 };$font.Dispose();$path.Dispose();return $b.ToString()
}
$shape1='M32 96C32 60.65 60.65 32 96 32H160V80H104C90.75 80 80 90.75 80 104V160H32Z'
$shape2='M224 160C224 195.35 195.35 224 160 224H96V176H152C165.25 176 176 165.25 176 152V96H224Z'
$bridge='M96 112H160V144H96Z'
$word=Outline 'comanda' 110 276 34 1
$endorse=Outline 'by Varthex' 36 283 166 0
$solo=Outline 'comanda' 110 8 8 1
function SaveSvg($name,$view,$body){[IO.File]::WriteAllText((Join-Path $folder $name),('<svg xmlns="http://www.w3.org/2000/svg" viewBox="'+$view+'" role="img"><title>Comanda by Varthex — Encontro</title>'+ $body+'</svg>'),[Text.UTF8Encoding]::new($false))}
foreach($v in @(@{N='principal';C='#123E4A';A='#FF8A4C'},@{N='preta';C='#182C33';A='#182C33'},@{N='negativa';C='#FFFFFF';A='#FFFFFF'})){
 $symbol='<path fill="'+$v.C+'" d="'+$shape1+'"/><path fill="'+$v.C+'" d="'+$shape2+'"/><path fill="'+$v.A+'" d="'+$bridge+'"/>'
 $type='<g fill="'+$v.C+'"><path d="'+$word+'"/><path d="'+$endorse+'"/></g>'
 SaveSvg ('simbolo-'+$v.N+'.svg') '0 0 256 256' $symbol
 SaveSvg ('horizontal-'+$v.N+'.svg') '0 0 810 256' ($symbol+$type)
 SaveSvg ('vertical-'+$v.N+'.svg') '0 0 600 470' ('<g transform="translate(172 0)">'+$symbol+'</g><g fill="'+$v.C+'" transform="translate(-230 260)"><path d="'+$word+'"/><path d="'+$endorse+'"/></g>')
}
SaveSvg 'logotipo.svg' '0 0 530 155' ('<path fill="#123E4A" d="'+$solo+'"/>')
SaveSvg 'icone-app.svg' '0 0 256 256' ('<rect width="256" height="256" rx="52" fill="#123E4A"/><g transform="translate(26 26) scale(.8)"><path fill="#FFFFFF" d="'+$shape1+'"/><path fill="#FFFFFF" d="'+$shape2+'"/><path fill="#FF8A4C" d="'+$bridge+'"/></g>')
Copy-Item (Join-Path $folder 'horizontal-principal.svg') (Join-Path $root 'src/main/resources/static/brand.svg')
Write-Output $folder
