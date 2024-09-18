#!/bin/bash
set -e

# 待打包镜像来源的仓库,结尾不带'/'，没有为本地
SOURCE_REGISTRY=

# 打包需要的registry image配置
REGISTRY_IMAGE=registry:latest
# 本地临时registry的端口
REGISTRY_PORT=55001

CURRENT_DIR=$(
  cd $(dirname $0)
  pwd
)
CURRENT_FILE_NAME=${0##*/}

docker_rm_if_exist() {
  if [[ -n "$1" ]]; then
    # 存在容器则删除
    if [[ "$(docker ps -aqf "name=^$1$")" ]]; then
      docker rm -f $1
    fi
  fi
}
run_docker() {
  if [[ -n "$SOURCE_REGISTRY" ]]; then
    docker pull $SOURCE_REGISTRY/$REGISTRY_IMAGE
    docker tag $SOURCE_REGISTRY/$REGISTRY_IMAGE $REGISTRY_IMAGE
  fi

  rm -rf $OUT_DIR
  docker_rm_if_exist tmp-docker-registry
  mkdir -p $OUT_DIR/docker_registry
  docker run -d -p $REGISTRY_PORT:5000 --name tmp-docker-registry -v $OUT_DIR/docker_registry:/var/lib/registry $REGISTRY_IMAGE

  sleep 15
}

get_from_registry() {
  local imagename=$1
  if [[ -n "$SOURCE_REGISTRY" ]]; then
    docker pull $SOURCE_REGISTRY/$imagename
    docker tag $SOURCE_REGISTRY/$imagename $imagename
    docker rmi $SOURCE_REGISTRY/$imagename
  fi
}
push_to_tmp() {
  local imagename=$1
  docker tag $imagename 127.0.0.1:$REGISTRY_PORT/$imagename
  docker push 127.0.0.1:$REGISTRY_PORT/$imagename
  docker rmi 127.0.0.1:$REGISTRY_PORT/$imagename
}

pkg_images() {
  for p in $@; do
    get_from_registry "$p"
    push_to_tmp "$p"
  done
}

# 使用说明，用来提示输入参数
usage() {
  cat <<USAGE >&2
Usage:
    $CURRENT_FILE_NAME [--source=<source-registry>] [--help|-h]
    --source 镜像仓库地址，格式为ip:port，不传则导入到本地
    --help,-h 显示帮助
USAGE
  exit 1
}

# 原始的输入参数
RAW_ARGS=$@
# getopt解析参数
# -o或--options选项后面是可接受的短选项，如ab:c::，表示可接受的短选项为-a -b -c，
# 其中-a选项不接参数，-b选项后必须接参数，-c选项的参数为可选的
# -l或--long选项后面是可接受的长选项，用逗号分开，冒号的意义同短选项。
# -n选项后接选项解析错误时提示的脚本名字
# 如果短选项带argument且参数可选时，argument必须紧贴选项，例如-carg而不能是-c arg
# 如果长选项带argument且参数可选时，argument和选项之间用“=”，例如–clong=arg而不能是–clong arg
ARGS=$(getopt -o h --long help,source: -q -n "$0" -- "$@")
# if [ $? != 0 ]; then
#     echo "Terminating..."
#     exit 1
# fi
#将规范化后的命令行参数分配至位置参数（$1,$2,...)
eval set -- "${ARGS}"
# echo formatted parameters=[$@]
while true; do
  case "$1" in
  --source)
    SOURCE_REGISTRY=${2}
    shift 2
    ;;
  -h | --help)
    usage
    ;;
  --)
    shift
    break
    ;;
  esac
done

PACKAGE_NAME=docker-images
OUT_DIR=$CURRENT_DIR/$PACKAGE_NAME

run_docker
#换行符修正
sed -i 's/\r$//' $CURRENT_DIR/image-list.txt
pkg_images $(cat $CURRENT_DIR/image-list.txt)

docker stop tmp-docker-registry && docker rm -v tmp-docker-registry

# registry镜像打包为gz
docker save $REGISTRY_IMAGE >$OUT_DIR/image_registry.tar

cp image-list.txt $OUT_DIR
cp image-load.sh $OUT_DIR
cp readme.txt $OUT_DIR

rm -f $PACKAGE_NAME.tar.gz
tar -zcvf $PACKAGE_NAME.tar.gz $(basename $OUT_DIR)
