package com.zondy.mapgis.system.service.impl;

import cn.hutool.core.convert.Convert;
import com.zondy.mapgis.common.cache.service.ICacheService;
import com.zondy.mapgis.common.core.constant.CacheConstants;
import com.zondy.mapgis.common.core.constant.UserConstants;
import com.zondy.mapgis.common.core.exception.ServiceException;
import com.zondy.mapgis.common.core.utils.StringUtils;
import com.zondy.mapgis.common.core.utils.TenantUtils;
import com.zondy.mapgis.common.security.utils.SecurityUtils;
import com.zondy.mapgis.system.api.domain.*;
import com.zondy.mapgis.system.api.model.LoginUser;
import com.zondy.mapgis.system.api.service.ISysTenantService;
import com.zondy.mapgis.system.domain.SysRoleMenu;
import com.zondy.mapgis.system.domain.SysTenantPackage;
import com.zondy.mapgis.system.mapper.*;
import com.zondy.mapgis.system.service.ISysTenantPackageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 租户Service业务层处理
 *
 * @author mapgis
 * @date 2023-10-25
 */
@Service
public class SysTenantServiceImpl implements ISysTenantService {
    @Autowired
    private SysTenantMapper sysTenantMapper;

    @Autowired
    private SysTenantPackageMapper sysTenantPackageMapper;

    @Autowired
    private SysUserMapper userMapper;

    @Autowired
    private SysDeptMapper deptMapper;

    @Autowired
    private SysRoleMapper roleMapper;

    @Autowired
    private SysRoleMenuMapper roleMenuMapper;

    @Autowired
    private SysRoleDeptMapper roleDeptMapper;

    @Autowired
    private SysUserRoleMapper userRoleMapper;

    @Autowired
    private SysPostMapper postMapper;

    @Autowired
    private SysUserPostMapper userPostMapper;

    @Autowired
    private ICacheService cacheService;

    @Autowired
    private ISysTenantPackageService sysTenantPackageService;

    /**
     * 产品名称
     */
    @Value("${mapgis.product.full-name}")
    public String productName;

    private static final String DEFAULT_TENANT_ADMIN_ROLE_KEY = "tenant_admin";

    private static final String DEFAULT_TENANT_ADMIN_ROLE_NAME = "租户管理员";

    private static final String DEFAULT_TENANT_ADMIN_ROLE_REMARK = "系统自动生成的租户管理员角色，拥有租户套餐对应的的管理权限";

    /**
     * 查询租户
     *
     * @param tenantId 租户主键
     * @return 租户
     */
    @Override
    public SysTenant selectSysTenantByTenantId(Long tenantId) {
        return sysTenantMapper.selectSysTenantByTenantId(tenantId);
    }

    /**
     * 查询租户列表
     *
     * @param sysTenant 租户
     * @return 租户
     */
    @Override
    public List<SysTenant> selectSysTenantList(SysTenant sysTenant) {
        return sysTenantMapper.selectSysTenantList(sysTenant);
    }

    /**
     * 校验租户名称是否唯一
     *
     * @param sysTenant 租户
     * @return 结果
     */
    @Override
    public boolean checkTenantNameUnique(SysTenant sysTenant) {
        Long tenantId = StringUtils.isNull(sysTenant.getTenantId()) ? -1L : sysTenant.getTenantId();
        SysTenant info = sysTenantMapper.checkTenantNameUnique(sysTenant.getTenantName());
        if (StringUtils.isNotNull(info) && info.getTenantId().longValue() != tenantId.longValue()) {
            return UserConstants.NOT_UNIQUE;
        }
        return UserConstants.UNIQUE;
    }

    /**
     * 校验租户标识是否唯一
     *
     * @param sysTenant 租户
     * @return 结果
     */
    @Override
    public boolean checkTenantKeyUnique(SysTenant sysTenant) {
        Long tenantId = StringUtils.isNull(sysTenant.getTenantId()) ? -1L : sysTenant.getTenantId();
        SysTenant info = sysTenantMapper.checkTenantKeyUnique(sysTenant.getTenantKey());
        if (StringUtils.isNotNull(info) && info.getTenantId().longValue() != tenantId.longValue()) {
            return UserConstants.NOT_UNIQUE;
        }
        return UserConstants.UNIQUE;
    }

