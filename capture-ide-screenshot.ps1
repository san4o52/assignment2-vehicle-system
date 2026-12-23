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

$outputPath = Join-Path $PSScriptRoot 'docs\screenshots\program-output.png'
$bitmap = New-Object System.Drawing.Bitmap($width, $height)
$graphics = [System.Drawing.Graphics]::FromImage($bitmap)
try {
    $graphics.CopyFromScreen($rect.Left, $rect.Top, 0, 0, $bitmap.Size)
    $bitmap.Save($outputPath, [System.Drawing.Imaging.ImageFormat]::Png)
    Write-Output "Saved PowerShell window capture to $outputPath"
}
finally {
    $graphics.Dispose()
    $bitmap.Dispose()
}
