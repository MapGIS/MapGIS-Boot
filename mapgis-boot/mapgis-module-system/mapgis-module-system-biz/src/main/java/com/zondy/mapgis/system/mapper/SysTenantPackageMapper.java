package com.zondy.mapgis.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zondy.mapgis.system.domain.SysTenantPackage;

import java.util.List;

/**
 * 租户套餐Mapper接口
 *
 * @author mapgis
 * @date 2023-10-24
 */
public interface SysTenantPackageMapper extends BaseMapper<SysTenantPackage> {
    /**
     * 查询租户套餐
     *
     * @param tenantPackageId 租户套餐主键
     * @return 租户套餐
     */
    public SysTenantPackage selectSysTenantPackageByTenantPackageId(Long tenantPackageId);

    /**
     * 查询租户套餐列表
     *
     * @param sysTenantPackage 租户套餐
     * @return 租户套餐集合
     */
    public List<SysTenantPackage> selectSysTenantPackageList(SysTenantPackage sysTenantPackage);

    /**
     * 获取租户套餐列表（仅包含ID和名称）
     *
     * @return 租户套餐集合
     */
    public List<SysTenantPackage> getSimpleList();

    /**
     * 新增租户套餐
     *
     * @param sysTenantPackage 租户套餐
     * @return 结果
     */
    public int insertSysTenantPackage(SysTenantPackage sysTenantPackage);

    /**
     * 修改租户套餐
     *
     * @param sysTenantPackage 租户套餐
     * @return 结果
     */
    public int updateSysTenantPackage(SysTenantPackage sysTenantPackage);

    /**
     * 删除租户套餐
     *
     * @param tenantPackageId 租户套餐主键
     * @return 结果
     */
    public int deleteSysTenantPackageByTenantPackageId(Long tenantPackageId);

    /**
     * 批量删除租户套餐
     *
     * @param tenantPackageIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSysTenantPackageByTenantPackageIds(Long[] tenantPackageIds);
}
