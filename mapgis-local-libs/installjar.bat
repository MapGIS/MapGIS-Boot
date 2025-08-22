@echo off
cd /d %~dp0

setlocal

set CURRENT_DIR=%cd%

set LIBS=%CURRENT_DIR%\libs
set THIRD_PARTY_LIBS=%CURRENT_DIR%\third-party-libs

call mvn install:install-file -DgroupId=jdk.tools -DartifactId=jdk.tools -Dversion=1.8 -Dpackaging=jar "-Dfile=%CD%\jdk-1.8-tools\tools.jar"

for /f "delims=" %%i in ('dir /b /a-d libs\*.jar') do (
    echo.
    echo -------------------  start install:%%i  -------------------
    call mvn install:install-file -DgroupId=com.zondy.mapgis -DartifactId=%%~ni -Dversion=1.0.0 -Dpackaging=jar "-Dfile=%LIBS%\%%i"
    echo ------------------- finished install:%%i ------------------
    echo.
)

rem install shenwei jar 使用maven profile来控制项目中sqlite的依赖版本
call mvn install:install-file -DgroupId=org.xerial -DartifactId=sqlite-jdbc -Dversion=3.32.3.3-shenwei -Dpackaging=jar "-Dfile=%THIRD_PARTY_LIBS%\sqlite-jdbc-3.32.3.3-shenwei.jar"

rem install longxin jar 使用maven profile来控制项目中sqlite的依赖版本
call mvn install:install-file -DgroupId=org.xerial -DartifactId=sqlite-jdbc -Dversion=3.25.2-longxin -Dpackaging=jar "-Dfile=%THIRD_PARTY_LIBS%\sqlite-jdbc-3.25.2-longxin.jar"

rem install longxin jar 使用maven profile来控制项目中sqlite的依赖版本
call mvn install:install-file -DgroupId=com.dameng -DartifactId=DmJdbcDriver8 -Dversion=8.1.3.162 -Dpackaging=jar "-Dfile=%THIRD_PARTY_LIBS%\DmJdbcDriver8.jar"

pause