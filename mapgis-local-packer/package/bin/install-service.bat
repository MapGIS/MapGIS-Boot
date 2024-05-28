@echo off

cd /d %~dp0

for /f "delims=" %%i in ('get-port.bat') do set APPLICATION_PORT=%%i

cd ../
SET HOME_DIR=%cd%
SET "SERVICE_NAME=MapGIS Boot %APPLICATION_PORT%"

@echo on

"%HOME_DIR%\bin\prunsrv.exe" "//IS//%SERVICE_NAME%" ^
--DisplayName="%SERVICE_NAME%" ^
--Description="%SERVICE_NAME%" ^
--Startup=auto ^
--StartMode=exe ^
--StartPath="%HOME_DIR%" ^
--StartImage="%HOME_DIR%\bin\startup.bat" ^
--StartParams= ^
--StopPath="%HOME_DIR%"\ ^
--StopImage="%HOME_DIR%\bin\shutdown-service.bat" ^
--StopParams= ^
--StopMode=exe ^
--StopTimeout=30 ^
--LogPath="%HOME_DIR%\logs" ^
--LogLevel=Info ^
--StdOutput=auto ^
--StdError=auto

cd /d %~dp0

pause