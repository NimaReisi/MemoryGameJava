@echo off
set JDK="C:\Program Files\Java\jdk-23"

%JDK%\bin\jpackage.exe ^
--type exe ^
--name MemoryGame ^
--input target ^
--main-jar MemoryGame-1.0-SNAPSHOT.jar ^
--main-class com.example.memorygame.AppLauncher ^
--runtime-image target\app ^
--dest dist ^
--win-shortcut ^
--win-menu

pause