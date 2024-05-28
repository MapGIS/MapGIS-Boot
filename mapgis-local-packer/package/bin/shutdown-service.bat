@echo off

cd /d %~dp0

%1 %2
ver|find "5.">nul&&goto :Admin
mshta vbscript:createobject("shell.application").shellexecute("%~s0","goto :Admin","","runas",1)(window.close)&goto :eof
:Admin

for /f "delims=" %%i in ('get-port.bat') do set APPLICATION_PORT=%%i

for /f "tokens=1-5" %%i in ('netstat -ano ^| findstr LISTENING ^| findstr ":%APPLICATION_PORT%"') do (
    taskkill /pid %%m -t -f
    echo Shutdown Service Success!  
    goto q
)

echo Failed Shutdown Service!

:q
pause