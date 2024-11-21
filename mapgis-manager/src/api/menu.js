import request from '@/utils/request'

// 获取路由
export const getRouters = query => {
  return request({
    url: `${window._CONFIG['apiPathManagerPrefix']}/system/menu/getRouters`,
    method: 'get',
    params: query
  })
}
