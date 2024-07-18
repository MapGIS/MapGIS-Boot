package com.zondy.mapgis.system.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.convert.Convert;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zondy.mapgis.common.cache.service.ICacheService;
import com.zondy.mapgis.common.core.constant.CacheConstants;
import com.zondy.mapgis.common.core.enums.UserStatus;
import com.zondy.mapgis.common.core.exception.ServiceException;
import com.zondy.mapgis.common.core.utils.StringUtils;
import com.zondy.mapgis.common.core.utils.TenantUtils;
import com.zondy.mapgis.system.api.domain.SysRole;
import com.zondy.mapgis.system.api.domain.SysTenant;
import com.zondy.mapgis.system.api.model.LoginUser;
import com.zondy.mapgis.system.domain.SysRoleMenu;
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

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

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
        Long tenantPackageId = sysTenantPackage.getTenantPackageId();

        // 先查询租户套餐有没有被改变
        SysTenantPackage oldSysTenantPackage = sysTenantPackageMapper.selectSysTenantPackageByTenantPackageId(tenantPackageId);
        List<Long> oldMenuIds = Arrays.asList(oldSysTenantPackage.getMenuIds().split(",")).stream().map(Convert::toLong).collect(Collectors.toList());
        List<Long> newMenuIds = Arrays.asList(sysTenantPackage.getMenuIds().split(",")).stream().map(Convert::toLong).collect(Collectors.toList());

        Collection<Long> createMenuIds = CollUtil.subtract(newMenuIds, oldMenuIds);
        Collection<Long> deleteMenuIds = CollUtil.subtract(oldMenuIds, newMenuIds);

        boolean isExistDeleteRoleMenus = StringUtils.isNotEmpty(deleteMenuIds);
        boolean isExistAddRoleMenus = StringUtils.isNotEmpty(createMenuIds);

        if (isExistDeleteRoleMenus || isExistAddRoleMenus) {
            // 查询当前套餐跟哪些租户做了绑定
            List<SysTenant> sysTenantList = sysTenantMapper.selectSysTenantByTenantPackageId(tenantPackageId);

            sysTenantList.stream().forEach(tenant -> {
                Long tenantId = tenant.getTenantId();
                // 先删除被去掉的菜单
                if (isExistDeleteRoleMenus) {
                    roleMenuMapper.deleteRoleMenuByTenantIdAndMenuIds(tenantId, deleteMenuIds.toArray(new Long[deleteMenuIds.size()]));
                }
                // 只给租户管理员添加新增的菜单
                if (isExistAddRoleMenus) {
                    // 查询当前租户的管理员角色
                    SysRole tenantAdminRole = roleMapper.selectTenantAdminRoleByTenantId(tenantId);
                    List<SysRoleMenu> roleMenuList = createMenuIds.stream().map(menuId -> {
                        SysRoleMenu roleMenu = new SysRoleMenu();
                        roleMenu.setRoleId(tenantAdminRole.getRoleId());
                        roleMenu.setMenuId(menuId);
                        return roleMenu;
                    }).collect(Collectors.toList());

                    TenantUtils.execute(tenantId, () -> {
                        // 批量插入
                        roleMenuMapper.batchRoleMenu(roleMenuList);
                    });
                }
                // 踢掉当前租户下的用户
                // 只有原始套餐有菜单被删除的时候才会涉及到用户权限问题
                if (isExistDeleteRoleMenus) {
                    // 原登租户登录用户强制下线
                    Collection<String> keys = cacheService.keys(CacheConstants.LOGIN_TOKEN_KEY + "*");
                    for (String key : keys) {
                        LoginUser user = cacheService.getCacheObject(key.replace(productName + ":", ""));
                        if (user.getUser().getTenantId() != null && user.getUser().getTenantId().equals(tenantId)) {
                            cacheService.deleteObject(key);
                        }
                    }
                }
            });
        }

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
