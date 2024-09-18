#!/bin/bash
set -e

CURRENT_DIR=$(
	cd $(dirname $0)
	pwd
)
CURRENT_FILE_NAME=${0##*/}

# 是否需要推送的目标镜像仓库，如果需要，则填写仓库地址
DEST_REGISTRY=""

valid_docker_version() {
	local version="$(docker -v | cut -d ' ' -f3 | cut -d ',' -f1)"
	local MAJOR_W=1
	local MINOR_W=13
	local PATCH_W=1
	local major="${version%%.*}"
	local minor="${version#$major.}"
	minor="${minor%%.*}"
	local patch="${version#$major.$minor.}"
	patch="${patch%%[-.]*}"
	local shouldWarn=0
	if [ "$major" -lt "$MAJOR_W" ]; then
		shouldWarn=1
	fi
	if [ "$major" -le "$MAJOR_W" ] && [ "$minor" -lt "$MINOR_W" ]; then
		shouldWarn=1
	fi
	if [ "$major" -le "$MAJOR_W" ] && [ "$minor" -le "$MINOR_W" ] && [ "$patch" -lt "$PATCH_W" ]; then
		shouldWarn=1
	fi
	if [ "$shouldWarn" -eq 1 ]; then
		cat >&2 <<-EOF
			docker version less than $MAJOR_W.$MINOR_W.$PATCH_W,please update Docker
		EOF
		exit 1
	fi
}

# registry配置
REGISTRY_IMAGE=registry:latest
# 本地临时registry的端口
REGISTRY_PORT=55001
# 存在容器则删除
docker_rm_if_exist() {
	if [[ -n "$1" ]]; then
		# 存在容器则删除
		if [[ "$(docker ps -aqf "name=^$1$")" ]]; then
			docker rm -f $1
		fi
	fi
}
run_registry() {
	docker load -i $CURRENT_DIR/image_registry.tar
	docker_rm_if_exist tmp-docker-registry
	docker run -d -p $REGISTRY_PORT:5000 --name tmp-docker-registry -v $CURRENT_DIR/docker_registry:/var/lib/registry $REGISTRY_IMAGE
}

pull_from_tmp_registry() {
	imagename=$1
	docker pull 127.0.0.1:$REGISTRY_PORT/$imagename
	docker tag 127.0.0.1:$REGISTRY_PORT/$imagename $imagename
	docker rmi 127.0.0.1:$REGISTRY_PORT/$imagename
}

push_to_registry() {
	imagename=$1
	if [ ! x"$DEST_REGISTRY" = x ]; then
		docker tag $imagename $DEST_REGISTRY/$imagename
		docker push $DEST_REGISTRY/$imagename
	fi
}

load_image() {
	for p in $@; do
		pull_from_tmp_registry "$p"
		push_to_registry "$p"
	done
}
# 使用说明，用来提示输入参数
usage() {
	cat <<USAGE >&2
Usage:
    $CURRENT_FILE_NAME [--dest=dest-registry] [--help|-h]
    --dest 导入镜像仓库地址，格式为ip:port，不传则导入到本地
    --help,-h 显示帮助
USAGE
	exit 1
}
# process arguments
while [[ $# -gt 0 ]]; do
	case "$1" in
	--dest=*)
		DEST_REGISTRY="${1#*=}"
		shift 1
		;;
	--help)
		usage
		;;
	-h)
		usage
		;;
	*)
		echo "Unknown argument: $1"
		usage
		;;
	esac
done

check_dest_registry() {
	if [[ -z "$DEST_REGISTRY" ]]; then
		echo "未输入目标镜像仓库，将仅导入到本地，传-h查看详细用法，确定要继续导入吗？(Y/N)"
		read -p "请输入 Y 或 N: " confirm

		if ! [[ $confirm =~ ^[Yy]$ ]]; then
			echo "用户取消了操作，脚本将退出。"
			exit 1
		fi
	else
		local regex="^([0-9]{1,3}\.){3}[0-9]{1,3}:[0-9]{1,5}$"
		# 使用正则表达式进行匹配
		if ! [[ $DEST_REGISTRY =~ $regex ]]; then
			echo "输入镜像仓库的 ip:port 格式不正确，确定要继续导入吗？(Y/N)"
			read -p "请输入 Y 或 N: " confirm

			if ! [[ $confirm =~ ^[Yy]$ ]]; then
				echo "用户取消了操作，脚本将退出。"
				exit 1
			fi
		fi
	fi
}

check_dest_registry
valid_docker_version
run_registry
sleep 15
#换行符修正
sed -i 's/\r$//' $CURRENT_DIR/image-list.txt
load_image $(cat $CURRENT_DIR/image-list.txt)

docker stop tmp-docker-registry && docker rm -v tmp-docker-registry
