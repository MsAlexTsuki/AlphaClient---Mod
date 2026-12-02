$ErrorActionPreference = "Stop"

$projectUrl = "https://lescvpixttmmbnaluidd.supabase.co"
$bucket = "cosmetics"
$objectPath = "catalog.json"
$filePath = Join-Path $PSScriptRoot "..\src\main\resources\assets\alphastaffmod\cosmetics\catalog.json"
$filePath = [System.IO.Path]::GetFullPath($filePath)

if (-not (Test-Path -LiteralPath $filePath -PathType Leaf)) {
    throw "Cosmetics catalog not found: $filePath"
}

$catalog = Get-Content -LiteralPath $filePath -Raw | ConvertFrom-Json
foreach ($cosmetic in $catalog.cosmetics) {
    if ($cosmetic.animation) {
        if (-not $cosmetic.animation.frames -or $cosmetic.animation.frames.Count -lt 2) {
            throw "Animated cosmetic '$($cosmetic.id)' must contain at least two PNG frames."
        }
        foreach ($frame in $cosmetic.animation.frames) {
            if (-not $frame.EndsWith(".png", [System.StringComparison]::OrdinalIgnoreCase)) {
                throw "Animated cosmetic '$($cosmetic.id)' contains a non-PNG frame: $frame"
            }
        }
    }
}
$catalogText = Get-Content -LiteralPath $filePath -Raw
if ($catalogText -match '(?i)\.acape|"pack"|frameCount') {
    throw "The catalog still contains legacy packed-animation metadata."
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

$uploadUrl = "$projectUrl/storage/v1/object/$bucket/$objectPath"
$headers = @{
    apikey = $serviceKey
    Authorization = "Bearer $serviceKey"
    "x-upsert" = "true"
}

Write-Host "Uploading the PNG-frame cosmetics catalog ..."
Invoke-WebRequest -Uri $uploadUrl -Method Post -Headers $headers -ContentType "application/json" -InFile $filePath | Out-Null

$publicUrl = "$projectUrl/storage/v1/object/public/$bucket/$objectPath"
$verification = Invoke-WebRequest -Uri $publicUrl -Method Get -UseBasicParsing
$remoteCatalogText = $verification.Content
if ($verification.StatusCode -ne 200 -or $remoteCatalogText -match '(?i)\.acape|"pack"|frameCount') {
    throw "Supabase catalog verification failed: the public catalog is unavailable or still contains legacy packed-animation metadata."
}
$remoteCatalog = $remoteCatalogText | ConvertFrom-Json
if ($remoteCatalog.cosmetics.Count -ne $catalog.cosmetics.Count) {
    throw "Supabase catalog verification failed: cosmetic entry count does not match the local catalog."
}

Write-Host "Verified: the public cosmetics catalog now uses PNG frames only."
