package com.zondy.mapgis.system.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zondy.mapgis.common.cache.service.ICacheService;
import com.zondy.mapgis.common.core.enums.UserStatus;
import com.zondy.mapgis.common.core.exception.ServiceException;
import com.zondy.mapgis.system.domain.SysTenantPackage;
import com.zondy.mapgis.system.mapper.SysRoleMapper;
import com.zondy.mapgis.system.mapper.SysRoleMenuMapper;
import com.zondy.mapgis.system.mapper.SysTenantMapper;
import com.zondy.mapgis.system.mapper.SysTenantPackageMapper;
import com.zondy.mapgis.system.service.ISysTenantPackageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 租户套餐Service业务层处理
 *
 * @author mapgis
 * @date 2023-10-24
 */
@Service
public class SysTenantPackageServiceImpl extends ServiceImpl<SysTenantPackageMapper, SysTenantPackage> implements ISysTenantPackageService {
    @Autowired
    private SysTenantPackageMapper sysTenantPackageMapper;

    @Autowired
    private SysTenantMapper sysTenantMapper;

    @Autowired
    private SysRoleMapper roleMapper;

    @Autowired
    private SysRoleMenuMapper roleMenuMapper;

    @Autowired
    private ICacheService cacheService;

    /**
     * 产品名称
     */
    @Value("${mapgis.product.full-name}")
    public String productName;

    /**
     * 查询租户套餐
     *
     * @param tenantPackageId 租户套餐主键
     * @return 租户套餐
     */
    @Override
    public SysTenantPackage selectSysTenantPackageByTenantPackageId(Long tenantPackageId) {
        return sysTenantPackageMapper.selectSysTenantPackageByTenantPackageId(tenantPackageId);
    }

    /**
     * 查询租户套餐列表
     *
     * @param sysTenantPackage 租户套餐
     * @return 租户套餐
     */
    @Override
    public List<SysTenantPackage> selectSysTenantPackageList(SysTenantPackage sysTenantPackage) {
        return sysTenantPackageMapper.selectSysTenantPackageList(sysTenantPackage);
    }

    /**
     * 获取租户套餐列表（仅包含ID和名称）
     *
     * @return 租户套餐集合
     */
    @Override
    public List<SysTenantPackage> getSimpleList() {
        return sysTenantPackageMapper.getSimpleList();
    }

    /**
     * 新增租户套餐
     *
     * @param sysTenantPackage 租户套餐
     * @return 结果
     */
    @Override
    public int insertSysTenantPackage(SysTenantPackage sysTenantPackage) {
        return sysTenantPackageMapper.insertSysTenantPackage(sysTenantPackage);
    }

    /**
     * 修改租户套餐
     *
     * @param sysTenantPackage 租户套餐
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int updateSysTenantPackage(SysTenantPackage sysTenantPackage) {
        return sysTenantPackageMapper.updateSysTenantPackage(sysTenantPackage);
    }

    /**
     * 批量删除租户套餐
     *
     * @param tenantPackageIds 需要删除的租户套餐主键
     * @return 结果
     */
    @Override
    public int deleteSysTenantPackageByTenantPackageIds(Long[] tenantPackageIds) {
        // 判断是否有租户使用此套餐
        for (Long tenantPackageId : tenantPackageIds) {
            SysTenantPackage tenantPackage = selectSysTenantPackageByTenantPackageId(tenantPackageId);
            if (sysTenantMapper.countTenantByTenantPackageId(tenantPackageId) > 0) {
                throw new ServiceException(String.format("%1$s租户套餐已经被使用,不能删除", tenantPackage.getTenantPackageName()));
            }
        }
        return sysTenantPackageMapper.deleteSysTenantPackageByTenantPackageIds(tenantPackageIds);
    }

    /**
     * 删除租户套餐信息
     *
     * @param tenantPackageId 租户套餐主键
     * @return 结果
     */
    @Override
    public int deleteSysTenantPackageByTenantPackageId(Long tenantPackageId) {
        // 判断是否有租户使用此套餐
        SysTenantPackage tenantPackage = selectSysTenantPackageByTenantPackageId(tenantPackageId);
        if (sysTenantMapper.countTenantByTenantPackageId(tenantPackageId) > 0) {
            throw new ServiceException(String.format("%1$s租户套餐已经被使用,不能删除", tenantPackage.getTenantPackageName()));
        }
        return sysTenantPackageMapper.deleteSysTenantPackageByTenantPackageId(tenantPackageId);
    }

    /**
     * 校验租户套餐
     *
     * @param tenantPackageId 租户套餐主键
     * @return
     */
    @Override
    public void checkTenantPackage(Long tenantPackageId) {
        SysTenantPackage sysTenantPackage = selectSysTenantPackageByTenantPackageId(tenantPackageId);

        if (sysTenantPackage == null) {
            throw new ServiceException("租户套餐不存在");
        }

        if (UserStatus.DISABLE.getCode().equals(sysTenantPackage.getStatus())) {
            if (sysTenantMapper.countTenantByTenantPackageId(tenantPackageId) > 0) {
                throw new ServiceException(String.format("%1$s租户套餐已被禁用", sysTenantPackage.getTenantPackageName()));
            }
        }
    }
}
