@echo off

cd /d %~dp0
cd ../

if "%~1" neq "" set "LIB_NAME=%~1"
if "%~2" neq "" set "JVM_OPTS=%~2"
if "%JVM_OPTS%" == "" set "JVM_OPTS=-Xms256m -Xmx1024m -XX:MetaspaceSize=128m -XX:MaxMetaspaceSize=512m"

for /r %%i in (lib/%LIB_NAME%-*.jar) do set MAPGIS_SERVER_JAR_NAME=%%~ni
set "JAVA_OPTS=%JVM_OPTS% -Dfile.encoding=UTF-8 -DCONSOLE_CHARSET=GBK -DCONSOLE_WITH_JANSI=true -Dspring.output.ansi.enabled=ALWAYS -Dxxx.home=."
"support/jre/bin/java" %JAVA_OPTS% -jar lib/%MAPGIS_SERVER_JAR_NAME%.jar --spring.profiles.active=prod --spring.config.additional-location=file:config/