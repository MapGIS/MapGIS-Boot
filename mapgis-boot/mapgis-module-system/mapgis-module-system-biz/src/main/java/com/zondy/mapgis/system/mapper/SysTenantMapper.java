package com.zondy.mapgis.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zondy.mapgis.system.api.domain.SysTenant;

import java.util.List;

/**
 * 租户Mapper接口
 *
 * @author mapgis
 * @date 2023-10-25
 */
public interface SysTenantMapper extends BaseMapper<SysTenant> {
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
     * 根据租户套餐获取当前套餐有多少租户使用
     *
     * @return 租户列表
     */
    public List<SysTenant> selectSysTenantByTenantPackageId(Long tenantPackageId);


    /**
     * 根据租户套餐获取当前套餐有多少正常租户正在使用
     *
     * @return 租户列表
     */
    public int countTenantByTenantPackageId(Long tenantPackageId);

    /**
     * 校验租户名称是否唯一
     *
     * @param tenantName 租户名称
     * @return 租户信息
     */
    public SysTenant checkTenantNameUnique(String tenantName);

    /**
     * 校验租户标识是否唯一
     *
     * @param tenantKey 租户标识
     * @return 租户信息
     */
    public SysTenant checkTenantKeyUnique(String tenantKey);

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
     * 删除租户
     *
     * @param tenantId 租户主键
     * @return 结果
     */
    public int deleteSysTenantByTenantId(Long tenantId);

    /**
     * 批量删除租户
     *
     * @param tenantIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSysTenantByTenantIds(Long[] tenantIds);
}
