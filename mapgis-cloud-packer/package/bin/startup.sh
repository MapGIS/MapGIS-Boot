#!/bin/bash
cd `dirname $0`
cd ../

CURRENT_DIR=$(cd `dirname $0`; pwd)

LIBS=(
  "mapgis-cloud-module-gateway"
  "mapgis-cloud-module-monitor"
  "mapgis-module-auth-server"
  "mapgis-module-file-server"
  "mapgis-module-job-server"
  "mapgis-module-gen-server"
  "mapgis-module-system-server"
)

for lib in ${LIBS[@]}; do
  MAPGIS_SERVER_JAR_NAME=$(ls -r lib | grep '^'${lib}'-[0-9\.]*\.jar$' | head -n 1)
  JAVA_OPTS="-Xms${JVM_XMS:-256m} -Xmx${JVM_XMX:-1g} -XX:MetaspaceSize=128m -XX:MaxMetaspaceSize=512m -Dfile.encoding=UTF-8 -Dxxx.home=."
  nohup $CURRENT_DIR/support/jre/bin/java $JAVA_OPTS -jar $CURRENT_DIR/lib/${MAPGIS_SERVER_JAR_NAME} --spring.profiles.active=prod --spring.config.additional-location=file:config/ >/dev/null 2>&1 &
done