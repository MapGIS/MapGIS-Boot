package com.zondy.mapgis.system.api.service;


import com.zondy.mapgis.system.api.domain.SysTenant;

import java.util.List;

/**
 * 租户Service接口
 *
 * @author mapgis
 * @date 2023-10-25
 */
public interface ISysTenantService {
    /**
     * 查询租户
     *
     * @param tenantId 租户主键
     * @return 租户
     */
    public SysTenant selectSysTenantByTenantId(Long tenantId);

    /**
     * 查询租户列表
     *
     * @param sysTenant 租户
     * @return 租户集合
     */
    public List<SysTenant> selectSysTenantList(SysTenant sysTenant);

    /**
     * 校验租户名称是否唯一
     *
     * @param sysTenant 租户
     * @return 结果
     */
    public boolean checkTenantNameUnique(SysTenant sysTenant);

    /**
     * 校验租户标识是否唯一
     *
     * @param sysTenant 租户
     * @return 结果
     */
    public boolean checkTenantKeyUnique(SysTenant sysTenant);

    /**
     * 新增租户
     *
     * @param sysTenant 租户
     * @return 结果
     */
    public int insertSysTenant(SysTenant sysTenant);

    /**
     * 修改租户
     *
     * @param sysTenant 租户
     * @return 结果
     */
    public int updateSysTenant(SysTenant sysTenant);

    /**
     * 批量删除租户
     *
     * @param tenantIds 需要删除的租户主键集合
     * @return 结果
     */
    public int deleteSysTenantByTenantIds(Long[] tenantIds);

    /**
     * 删除租户信息
     *
     * @param tenantId 租户主键
     * @return 结果
     */
    public int deleteSysTenantByTenantId(Long tenantId);

    /**
     * 同步租户套餐
     *
     * @param tenantId        租户ID
     * @param tenantPackageId 租户套餐ID
     * @return 返回状态
     */
    public Boolean syncTenantPackage(Long tenantId, Long tenantPackageId);
}
