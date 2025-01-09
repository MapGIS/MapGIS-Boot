package com.zondy.mapgis.system.api;

import com.zondy.mapgis.common.core.domain.R;
import com.zondy.mapgis.system.api.domain.*;
import com.zondy.mapgis.system.api.model.LoginUser;

import java.util.List;
import java.util.Map;

/**
 * 系统服务API，提供其他独立模块调用
 *
 * @author xiongbo
 * @since 2022/3/15 18:00
 */
public interface ISysServiceApi {
    /**
     * 通过用户名查询用户信息
     *
     * @param username 用户名
     * @param source   请求来源
     * @return 结果
     */
    public R<LoginUser> getUserInfo(String username, String source);

    /**
     * 注册用户信息
     *
     * @param sysUser     用户信息
     * @param exemptCheck 是否免审
     * @param source      请求来源
     * @return 结果
     */
    public R<Boolean> registerUserInfo(SysUser sysUser, Boolean exemptCheck, String source);

    /**
     * 修改用户信息
     *
     * @param sysUser 用户信息
     * @param source  请求来源
     * @return 结果
     */
    public R<Boolean> updateUserProfile(SysUser sysUser, String source);

    /**
     * 保存系统日志
     *
     * @param sysOperLog 日志实体
     * @param source     请求来源
     * @return 结果
     */
    public R<Boolean> saveLog(SysOperLog sysOperLog, String source);

    /**
     * 保存访问记录
     *
     * @param sysLogininfor 访问实体
     * @param source        请求来源
     * @return 结果
     */
    public R<Boolean> saveLogininfor(SysLogininfor sysLogininfor, String source);

    /**
     * 获取授权用户列表
     *
     * @param user   查询条件
     * @param source 请求来源
     * @return 结果
     */
    public R<List<SysAuthUser>> selectAuthUserList(SysAuthUser user, String source);

    /**
     * 根据uuid查询用户信息
     *
     * @param uuid   唯一信息
     * @param source 请求来源
     * @return 结果
     */
    public R<SysUser> selectUserByAuthUuid(String uuid, String source);

    /**
     * 新增第三方授权信息
     *
     * @param authUser 用户信息
     * @param source   请求来源
     * @return 结果
     */
    public R<Boolean> saveAuthUser(SysAuthUser authUser, String source);

    /**
     * 更新第三方授权用户信息
     *
     * @param authUser 授权用户信息
     * @param source   请求来源
     * @return 结果
     */
    public R<Boolean> updateAuthUser(SysAuthUser authUser, String source);

    /**
     * 根据键名查询参数配置信息
     *
     * @param configKey 参数键名
     * @return 参数键值
     */
    public R<String> selectConfigValueByKey(String configKey, String source);

    /**
     * 更新参数配置信息
     *
     * @param simpleConfig 参数配置信息
     * @return 结果
     */
    public R<Boolean> updateConfig(SysSimpleConfig simpleConfig, String source);

    /**
     * 获取第三方登录配置列表
     *
     * @param type   第三方登录平台
     * @param source 请求来源
     * @return 结果
     */
    public R<SysAuthConfig> selectAuthConfigByType(String type, String source);

    /**
     * 保存服务性能数据
     *
     * @param sysServerPerformanceData 服务性能数据
     * @param source                   请求来源
     * @return 结果
     */
    public R<Boolean> savePerformanceMonitorRecord(SysServerPerformanceData sysServerPerformanceData, String source);

    /**
     * 保存HTTP访问记录
     *
     * @param httpAccess 访问实体
     * @param source     请求来源
     * @return 结果
     */
    public R<Boolean> saveAccessLog(SysHttpAccess httpAccess, String source);

    /**
     * 获取指定用户的角色列表
     *
     * @param userId 用户id
     * @param source 请求来源
     * @return 角色ID列表
     */
    public R<List<Long>> selectRolesByUserId(Long userId, String source);

    /**
     * 获取指定用户的详情
     *
     * @param userId 用户id
     * @param source 请求来源
     * @return 用户的详情
     */
    public R<SysUser> getSysUserById(Long userId, String source);

    /**
     * 获取用户列表
     *
     * @param sysUser 查询条件
     * @param source  请求来源
     * @return 用户列表
     */
    public R<List<SysUser>> getUserList(SysUser sysUser, String source);

    /**
     * 获取实时的监控信息
     *
     * @return 监控信息
     */
    R<Map<String, Object>> getMonitorInfo(String source);

    /**
     * 获取指定时间周期内的监控信息
     *
     * @param beginTime 开始时间
     * @param endTime   结束时间
     * @return 监控信息
     */
    R<Map<String, Object>> getMonitorInfoBetweenTime(String beginTime, String endTime, String source);

    /**
     * 根据租户ID获取租户信息
     *
     * @param tenantId 租户ID
     * @param source   请求来源
     * @return 租户信息
     */
    R<SysTenant> getTenantInfo(Long tenantId, String source);

    /**
     * 获取所有租户信息
     *
     * @param sysTenant 查询条件
     * @param source    请求来源
     * @return 所有租户信息
     */
    R<List<SysTenant>> getTenantList(SysTenant sysTenant, String source);

    /**
     * 添加租户
     *
     * @param tenantInfo 租户信息
     * @param source     请求来源
     * @return 租户信息
     */
    R<Integer> insertTenant(SysTenant tenantInfo, String source);

    /**
     * 更新租户信息
     *
     * @param tenantInfo 租户信息
     * @param source     请求来源
     * @return 租户信息
     */
    R<Integer> updateTenant(SysTenant tenantInfo, String source);

    /**
     * 删除租户信息
     *
     * @param tenantId 租户ID，用逗号连接
     * @param source   请求来源
     * @return 租户信息
     */
    R<Integer> deleteTenant(String tenantId, String source);
}
