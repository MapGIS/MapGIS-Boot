import request from '@/utils/request'

// 查询租户套餐列表
export function listTenantPackage(query) {
  return request({
    url: `${window._CONFIG['apiPathManagerPrefix']}/system/tenantPackage/list`,
    method: 'get',
    params: query
  })
}

// 查询租户套餐简单列表
export function getTenantPackageSimpleList() {
  return request({
    url: `${window._CONFIG['apiPathManagerPrefix']}/system/tenantPackage/simpleList`,
    method: 'get'
  })
}

// 查询租户套餐详细
export function getTenantPackage(tenantPackageId) {
  return request({
    url: `${window._CONFIG['apiPathManagerPrefix']}/system/tenantPackage/` + tenantPackageId,
    method: 'get'
  })
}

// 新增租户套餐
export function addTenantPackage(data) {
  return request({
    url: `${window._CONFIG['apiPathManagerPrefix']}/system/tenantPackage`,
    method: 'post',
    data: data
  })
}

// 修改租户套餐
export function updateTenantPackage(data) {
  return request({
    url: `${window._CONFIG['apiPathManagerPrefix']}/system/tenantPackage`,
    method: 'put',
    data: data
  })
}

// 删除租户套餐
export function delTenantPackage(tenantPackageId) {
  return request({
    url: `${window._CONFIG['apiPathManagerPrefix']}/system/tenantPackage/` + tenantPackageId,
    method: 'delete'
  })
}
