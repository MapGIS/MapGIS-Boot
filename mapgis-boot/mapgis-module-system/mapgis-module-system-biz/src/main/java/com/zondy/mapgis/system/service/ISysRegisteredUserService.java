package com.zondy.mapgis.system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.zondy.mapgis.system.api.domain.SysUser;
import com.zondy.mapgis.system.domain.SysRegisteredUser;

import java.util.List;

/**
 * 用户注册Service接口
 *
 * @author mapgis
 * @date 2025-01-08
 */
public interface ISysRegisteredUserService extends IService<SysRegisteredUser> {
    /**
     * 查询用户注册列表
     *
     * @param sysRegisteredUser 用户注册
     * @return 用户注册集合
     */
    public List<SysRegisteredUser> selectRegisteredUserList(SysRegisteredUser sysRegisteredUser);

    /**
     * 校验用户名称是否唯一
     *
     * @param user 用户信息
     * @return 结果
     */
    public boolean checkUserNameUnique(SysUser user);

    /**
     * 注册用户信息
     *
     * @param user 用户信息
     * @return 结果
     */
    public boolean registerUser(SysUser user);


    /**
     * 审核注册用户
     *
     * @param sysRegisteredUserList 注册用户列表
     * @return 审核结果
     */
    public boolean checkRegisteredUserList(SysRegisteredUser[] sysRegisteredUserList);
}
