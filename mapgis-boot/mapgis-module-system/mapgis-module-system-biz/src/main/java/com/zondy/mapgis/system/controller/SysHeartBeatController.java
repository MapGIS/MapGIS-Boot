package com.zondy.mapgis.system.controller;

import com.zondy.mapgis.common.controllerprefix.annotation.ManagerRestController;
import com.zondy.mapgis.common.core.validation.DateTimePattern;
import com.zondy.mapgis.common.core.web.controller.BaseController;
import com.zondy.mapgis.common.core.web.page.TableDataInfo;
import com.zondy.mapgis.common.security.annotation.RequiresPermissions;
import com.zondy.mapgis.system.domain.SysHeartBeat;
import com.zondy.mapgis.system.service.ISysHeartBeatService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

/**
 * 系统心跳Controller
 *
 * @author mapgis
 * @date 2025-01-06
 */
@Tag(name = "系统心跳管理", description = "系统心跳控制器")
@ManagerRestController("/system/heartBeat")
public class SysHeartBeatController extends BaseController {
    @Autowired
    private ISysHeartBeatService sysHeartBeatService;

    /**
     * 查询系统心跳列表
     */
    @Operation(summary = "查询系统心跳列表")
    @PreAuthorize("@ss.hasPermi('monitor:heartBeat:list')")
    @RequiresPermissions("monitor:heartBeat:list")
    @GetMapping("/list")
    public TableDataInfo list(@RequestParam(value = "searchName", required = false) String searchName,
                              @RequestParam(value = "beginTime", required = false) @DateTimePattern(message = "beginTime参数格式不合法") String beginTime,
                              @RequestParam(value = "endTime", required = false) @DateTimePattern(message = "endTime参数格式不合法") String endTime) {
        startPage();
        List<SysHeartBeat> list = sysHeartBeatService.selectHeartBeatList(searchName, beginTime, endTime);
        return getDataTable(list);
    }
}
