Opt("WinTitleMatchMode", 2)
Opt("MouseCoordMode", 1) ; Absolute screen coordinates

; Wait for open dialog
WinWaitActive("Open")
Sleep(800)


; Click on desktop folder
MouseClick("left", 702,220,2);2=double click
Sleep(1000)


; click and drag src x,y  and des x,y time 
MouseClickDrag("left",384,360,294,410, 20)
Sleep(600)

;click on open button using x,y coordinate
MouseClick("left",926,450)