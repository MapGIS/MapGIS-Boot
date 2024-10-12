#!/bin/bash
cd `dirname $0`
CURRENT_FILE_NAME=${0##*/}
# 产品名称
MAPGIS_PRODUCT_NAME=xxx

# 产品完整名称
MAPGIS_PRODUCT_FULL_NAME=mapgis-xxx

# 镜像标签
MAPGIS_IMAGE_TAG=10.7.0.10

# 构建镜像
build() {
    docker-compose -f docker-compose-local.yml build --no-cache
}

# 启动基础环境（必须）
base() {
    docker-compose -f docker-compose-local.yml up -d ${MAPGIS_PRODUCT_FULL_NAME}-mysql ${MAPGIS_PRODUCT_FULL_NAME}-redis ${MAPGIS_PRODUCT_FULL_NAME}-nacos
}

# 启动程序模块（必须）
modules() {
    docker-compose -f docker-compose-local.yml up -d
}

# 关闭所有环境/模块
stop() {
    docker-compose -f docker-compose-local.yml stop
}

# 删除所有环境/模块
rm() {
    docker-compose -f docker-compose-local.yml rm
}

# 停用移除所有容器以及网络
down() {
    docker-compose -f docker-compose-local.yml down
}

# 发布镜像到本地
publish() {
    docker tag mapgis/${MAPGIS_PRODUCT_NAME}-mysql mapgis/${MAPGIS_PRODUCT_NAME}-mysql:${MAPGIS_IMAGE_TAG}
    docker tag mapgis/${MAPGIS_PRODUCT_NAME}-gateway mapgis/${MAPGIS_PRODUCT_NAME}-gateway:${MAPGIS_IMAGE_TAG}
    docker tag mapgis/${MAPGIS_PRODUCT_NAME}-monitor mapgis/${MAPGIS_PRODUCT_NAME}-monitor:${MAPGIS_IMAGE_TAG}
    docker tag mapgis/${MAPGIS_PRODUCT_NAME}-auth mapgis/${MAPGIS_PRODUCT_NAME}-auth:${MAPGIS_IMAGE_TAG}
    docker tag mapgis/${MAPGIS_PRODUCT_NAME}-system mapgis/${MAPGIS_PRODUCT_NAME}-system:${MAPGIS_IMAGE_TAG}
    docker tag mapgis/${MAPGIS_PRODUCT_NAME}-file mapgis/${MAPGIS_PRODUCT_NAME}-file:${MAPGIS_IMAGE_TAG}
    docker tag mapgis/${MAPGIS_PRODUCT_NAME}-job mapgis/${MAPGIS_PRODUCT_NAME}-job:${MAPGIS_IMAGE_TAG}
    docker tag mapgis/${MAPGIS_PRODUCT_NAME}-gen mapgis/${MAPGIS_PRODUCT_NAME}-gen:${MAPGIS_IMAGE_TAG}
}

usage() {
    cat <<USAGE >&2
Usage:
    $CURRENT_FILE_NAME command [options]
    command                     主命令,支持build、base、modules、stop、rm、down、publish
    --tag=<tag-name>            镜像标签,支持publish命令时使用
    -h|--help                   帮助
USAGE
    exit 1
}

# 获取命令参数
COMMAND=$1
shift
if [ -z "$COMMAND" ]; then
    usage
fi
# 原始的输入参数
RAW_ARGS=$@
# getopt解析参数
# -o或--options选项后面是可接受的短选项，如ab:c::，表示可接受的短选项为-a -b -c，其中-a选项不接参数，-b选项后必须接参数，-c选项的参数为可选的
# -l或--long选项后面是可接受的长选项，用逗号分开，冒号的意义同短选项。
# -n选项后接选项解析错误时提示的脚本名字
# 如果短选项带argument且参数可选时，argument必须紧贴选项，例如-carg而不能是-c arg
# 如果长选项带argument且参数可选时，argument和选项之间用“=”，例如–clong=arg而不能是–clong arg
ARGS=$(getopt -o h --long help,tag::,registry:: -q -n "$0" -- "$@")
#将规范化后的命令行参数分配至位置参数（$1,$2,...)
eval set -- "${ARGS}"
echo formatted parameters=[$@]
while true; do
    case "$1" in
    --tag)
        if [ "${2}" ]; then
            MAPGIS_IMAGE_TAG=${2}
        fi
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

# 根据输入参数，选择执行对应方法，不输入则执行使用说明
case "$COMMAND" in
"build")
    build
    ;;
"base")
    base
    ;;
"modules")
    modules
    ;;
"stop")
    stop
    ;;
"rm")
    rm
    ;;
"down")
    down
    ;;
"publish")
    publish
    ;;
*)
    usage
    ;;
esac
