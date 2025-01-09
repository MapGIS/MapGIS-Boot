package com.zondy.mapgis.system.mapper;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.zondy.mapgis.common.core.annotation.DataScope;
import com.zondy.mapgis.system.domain.SysRegisteredUser;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 用户注册Mapper接口
 *
 * @author mapgis
 * @date 2025-01-08
 */
public interface SysRegisteredUserMapper extends BaseMapper<SysRegisteredUser> {
    /**
     * 根据数据权限查询注册用户列表
     *
     * @param queryWrapper
     * @return
     */
    @DataScope(deptAlias = "r")
    List<SysRegisteredUser> selectListByDataScope(@Param(Constants.WRAPPER) Wrapper<SysRegisteredUser> queryWrapper);

    /**
     * 校验用户名称是否唯一
     *
     * @param userName 用户名称
     * @return 结果
     */
    @InterceptorIgnore(tenantLine = "1")
    public SysRegisteredUser checkUserNameUnique(String userName);
}
