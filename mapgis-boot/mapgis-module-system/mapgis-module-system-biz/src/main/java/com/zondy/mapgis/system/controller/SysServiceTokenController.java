package com.zondy.mapgis.system.controller;

import com.zondy.mapgis.common.cache.service.ICacheService;
import com.zondy.mapgis.common.controllerprefix.annotation.ManagerRestController;
import com.zondy.mapgis.common.core.constant.CacheConstants;
import com.zondy.mapgis.common.core.constant.SecurityConstants;
import com.zondy.mapgis.common.core.domain.R;
import com.zondy.mapgis.common.core.utils.StringUtils;
import com.zondy.mapgis.common.core.utils.poi.ExcelUtil;
import com.zondy.mapgis.common.core.web.controller.BaseController;
import com.zondy.mapgis.common.core.web.domain.AjaxResult;
import com.zondy.mapgis.common.core.web.page.TableDataInfo;
import com.zondy.mapgis.common.log.annotation.Log;
import com.zondy.mapgis.common.log.enums.BusinessType;
import com.zondy.mapgis.common.security.annotation.RequiresPermissions;
import com.zondy.mapgis.common.security.utils.BaseSecurityUtils;
import com.zondy.mapgis.system.api.ISysServiceApi;
import com.zondy.mapgis.system.api.domain.SysUser;
import com.zondy.mapgis.system.api.model.LoginUser;
import com.zondy.mapgis.system.dto.SysServiceTokenReqDTO;
import com.zondy.mapgis.system.dto.SysServiceTokenRespDTO;
import com.zondy.mapgis.system.service.ISysServiceTokenService;
import com.zondy.mapgis.system.service.ISysUserOnlineService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ServerWebInputException;

import javax.servlet.http.HttpServletResponse;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

/**
 * 服务令牌Controller
 *
 * @author mapgis
 * @date 2024-11-24
 */
@Tag(name = "服务令牌管理", description = "服务令牌控制器")
@ManagerRestController("/system/token")
public class SysServiceTokenController extends BaseController {
    @Autowired
    private ISysServiceTokenService sysServiceTokenService;

    @Autowired
    private ISysUserOnlineService userOnlineService;

    @Autowired
    private ISysServiceApi sysServiceApi;

    @Autowired
    private ICacheService cacheService;

    /**
     * 产品名称
     */
    @Value("${mapgis.product.full-name}")
    public String name;

    /**
     * 查询服务令牌列表
     */
    @Operation(summary = "查询服务令牌列表")
    @PreAuthorize("@ss.hasPermi('system:serviceToken:list')")
    @RequiresPermissions("system:serviceToken:list")
    @GetMapping("/list")
    public TableDataInfo list(SysServiceTokenReqDTO sysServiceTokenReqDTO) {
        startPage();
        List<SysServiceTokenRespDTO> list = sysServiceTokenService.selectSysServiceTokenList(sysServiceTokenReqDTO);
        return getDataTable(list);
    }

    /**
     * 导出服务令牌列表
     */
    @Operation(summary = "导出服务令牌列表")
    @PreAuthorize("@ss.hasPermi('system:serviceToken:export')")
    @RequiresPermissions("system:serviceToken:export")
    @Log(title = "服务令牌", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SysServiceTokenReqDTO sysServiceTokenReqDTO) {
        List<SysServiceTokenRespDTO> list = sysServiceTokenService.selectSysServiceTokenList(sysServiceTokenReqDTO);
        ExcelUtil<SysServiceTokenRespDTO> util = new ExcelUtil<SysServiceTokenRespDTO>(SysServiceTokenRespDTO.class);
        util.exportExcel(response, list, "服务令牌数据");
    }

    /**
     * 获取服务令牌详细信息
     */
    @Operation(summary = "获取服务令牌详细信息")
    @PreAuthorize("@ss.hasPermi('system:serviceToken:query')")
    @RequiresPermissions("system:serviceToken:query")
    @GetMapping(value = "/{serviceTokenId}")
    public AjaxResult getInfo(@PathVariable("serviceTokenId") Long serviceTokenId) {
        return success(sysServiceTokenService.getSysServiceTokenById(serviceTokenId));
    }

    /**
     * 新增服务令牌
     */
    @Operation(summary = "新增服务令牌")
    @PreAuthorize("@ss.hasPermi('system:serviceToken:add')")
    @RequiresPermissions("system:serviceToken:add")
    @Log(title = "服务令牌", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SysServiceTokenReqDTO sysServiceTokenReqDTO) {
        // 验证用户名密码是否正确
        R<LoginUser> userR = sysServiceApi.getUserInfo(sysServiceTokenReqDTO.getUserName(), SecurityConstants.INNER);

        if (userR == null || userR.getData() == null || userR.getData().getUser() == null) {
            throw new ServerWebInputException("用户名或密码错误");
        }

        SysUser user = userR.getData().getUser();

        if (!BaseSecurityUtils.matchesPassword(sysServiceTokenReqDTO.getPassword(), user.getPassword())) {
            throw new ServerWebInputException("用户名或密码错误");
        }

        return toAjax(sysServiceTokenService.saveSysServiceToken(user.getUserId(), sysServiceTokenReqDTO));
    }

    /**
     * 修改服务令牌
     */
    @Operation(summary = "修改服务令牌")
    @PreAuthorize("@ss.hasPermi('system:serviceToken:edit')")
    @RequiresPermissions("system:serviceToken:edit")
    @Log(title = "服务令牌", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SysServiceTokenReqDTO sysServiceTokenReqDTO) {
        return toAjax(sysServiceTokenService.updateSysServiceTokenById(sysServiceTokenReqDTO));
    }

    /**
     * 删除服务令牌
     */
    @Operation(summary = "删除服务令牌")
    @PreAuthorize("@ss.hasPermi('system:serviceToken:remove')")
    @RequiresPermissions("system:serviceToken:remove")
    @Log(title = "服务令牌", businessType = BusinessType.DELETE)
    @DeleteMapping("/{serviceTokenIds}")
    public AjaxResult remove(@PathVariable Long[] serviceTokenIds) {
        return toAjax(sysServiceTokenService.removeSysServiceTokenByIds(Arrays.asList(serviceTokenIds)));
    }

    @Operation(summary = "刷新服务令牌缓存")
    @PreAuthorize("@ss.hasPermi('system:serviceToken:edit')")
    @RequiresPermissions("system:serviceToken:edit")
    @Log(title = "服务令牌", businessType = BusinessType.UPDATE)
    @PostMapping("/refreshCache")
    public AjaxResult refreshCache() {
        Collection<String> keys = cacheService.keys(CacheConstants.LOGIN_TOKEN_KEY + "*");
        for (String key : keys) {
            LoginUser user = cacheService.getCacheObject(key.replace(name + ":", ""));
            if (StringUtils.isNotNull(user) && user.isServiceTokenAuth()) {
                cacheService.deleteObject(key.replace(name + ":", ""));
            }
        }
        return success();
    }
}
