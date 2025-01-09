import request from '@/utils/request'

// 查询用户注册列表
export function listRegisteredUser(query) {
  return request({
    url: `${window._CONFIG['apiPathManagerPrefix']}/system/registeredUser/list`,
    method: 'get',
    params: query
  })
}

// 审核用户注册
export function checkRegisteredUser(data) {
  return request({
    url: `${window._CONFIG['apiPathManagerPrefix']}/system/registeredUser/check`,
    method: 'put',
    data: data
  })
}

// 删除用户注册
export function delRegisteredUser(registeredUserId) {
  return request({
    url: `${window._CONFIG['apiPathManagerPrefix']}/system/registeredUser/` + registeredUserId,
    method: 'delete'
  })
}
