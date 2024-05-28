@echo off

cd /d %~dp0
cd ../

if "%~1" neq "" set "LIB_NAME=%~1"
if "%~2" neq "" set "APPLICATION_PORT=%~2"

for /r %%i in (lib/%LIB_NAME%-*.jar) do set MAPGIS_SERVER_JAR_NAME=%%~ni
set JAVA_OPTS=-Xms256m -Xmx1024m -XX:MetaspaceSize=128m -XX:MaxMetaspaceSize=512m -Dfile.encoding=UTF-8 -DCONSOLE_CHARSET=GBK -DCONSOLE_WITH_JANSI=true -Dspring.output.ansi.enabled=ALWAYS -Dxxx.home=.
start "%LIB_NAME%-%APPLICATION_PORT%" "support/jre/bin/java" %JAVA_OPTS% -jar lib/%MAPGIS_SERVER_JAR_NAME%.jar --spring.profiles.active=prod --spring.config.additional-location=file:config/
exit