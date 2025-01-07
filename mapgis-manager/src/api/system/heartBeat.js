import request from '@/utils/request'

// 查询系统心跳列表
export function listHeartBeat(query) {
  return request({
    url: `${window._CONFIG['apiPathManagerPrefix']}/system/heartBeat/list`,
    method: 'get',
    params: query
  })
}
