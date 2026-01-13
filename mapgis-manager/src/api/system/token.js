import request from '@/utils/request'

// 查询服务令牌列表
export function listToken(query) {
  return request({
    url: `${window._CONFIG['apiPathManagerPrefix']}/system/token/list`,
    method: 'get',
    params: query
  })
}

// 查询服务令牌详细
export function getToken(serviceTokenId) {
  return request({
    url: `${window._CONFIG['apiPathManagerPrefix']}/system/token/` + serviceTokenId,
    method: 'get'
  })
}

// 新增服务令牌
export function addToken(data) {
  return request({
    url: `${window._CONFIG['apiPathManagerPrefix']}/system/token`,
    method: 'post',
    data: data
  })
}

// 修改服务令牌
export function updateToken(data) {
  return request({
    url: `${window._CONFIG['apiPathManagerPrefix']}/system/token`,
    method: 'put',
    data: data
  })
}

// 删除服务令牌
export function delToken(serviceTokenId) {
  return request({
    url: `${window._CONFIG['apiPathManagerPrefix']}/system/token/` + serviceTokenId,
    method: 'delete'
  })
}

// 刷新服务令牌缓存
export function refreshTokenCache() {
  return request({
    url: `${window._CONFIG['apiPathManagerPrefix']}/system/token/refreshCache`,
    method: 'post'
  })
}
