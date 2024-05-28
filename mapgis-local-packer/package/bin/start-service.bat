@echo off

cd /d %~dp0

for /f "delims=" %%i in ('get-port.bat') do set APPLICATION_PORT=%%i

prunsrv.exe "//ES//MapGIS Boot %APPLICATION_PORT%"