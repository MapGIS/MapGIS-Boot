package com.zondy.mapgis.system.controller;

import com.zondy.mapgis.common.controllerprefix.annotation.ManagerRestController;
import com.zondy.mapgis.common.core.exception.ServiceException;
import com.zondy.mapgis.common.core.utils.poi.ExcelUtil;
import com.zondy.mapgis.common.core.web.controller.BaseController;
import com.zondy.mapgis.common.core.web.domain.AjaxResult;
import com.zondy.mapgis.common.core.web.page.TableDataInfo;
import com.zondy.mapgis.common.log.annotation.Log;
import com.zondy.mapgis.common.log.enums.BusinessType;
import com.zondy.mapgis.common.security.annotation.RequiresPermissions;
import com.zondy.mapgis.common.security.utils.SecurityUtils;
import com.zondy.mapgis.system.api.domain.SysTenant;
import com.zondy.mapgis.system.api.service.ISysTenantService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * 租户Controller
 *
 * @author mapgis
 * @date 2023-10-25
 */
@Tag(name = "租户管理", description = "租户控制器")
@ManagerRestController("/system/tenant")
public class SysTenantController extends BaseController {
    @Autowired
    private ISysTenantService sysTenantService;

    /**
     * 查询租户列表
     */
    @Operation(summary = "查询租户列表")
    @PreAuthorize("@ss.hasPermi('system:tenant:list')")
    @RequiresPermissions("system:tenant:list")
    @GetMapping("/list")
    public TableDataInfo list(SysTenant sysTenant) {
        startPage();
        List<SysTenant> list = sysTenantService.selectSysTenantList(sysTenant);
        return getDataTable(list);
    }

    /**
     * 导出租户列表
     */
    @Operation(summary = "导出租户列表")
    @PreAuthorize("@ss.hasPermi('system:tenant:export')")
    @RequiresPermissions("system:tenant:export")
    @Log(title = "租户", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SysTenant sysTenant) {
        List<SysTenant> list = sysTenantService.selectSysTenantList(sysTenant);
        ExcelUtil<SysTenant> util = new ExcelUtil<SysTenant>(SysTenant.class);
        util.exportExcel(response, list, "租户数据");
    }

    /**
     * 获取租户详细信息
     */
    @Operation(summary = "获取租户详细信息")
    @PreAuthorize("@ss.hasPermi('system:tenant:query')")
    @RequiresPermissions("system:tenant:query")
    @GetMapping(value = "/{tenantId}")
    public AjaxResult getInfo(@PathVariable("tenantId") Long tenantId) {
        return success(sysTenantService.selectSysTenantByTenantId(tenantId));
    }

    /**
     * 新增租户
     */
    @Operation(summary = "新增租户")
    @PreAuthorize("@ss.hasPermi('system:tenant:add')")
    @RequiresPermissions("system:tenant:add")
    @Log(title = "租户", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SysTenant sysTenant) {
        if (!sysTenantService.checkTenantNameUnique(sysTenant)) {
            return error("新增租户'" + sysTenant.getTenantName() + "'失败，租户名称已存在");
        } else if (!sysTenantService.checkTenantKeyUnique(sysTenant)) {
            return error("新增租户'" + sysTenant.getTenantName() + "'失败，租户标识已存在");
        }
        sysTenant.setCreateBy(SecurityUtils.getUsername());
        return toAjax(sysTenantService.insertSysTenant(sysTenant));
    }

    /**
     * 修改租户
     */
    @Operation(summary = "修改租户")
    @PreAuthorize("@ss.hasPermi('system:tenant:edit')")
    @RequiresPermissions("system:tenant:edit")
    @Log(title = "租户", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SysTenant sysTenant) {
        if (!sysTenantService.checkTenantNameUnique(sysTenant)) {
            return error("修改租户'" + sysTenant.getTenantName() + "'失败，租户名称已存在");
        } else if (!sysTenantService.checkTenantKeyUnique(sysTenant)) {
            return error("修改租户'" + sysTenant.getTenantName() + "'失败，租户标识已存在");
        }
        sysTenant.setUpdateBy(SecurityUtils.getUsername());
        return toAjax(sysTenantService.updateSysTenant(sysTenant));
    }

    /**
     * 删除租户
     */
    @Operation(summary = "删除租户")
    @PreAuthorize("@ss.hasPermi('system:tenant:remove')")
    @RequiresPermissions("system:tenant:remove")
    @Log(title = "租户", businessType = BusinessType.DELETE)
    @DeleteMapping("/{tenantIds}")
    public AjaxResult remove(@PathVariable Long[] tenantIds) {
        return toAjax(sysTenantService.deleteSysTenantByTenantIds(tenantIds));
    }

    /**
     * 同步租户套餐
     *
     * @param tenantId        租户id
     * @param tenantPackageId 套餐id
     */
    @Operation(summary = "同步租户套餐")
    @PreAuthorize("@ss.hasPermi('system:tenant:edit')")
    @RequiresPermissions("system:tenant:edit")
    @Log(title = "租户", businessType = BusinessType.UPDATE)
    @GetMapping("/syncTenantPackage")
    public AjaxResult syncTenantPackage(@NotNull(message = "租户ID不能为空") Long tenantId,
                                        @NotNull(message = "套餐ID不能为空") Long tenantPackageId) {
        return toAjax(sysTenantService.syncTenantPackage(tenantId, tenantPackageId));
    }

    /**
     * 动态切换租户
     *
     * @param tenantId 租户ID
     */
    @Operation(summary = "动态切换租户")
    @GetMapping("/dynamic/{tenantId}")
    public AjaxResult dynamicTenant(@NotNull(message = "租户ID不能为空") @PathVariable Long tenantId) {
        if (SecurityUtils.getUserId() != 1L) {
            throw new ServiceException("没有权限动态切换租户");
        }

        SecurityUtils.setDynamicTenantId(String.valueOf(tenantId));
        return AjaxResult.success();
    }

    /**
     * 清除动态租户
     */
    @Operation(summary = "清除动态租户")
    @GetMapping("/dynamic/clear")
    public AjaxResult dynamicClear() {
        if (SecurityUtils.getUserId() != 1L) {
            throw new ServiceException("没有权限清除动态租户");
        }

        SecurityUtils.clearDynamicTenantId();
        return AjaxResult.success();
    }
}
