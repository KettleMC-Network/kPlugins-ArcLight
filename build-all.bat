@echo off
setlocal enableextensions
set "ROOT=%~dp0"
set "WRAPPER="

rem Try common wrapper locations
for %%D in ("kLanguage-master(1)\kLanguage-master" "kLoader-bukkit-master(1)\kLoader-bukkit-master" "kChat-master\kChat-master" "kEssentials-master(7)\kEssentials-master" ".") do (
  if exist "%ROOT%%%~D\gradlew.bat" (
    set "WRAPPER=%ROOT%%%~D\gradlew.bat"
    goto :RUN
  )
)

echo [build-all] No Gradle wrapper found. Install Gradle and run:
echo     gradle assembleAll
exit /b 1

:RUN
call "%WRAPPER%" -p "%ROOT%" assembleAll %*
endlocal
