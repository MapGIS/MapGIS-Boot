package com.zondy.mapgis.system.mapper;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.zondy.mapgis.system.api.domain.SysRole;

import java.util.List;

/**
 * 角色表 数据层
 *
 * @author xiongbo
 * @since 2022/3/15 18:00
 */
public interface SysRoleMapper {
    /**
     * 根据条件分页查询角色数据
     *
     * @param role 角色信息
     * @return 角色数据集合信息
     */
    public List<SysRole> selectRoleList(SysRole role);

    /**
     * 根据用户ID查询角色
     *
     * @param userId 用户ID
     * @return 角色列表
     */
    @InterceptorIgnore(tenantLine = "1")
    public List<SysRole> selectRolePermissionByUserId(Long userId);

    /**
     * 查询所有角色
     *
     * @return 角色列表
     */
    public List<SysRole> selectRoleAll();

    /**
     * 根据用户ID获取角色选择框列表
     *
     * @param userId 用户ID
     * @return 选中角色ID列表
     */
    public List<Long> selectRoleListByUserId(Long userId);

    /**
     * 通过角色ID查询角色
     *
     * @param roleId 角色ID
     * @return 角色对象信息
     */
    public SysRole selectRoleById(Long roleId);

    /**
     * 根据用户ID查询角色
     *
     * @param userName 用户名
     * @return 角色列表
     */
    public List<SysRole> selectRolesByUserName(String userName);

    /**
     * 校验角色名称是否唯一
     *
     * @param roleName 角色名称
     * @return 角色信息
     */
    public SysRole checkRoleNameUnique(String roleName);

    /**
     * 校验角色权限是否唯一
     *
     * @param roleKey 角色权限
     * @return 角色信息
     */
    public SysRole checkRoleKeyUnique(String roleKey);

    /**
     * 修改角色信息
     *
     * @param role 角色信息
     * @return 结果
     */
    public int updateRole(SysRole role);

    /**
     * 新增角色信息
     *
     * @param role 角色信息
     * @return 结果
     */
    public int insertRole(SysRole role);

    /**
     * 通过角色ID删除角色
     *
     * @param roleId 角色ID
     * @return 结果
     */
    public int deleteRoleById(Long roleId);

    /**
     * 批量删除角色信息
     *
     * @param roleIds 需要删除的角色ID
     * @return 结果
     */
    public int deleteRoleByIds(Long[] roleIds);

    /**
     * 批量删除角色信息-根据租户
     *
     * @param ids 需要删除的租户ID
     * @return 结果
     */
    @InterceptorIgnore(tenantLine = "1")
    public int deleteRoleByTenantId(Long[] ids);

    /**
     * 通过租户id查询当前租户的管理员角色
     *
     * @param tenantId 租户ID
     * @return 角色对象信息
     */
    @InterceptorIgnore(tenantLine = "1")
    public SysRole selectTenantAdminRoleByTenantId(Long tenantId);

    /**
     * 通过租户id查询当前租户下的角色列表
     *
     * @param tenantId 租户ID
     * @return 角色对象信息
     */
    @InterceptorIgnore(tenantLine = "1")
    public List<SysRole> selectTenantRoleListByTenantId(Long tenantId);
}
