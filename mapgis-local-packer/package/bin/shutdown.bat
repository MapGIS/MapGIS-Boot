@echo off

cd /d %~dp0

for /f "delims=" %%i in ('get-port.bat') do set APPLICATION_PORT=%%i

taskkill /f /t /fi "windowtitle eq mapgis-server-%APPLICATION_PORT%"

pause