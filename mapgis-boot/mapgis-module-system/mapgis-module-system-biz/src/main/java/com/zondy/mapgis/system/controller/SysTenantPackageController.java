package com.zondy.mapgis.system.controller;

import com.zondy.mapgis.common.controllerprefix.annotation.ManagerRestController;
import com.zondy.mapgis.common.core.utils.poi.ExcelUtil;
import com.zondy.mapgis.common.core.web.controller.BaseController;
import com.zondy.mapgis.common.core.web.domain.AjaxResult;
import com.zondy.mapgis.common.core.web.page.TableDataInfo;
import com.zondy.mapgis.common.log.annotation.Log;
import com.zondy.mapgis.common.log.enums.BusinessType;
import com.zondy.mapgis.common.security.annotation.RequiresPermissions;
import com.zondy.mapgis.common.security.utils.SecurityUtils;
import com.zondy.mapgis.system.domain.SysTenantPackage;
import com.zondy.mapgis.system.service.ISysTenantPackageService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 租户套餐Controller
 *
 * @author mapgis
 * @date 2023-10-24
 */
@Tag(name = "租户套餐管理", description = "租户套餐控制器")
@ManagerRestController("/system/tenantPackage")
public class SysTenantPackageController extends BaseController {
    @Autowired
    private ISysTenantPackageService sysTenantPackageService;

    /**
     * 查询租户套餐列表
     */
    @Operation(summary = "查询租户套餐列表")
    @PreAuthorize("@ss.hasPermi('system:tenantPackage:list')")
    @RequiresPermissions("system:tenantPackage:list")
    @GetMapping("/list")
    public TableDataInfo list(SysTenantPackage sysTenantPackage) {
        startPage();
        List<SysTenantPackage> list = sysTenantPackageService.selectSysTenantPackageList(sysTenantPackage);
        return getDataTable(list);
    }

    /**
     * 查询租户套餐精简列表
     */
    @GetMapping("/simpleList")
    public AjaxResult getSimpleList() {
        List<SysTenantPackage> list = sysTenantPackageService.getSimpleList();
        return AjaxResult.success(list);
    }

    /**
     * 导出租户套餐列表
     */
    @Operation(summary = "导出租户套餐列表")
    @PreAuthorize("@ss.hasPermi('system:tenantPackage:export')")
    @RequiresPermissions("system:tenantPackage:export")
    @Log(title = "租户套餐", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SysTenantPackage sysTenantPackage) {
        List<SysTenantPackage> list = sysTenantPackageService.selectSysTenantPackageList(sysTenantPackage);
        ExcelUtil<SysTenantPackage> util = new ExcelUtil<SysTenantPackage>(SysTenantPackage.class);
        util.exportExcel(response, list, "租户套餐数据");
    }

    /**
     * 获取租户套餐详细信息
     */
    @Operation(summary = "获取租户套餐详细信息")
    @PreAuthorize("@ss.hasPermi('system:tenantPackage:query')")
    @RequiresPermissions("system:tenantPackage:query")
    @GetMapping(value = "/{tenantPackageId}")
    public AjaxResult getInfo(@PathVariable("tenantPackageId") Long tenantPackageId) {
        return success(sysTenantPackageService.selectSysTenantPackageByTenantPackageId(tenantPackageId));
    }

    /**
     * 新增租户套餐
     */
    @Operation(summary = "新增租户套餐")
    @PreAuthorize("@ss.hasPermi('system:tenantPackage:add')")
    @RequiresPermissions("system:tenantPackage:add")
    @Log(title = "租户套餐", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SysTenantPackage sysTenantPackage) {
        sysTenantPackage.setCreateBy(SecurityUtils.getUsername());
        return toAjax(sysTenantPackageService.insertSysTenantPackage(sysTenantPackage));
    }

    /**
     * 修改租户套餐
     */
    @Operation(summary = "修改租户套餐")
    @PreAuthorize("@ss.hasPermi('system:tenantPackage:edit')")
    @RequiresPermissions("system:tenantPackage:edit")
    @Log(title = "租户套餐", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SysTenantPackage sysTenantPackage) {
        sysTenantPackage.setUpdateBy(SecurityUtils.getUsername());
        return toAjax(sysTenantPackageService.updateSysTenantPackage(sysTenantPackage));
    }

    /**
     * 删除租户套餐
     */
    @Operation(summary = "删除租户套餐")
    @PreAuthorize("@ss.hasPermi('system:tenantPackage:remove')")
    @RequiresPermissions("system:tenantPackage:remove")
    @Log(title = "租户套餐", businessType = BusinessType.DELETE)
    @DeleteMapping("/{tenantPackageIds}")
    public AjaxResult remove(@PathVariable Long[] tenantPackageIds) {
        return toAjax(sysTenantPackageService.deleteSysTenantPackageByTenantPackageIds(tenantPackageIds));
    }
}
