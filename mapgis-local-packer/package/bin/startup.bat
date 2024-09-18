@echo off

cd /d %~dp0

for /f "delims=" %%i in ('get-port.bat') do set APPLICATION_PORT=%%i

set LIBS=^
  mapgis-server

for /d %%l in (%LIBS%) do (
  start cmd /c "title %%l-%APPLICATION_PORT%&& startup-server.bat %%l"
)