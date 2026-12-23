Add-Type -AssemblyName System.Drawing
Add-Type @'
using System;
using System.Runtime.InteropServices;
public static class ScreenshotWindow {
    [StructLayout(LayoutKind.Sequential)]
    public struct RECT { public int Left, Top, Right, Bottom; }
    [DllImport("user32.dll")] public static extern IntPtr GetForegroundWindow();
    [DllImport("user32.dll")] public static extern bool GetWindowRect(IntPtr hWnd, out RECT rect);
}
'@

$windowHandle = [ScreenshotWindow]::GetForegroundWindow()
if ($windowHandle -eq [IntPtr]::Zero) {
    throw 'No foreground window is available. Bring the PowerShell window to the front and try again.'
}

$rect = New-Object ScreenshotWindow+RECT
if (-not [ScreenshotWindow]::GetWindowRect($windowHandle, [ref]$rect)) {
    throw 'Could not read the foreground window bounds.'
}

$width = $rect.Right - $rect.Left
$height = $rect.Bottom - $rect.Top
if ($width -le 0 -or $height -le 0) {
    throw 'The foreground window has invalid dimensions.'
}

$screenshotsDirectory = Join-Path $PSScriptRoot 'docs\screenshots'
$fullCapturePath = Join-Path $screenshotsDirectory 'idea-with-output.png'
$outputPath = Join-Path $screenshotsDirectory 'program-output.png'
$bitmap = New-Object System.Drawing.Bitmap($width, $height)
$graphics = [System.Drawing.Graphics]::FromImage($bitmap)
$terminalBitmap = $null
$terminalGraphics = $null
try {
    $graphics.CopyFromScreen($rect.Left, $rect.Top, 0, 0, $bitmap.Size)
    $bitmap.Save($fullCapturePath, [System.Drawing.Imaging.ImageFormat]::Png)

    # The project is shown full-screen with the terminal panel in its lower half.
    # Save a clean close-up for easy reading, plus the full IDEA context above.
    $cropX = [int][Math]::Round($width * 0.056)
    $cropY = [int][Math]::Round($height * 0.431)
    $cropWidth = $width - $cropX - 5
    $cropHeight = [int][Math]::Round($height * 0.51)
    $crop = [System.Drawing.Rectangle]::new($cropX, $cropY, $cropWidth, $cropHeight)
    $scaledWidth = [int][Math]::Round($cropWidth * 1.5)
    $scaledHeight = [int][Math]::Round($cropHeight * 1.5)
    $terminalBitmap = [System.Drawing.Bitmap]::new($scaledWidth, $scaledHeight)
    $terminalGraphics = [System.Drawing.Graphics]::FromImage($terminalBitmap)
    $terminalGraphics.InterpolationMode = [System.Drawing.Drawing2D.InterpolationMode]::HighQualityBicubic
    $destination = [System.Drawing.Rectangle]::new(0, 0, $terminalBitmap.Width, $terminalBitmap.Height)
    $terminalGraphics.DrawImage($bitmap, $destination, $crop, [System.Drawing.GraphicsUnit]::Pixel)
    $terminalBitmap.Save($outputPath, [System.Drawing.Imaging.ImageFormat]::Png)
    Write-Output "Saved PowerShell terminal screenshot to $outputPath"
    Write-Output "Saved full IDE screenshot to $fullCapturePath"
}
finally {
    if ($terminalGraphics) { $terminalGraphics.Dispose() }
    if ($terminalBitmap) { $terminalBitmap.Dispose() }
    $graphics.Dispose()
    $bitmap.Dispose()
}
