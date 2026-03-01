Opt("WinTitleMatchMode", 2)
Opt("MouseCoordMode", 1) ; Absolute screen coordinates

; -----------------------------
; WAIT FOR OPEN DIALOG
; -----------------------------
WinWaitActive("Open")
Sleep(1000)

; -----------------------------
; DRAG FILE ICON
; (Use AutoIt Window Info Tool
;  to capture these coordinates)
; -----------------------------
$fileX = 720
$fileY = 420

MouseMove($fileX, $fileY, 10)
Sleep(300)

MouseDown("left")
Sleep(600)

; Small move to simulate drag
MouseMove($fileX + 80, $fileY + 20, 10)
Sleep(600)

MouseUp("left")
Sleep(800)

; -----------------------------
; CLICK OPEN BUTTON
; -----------------------------
$openX = 980
$openY = 660

MouseMove($openX, $openY, 10)
Sleep(300)
MouseClick("left")
Can you simplify script