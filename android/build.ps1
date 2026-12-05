$ErrorActionPreference='Stop'
$root=$PSScriptRoot
$sdk=Join-Path $env:LOCALAPPDATA 'Android/Sdk'
$bt=Join-Path $sdk 'build-tools/36.0.0'
$jar=Join-Path $sdk 'platforms/android-36/android.jar'
$out=Join-Path $root 'build'
foreach($dir in @('classes','dex','res/drawable-nodpi')){New-Item -ItemType Directory -Force (Join-Path $out $dir) | Out-Null}
Copy-Item "$root/../public/icon-192.png" "$out/res/drawable-nodpi/shield.png" -Force
function run($exe,$arguments){& $exe @arguments; if($LASTEXITCODE -ne 0){throw "Build failed at $exe"}}
run "$bt/aapt2.exe" @('compile','--dir',"$out/res",'-o',"$out/res.zip")
run "$bt/aapt2.exe" @('link','-I',$jar,'--manifest',"$root/AndroidManifest.xml",'-o',"$out/base.apk","$out/res.zip")
run javac (@('-source','8','-target','8','-encoding','UTF-8','-classpath',$jar,'-d',"$out/classes") + @(Get-ChildItem "$root/java/*.java" | ForEach-Object FullName))
run jar @('cf',"$out/classes.jar",'-C',"$out/classes",'.')
run "$bt/d8.bat" @('--lib',$jar,'--min-api','26','--output',"$out/dex","$out/classes.jar")
Push-Location "$out/dex"
try {run "$bt/aapt.exe" @('add',"$out/base.apk",'classes.dex')}finally{Pop-Location}
run "$bt/zipalign.exe" @('-f','4',"$out/base.apk","$out/aligned.apk")
run "$bt/apksigner.bat" @('sign','--ks',"$env:USERPROFILE/.android/debug.keystore",'--ks-pass','pass:android','--key-pass','pass:android','--out',"$root/FraudShield.apk","$out/aligned.apk")
run "$bt/apksigner.bat" @('verify','--verbose',"$root/FraudShield.apk")