    /**
     * 新增租户
     *
     * @param sysTenant 租户
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int insertSysTenant(SysTenant sysTenant) {
        // 校验租户套餐是否被禁用
        sysTenantPackageService.checkTenantPackage(sysTenant.getTenantPackageId());

        // 先判断租户管理员是否存在
        SysUser sysUser = userMapper.checkUserNameUnique(sysTenant.getUserName());
        if (StringUtils.isNotNull(sysUser)) {
            throw new ServiceException("新增租户管理员'" + sysTenant.getUserName() + "'失败，登录账号已存在");
        }

        // 创建租户
        int rows = sysTenantMapper.insertSysTenant(sysTenant);

        //租户创建完成后 开始创建相关基础数据
        TenantUtils.execute(sysTenant.getTenantId(), () -> {
            // 创建默认部门：部门默认名称为租户名称
            Long deptId = createTenantDefaultDept(sysTenant);
            // 创建默认租户管理员角色：角色默认名称为租户管理员，角色标识为tenant_admin
            Long roleId = createTenantAdminRole(sysTenant);
            // 创建默认管理员用户：用户昵称默认为租户管理员
            createTenantAdminUser(sysTenant, deptId, roleId);
        });

        return rows;
    }

    /**
     * 修改租户
     *
     * @param sysTenant 租户
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int updateSysTenant(SysTenant sysTenant) {
        checkTenantAllowed(sysTenant);

        // 根据租户ID获取到更新前的租户
        Long tenantId = sysTenant.getTenantId();
        SysTenant oldSysTenant = sysTenantMapper.selectSysTenantByTenantId(tenantId);
        // 判断租户套餐ID是否变化
        if (sysTenant.getTenantPackageId() != null && !sysTenant.getTenantPackageId().equals(oldSysTenant.getTenantPackageId())) {
            // 如果套餐ID发生变化
            // 校验新的套餐是否被禁用
            sysTenantPackageService.checkTenantPackage(sysTenant.getTenantPackageId());

            // 拿到租户管理员对应的角色ID
            SysRole tenantAdminRole = roleMapper.selectTenantAdminRoleByTenantId(tenantId);

            if (StringUtils.isNotNull(tenantAdminRole)) {
                // 删除原租户下所有的角色-菜单信息
                roleMenuMapper.deleteRoleMenuByTenantId(tenantId);
                // 新增默认角色-菜单信息
                TenantUtils.execute(tenantId, () -> {
                    // 根据租户套餐ID查出套餐中菜单ID插入到角色-菜单表
                    createTenantRoleMenu(sysTenant, tenantAdminRole);
                });

                // 租户下所有登录用户强制下线
                kickoutTenantAllLoginUsers(tenantId);
            }
        }

        return sysTenantMapper.updateSysTenant(sysTenant);
    }

    /**
     * 批量删除租户
     *
     * @param tenantIds 需要删除的租户主键
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteSysTenantByTenantIds(Long[] tenantIds) {
        for (Long tenantId : tenantIds) {
            checkTenantAllowed(new SysTenant(tenantId));
        }

        // 部门
        deptMapper.deleteDeptByTenantId(tenantIds);
        // 岗位
        postMapper.deletePostByTenantId(tenantIds);
        // 角色
        roleMapper.deleteRoleByTenantId(tenantIds);
        roleMenuMapper.deleteRoleMenuByTenantIds(tenantIds);
        roleDeptMapper.deleteRoleDeptByTenantId(tenantIds);

        // 用户
        userMapper.deleteUserByTenantId(tenantIds);
        userRoleMapper.deleteUserRoleByTenantId(tenantIds);
        userPostMapper.deleteUserPostByTenantId(tenantIds);

        return sysTenantMapper.deleteSysTenantByTenantIds(tenantIds);
    }

    /**
     * 删除租户信息
     *
     * @param tenantId 租户主键
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteSysTenantByTenantId(Long tenantId) {
        checkTenantAllowed(new SysTenant(tenantId));
        return sysTenantMapper.deleteSysTenantByTenantId(tenantId);
    }

    /**
     * 同步租户套餐
     *
     * @param tenantId        租户ID
     * @param tenantPackageId 租户套餐ID
     * @return 返回状态
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean syncTenantPackage(Long tenantId, Long tenantPackageId) {
        SysTenantPackage tenantPackage = sysTenantPackageMapper.selectSysTenantPackageByTenantPackageId(tenantPackageId);
        List<SysRole> roles = roleMapper.selectTenantRoleListByTenantId(tenantId);
        List<Long> roleIds = new ArrayList<>(roles.size() - 1);
        List<Long> menuIds = Arrays.stream(StringUtils.split(tenantPackage.getMenuIds(), ',')).map(Convert::toLong).collect(Collectors.toList());

        roles.forEach(item -> {
            if (DEFAULT_TENANT_ADMIN_ROLE_KEY.equals(item.getRoleKey())) {
                List<SysRoleMenu> roleMenus = new ArrayList<>(menuIds.size());
                menuIds.forEach(menuId -> {
                    SysRoleMenu roleMenu = new SysRoleMenu();
                    roleMenu.setRoleId(item.getRoleId());
                    roleMenu.setMenuId(menuId);
                    roleMenus.add(roleMenu);
                });

                TenantUtils.execute(tenantId, () -> {
                    // 删除该角色对应的全部菜单
                    roleMenuMapper.deleteRoleMenuByRoleId(item.getRoleId());
                    // 再批量插入
                    if (roleMenus.size() > 0) {
                        roleMenuMapper.batchRoleMenu(roleMenus);
                    }
                });
            } else {
                roleIds.add(item.getRoleId());
            }
        });
        if (!roleIds.isEmpty()) {
            // 对角色列表中的角色，删除哪些不在租户套餐菜单范围内的菜单
            roleMenuMapper.deleteRoleMenuInRoleIdsAndNotInMenuIds(tenantId, roleIds.stream().toArray(Long[]::new), menuIds.stream().toArray(Long[]::new));
        }

        // 租户下所有登录用户强制下线
        kickoutTenantAllLoginUsers(tenantId);

        return true;
    }

    /**
     * 根据租户创建默认部门：部门默认名称为租户名称
     *
     * @param sysTenant 租户信息
     * @return 部门ID
     */
    private Long createTenantDefaultDept(SysTenant sysTenant) {
        // 新增部门
        SysDept dept = new SysDept();
        dept.setParentId(0L).setAncestors("0").setDeptName(sysTenant.getTenantName()).setOrderNum(0);
        dept.setCreateBy(sysTenant.getUserName());
        deptMapper.insertDept(dept);
        return dept.getDeptId();
    }

