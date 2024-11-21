import request from '@/utils/request'

// 查询租户列表
export function listTenant(query) {
  return request({
    url: `${window._CONFIG['apiPathManagerPrefix']}/system/tenant/list`,
    method: 'get',
    params: query
  })
}

// 查询租户详细
export function getTenant(tenantId) {
  return request({
    url: `${window._CONFIG['apiPathManagerPrefix']}/system/tenant/` + tenantId,
    method: 'get'
  })
}

// 新增租户
export function addTenant(data) {
  return request({
    url: `${window._CONFIG['apiPathManagerPrefix']}/system/tenant`,
    method: 'post',
    data: data
  })
}

// 修改租户
export function updateTenant(data) {
  return request({
    url: `${window._CONFIG['apiPathManagerPrefix']}/system/tenant`,
    method: 'put',
    data: data
  })
}

// 删除租户
export function delTenant(tenantId) {
  return request({
    url: `${window._CONFIG['apiPathManagerPrefix']}/system/tenant/` + tenantId,
    method: 'delete'
  })
}

// 同步租户套餐
export function syncTenantPackage(tenantId, tenantPackageId) {
  const data = {
    tenantId,
    tenantPackageId
  }
  return request({
    url: `${window._CONFIG['apiPathManagerPrefix']}/system/tenant/syncTenantPackage`,
    method: 'get',
    params: data
  })
}

// 动态切换租户
export function dynamicTenant(tenantId) {
  return request({
    url: `${window._CONFIG['apiPathManagerPrefix']}/system/tenant/dynamic/` + tenantId,
    method: 'get'
  })
}

// 清除动态租户
export function dynamicClear() {
  return request({
    url: `${window._CONFIG['apiPathManagerPrefix']}/system/tenant/dynamic/clear`,
    method: 'get'
  })
}
