#!/bin/bash
cd `dirname $0`
cd ../

LIB=$1
MAPGIS_SERVER_JAR_NAME=$(ls -r lib | grep '^'${LIB}'-[0-9\.]*\.jar$' | head -n 1)
JAVA_OPTS="-Xms${JVM_XMS:-256m} -Xmx${JVM_XMX:-1g} -XX:MetaspaceSize=128m -XX:MaxMetaspaceSize=512m -Dfile.encoding=UTF-8 -Dxxx.home=."
java $JAVA_OPTS -jar lib/${MAPGIS_SERVER_JAR_NAME} --spring.profiles.active=prod --spring.config.additional-location=file:config/