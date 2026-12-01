$ErrorActionPreference = "Stop"

$projectUrl = "https://lescvpixttmmbnaluidd.supabase.co"
$bucket = "cosmetics"
$objectPath = "models/cape.obj"
$filePath = Join-Path $PSScriptRoot "..\src\main\resources\assets\alphastaffmod\cosmetics\models\cape.obj"
$filePath = [System.IO.Path]::GetFullPath($filePath)

if (-not (Test-Path -LiteralPath $filePath -PathType Leaf)) {
    throw "Cape model not found: $filePath"
}

$serviceKey = $env:SUPABASE_SERVICE_ROLE_KEY
if ([string]::IsNullOrWhiteSpace($serviceKey)) {
    $secureKey = Read-Host "Supabase service_role key (input is hidden)" -AsSecureString
    $pointer = [Runtime.InteropServices.Marshal]::SecureStringToBSTR($secureKey)
    try {
        $serviceKey = [Runtime.InteropServices.Marshal]::PtrToStringBSTR($pointer)
    }
    finally {
        [Runtime.InteropServices.Marshal]::ZeroFreeBSTR($pointer)
    }
}

if ([string]::IsNullOrWhiteSpace($serviceKey)) {
    throw "A Supabase service_role key is required for Storage upload."
}

$encodedPath = (($objectPath -split "/") | ForEach-Object {
    [Uri]::EscapeDataString($_)
}) -join "/"

$uploadUrl = "$projectUrl/storage/v1/object/$bucket/$encodedPath"
$headers = @{
    apikey = $serviceKey
    Authorization = "Bearer $serviceKey"
    "x-upsert" = "true"
}

Write-Host "Uploading $objectPath ..."
Invoke-WebRequest -Uri $uploadUrl -Method Post -Headers $headers -ContentType "application/octet-stream" -InFile $filePath | Out-Null

$publicUrl = "$projectUrl/storage/v1/object/public/$bucket/$encodedPath"
$verification = Invoke-WebRequest -Uri $publicUrl -Method Get -UseBasicParsing
$localLength = (Get-Item -LiteralPath $filePath).Length
$remoteLength = $verification.RawContentLength

if ($verification.StatusCode -ne 200 -or $remoteLength -ne $localLength) {
    throw "Upload verification failed. Local bytes: $localLength; downloaded bytes: $remoteLength."
}

Write-Host "Verified: $objectPath ($localLength bytes) is publicly downloadable from Supabase Storage."
