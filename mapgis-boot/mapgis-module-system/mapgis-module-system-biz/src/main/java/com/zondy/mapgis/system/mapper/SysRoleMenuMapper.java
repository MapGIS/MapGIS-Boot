package com.zondy.mapgis.system.mapper;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.zondy.mapgis.system.domain.SysRoleMenu;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 角色与菜单关联表 数据层
 *
 * @author xiongbo
 * @since 2022/3/15 18:00
 */
public interface SysRoleMenuMapper {
    /**
     * 查询菜单使用数量
     *
     * @param menuId 菜单ID
     * @return 结果
     */
    public int checkMenuExistRole(Long menuId);

    /**
     * 通过角色ID删除角色和菜单关联
     *
     * @param roleId 角色ID
     * @return 结果
     */
    public int deleteRoleMenuByRoleId(Long roleId);

    /**
     * 批量删除角色菜单关联信息
     *
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    public int deleteRoleMenu(Long[] ids);

    /**
     * 批量新增角色菜单信息
     *
     * @param roleMenuList 角色菜单列表
     * @return 结果
     */
    public int batchRoleMenu(List<SysRoleMenu> roleMenuList);

    /**
     * 通过租户ID删除角色和菜单关联
     *
     * @param tenantId 租户ID
     * @return 结果
     */
    @InterceptorIgnore(tenantLine = "1")
    public int deleteRoleMenuByTenantId(Long tenantId);

    /**
     * 通过租户ID删除角色和菜单关联
     *
     * @param ids 租户ID
     * @return 结果
     */
    @InterceptorIgnore(tenantLine = "1")
    public int deleteRoleMenuByTenantIds(Long[] ids);

    /**
     * 通过租户ID和菜单ID列表删除角色和菜单关联
     *
     * @param tenantId 租户ID
     * @param menuIds  菜单ID列表
     * @return 结果
     */
    @InterceptorIgnore(tenantLine = "1")
    public int deleteRoleMenuByTenantIdAndMenuIds(@Param("tenantId") Long tenantId, @Param("menuIds") Long[] menuIds);

    /**
     * 删除指定租户下在角色ID列表中但是不在菜单列表中的角色和菜单关联
     *
     * @param tenantId 租户ID
     * @param roleIds  角色ID列表
     * @param menuIds  菜单ID列表
     * @return 结果
     */
    @InterceptorIgnore(tenantLine = "1")
    public int deleteRoleMenuInRoleIdsAndNotInMenuIds(@Param("tenantId") Long tenantId, @Param("roleIds") Long[] roleIds,
                                                      @Param("menuIds") Long[] menuIds);
}
