@echo off

cd /d %~dp0

cd ../config
set APPLICATION_PROPERTIES=%cd%\application.properties
set APPLICATION_PORT=8080

if exist %APPLICATION_PROPERTIES% (
  for /f "tokens=1,2 delims==" %%i in ('type %APPLICATION_PROPERTIES% ^| findstr "^xxx.port="') do (
    set APPLICATION_PORT=%%j
  )
) 

echo %APPLICATION_PORT%

exit /b 0