    /**
     * 根据租户创建默认租户管理员角色：角色默认名称为租户管理员，角色标识为tenant_admin
     *
     * @param sysTenant 租户信息
     * @return 角色ID
     */
    private Long createTenantAdminRole(SysTenant sysTenant) {
        // 新增角色
        SysRole role = new SysRole();
        role.setRoleName(DEFAULT_TENANT_ADMIN_ROLE_NAME).setRoleKey(DEFAULT_TENANT_ADMIN_ROLE_KEY)
                .setRoleSort(1).setDataScope("1").setMenuCheckStrictly(true).setDeptCheckStrictly(true).setIsSys(1);
        role.setCreateBy(sysTenant.getUserName());
        role.setRemark(DEFAULT_TENANT_ADMIN_ROLE_REMARK);
        roleMapper.insertRole(role);

        // 根据租户套餐ID查出套餐中菜单ID插入到角色-菜单表
        createTenantRoleMenu(sysTenant, role);
        return role.getRoleId();
    }

    /**
     * 创建租户的角色菜单对应关系
     *
     * @param sysTenant 租户
     * @param role      角色
     */
    private void createTenantRoleMenu(SysTenant sysTenant, SysRole role) {
        SysTenantPackage sysTenantPackage = sysTenantPackageMapper.selectSysTenantPackageByTenantPackageId(sysTenant.getTenantPackageId());
        String menuIds = sysTenantPackage.getMenuIds();
        if (StringUtils.isNotEmpty(menuIds)) {
            List<String> menuIdList = Arrays.asList(menuIds.split(","));

            List<SysRoleMenu> roleMenuList = menuIdList.stream().map(menuId -> {
                SysRoleMenu roleMenu = new SysRoleMenu();
                roleMenu.setRoleId(role.getRoleId());
                roleMenu.setMenuId(Convert.toLong(menuId));
                return roleMenu;
            }).collect(Collectors.toList());

            // 批量插入
            if (roleMenuList.size() > 0) {
                roleMenuMapper.batchRoleMenu(roleMenuList);
            }
        }
    }

    /**
     * 创建默认管理员用户：用户昵称默认为租户管理员
     *
     * @param sysTenant
     * @param deptId
     * @param roleId
     */
    private void createTenantAdminUser(SysTenant sysTenant, Long deptId, Long roleId) {
        // 新增用户
        SysUser user = new SysUser();
        user.setDeptId(deptId).setUserName(sysTenant.getUserName()).setNickName(DEFAULT_TENANT_ADMIN_ROLE_NAME).
                setRemark(DEFAULT_TENANT_ADMIN_ROLE_NAME);
        user.setPassword(SecurityUtils.encryptPassword(sysTenant.getPassword()));
        user.setCreateBy(SecurityUtils.getUsername());
        userMapper.insertUser(user);
        // 新增用户与角色管理
        List<SysUserRole> userRoleList = new ArrayList<SysUserRole>();
        userRoleList.add(new SysUserRole().setRoleId(roleId).setUserId(user.getUserId()));
        userRoleMapper.batchUserRole(userRoleList);
    }

    /**
     * 校验租户是否允许操作
     *
     * @param sysTenant 租户
     */
    private void checkTenantAllowed(SysTenant sysTenant) {
        // 内置租户，不允许删除
        if (StringUtils.isNotNull(sysTenant.getTenantId()) && UserConstants.DEFAULT_TENANT_ID == sysTenant.getTenantId()) {
            throw new ServiceException("不允许操作系统租户");
        }
    }

    /**
     * 踢出指定租户下所有的登录用户
     */
    private void kickoutTenantAllLoginUsers(Long tenantId) {
        Collection<String> keys = cacheService.keys(CacheConstants.LOGIN_TOKEN_KEY + "*");
        for (String key : keys) {
            LoginUser user = cacheService.getCacheObject(key.replace(productName + ":", ""));
            if (user.getUser().getTenantId() != null && user.getUser().getTenantId().equals(tenantId)) {
                cacheService.deleteObject(key);
            }
        }
    }
}
