package com.zondy.mapgis.system.controller;

import com.zondy.mapgis.common.controllerprefix.annotation.ManagerRestController;
import com.zondy.mapgis.common.core.web.controller.BaseController;
import com.zondy.mapgis.common.core.web.domain.AjaxResult;
import com.zondy.mapgis.common.core.web.page.TableDataInfo;
import com.zondy.mapgis.common.log.annotation.Log;
import com.zondy.mapgis.common.log.enums.BusinessType;
import com.zondy.mapgis.common.security.annotation.RequiresPermissions;
import com.zondy.mapgis.system.domain.SysRegisteredUser;
import com.zondy.mapgis.system.service.ISysRegisteredUserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

/**
 * 用户注册Controller
 *
 * @author mapgis
 * @date 2025-01-08
 */
@Tag(name = "用户注册管理", description = "用户注册控制器")
@ManagerRestController("/system/registeredUser")
public class SysRegisteredUserController extends BaseController {
    @Autowired
    private ISysRegisteredUserService sysRegisteredUserService;

    /**
     * 查询用户注册列表
     */
    @Operation(summary = "查询用户注册列表")
    @PreAuthorize("@ss.hasPermi('system:user:list')")
    @RequiresPermissions("system:user:list")
    @GetMapping("/list")
    public TableDataInfo list(SysRegisteredUser sysRegisteredUser) {
        startPage();
        List<SysRegisteredUser> list = sysRegisteredUserService.selectRegisteredUserList(sysRegisteredUser);
        return getDataTable(list);
    }

    /**
     * 审核用户注册
     */
    @Operation(summary = "审核用户注册")
    @PreAuthorize("@ss.hasPermi('system:user:edit')")
    @RequiresPermissions("system:user:edit")
    @Log(title = "用户注册", businessType = BusinessType.UPDATE)
    @PutMapping("/check")
    public AjaxResult check(@RequestBody SysRegisteredUser[] registeredUserList) {
        if (sysRegisteredUserService.checkRegisteredUserList(registeredUserList)) {
            return AjaxResult.success();
        }

        return error("审核注册用户失败，请联系管理员");
    }

    /**
     * 删除用户注册
     */
    @Operation(summary = "删除用户注册")
    @PreAuthorize("@ss.hasPermi('system:user:remove')")
    @RequiresPermissions("system:user:remove")
    @Log(title = "用户注册", businessType = BusinessType.DELETE)
    @DeleteMapping("/{registeredUserIds}")
    public AjaxResult remove(@PathVariable Long[] registeredUserIds) {
        return toAjax(sysRegisteredUserService.removeByIds(Arrays.asList(registeredUserIds)));
    }
}
