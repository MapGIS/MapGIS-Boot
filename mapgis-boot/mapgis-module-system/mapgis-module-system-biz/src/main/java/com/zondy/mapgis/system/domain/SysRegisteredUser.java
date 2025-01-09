package com.zondy.mapgis.system.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.zondy.mapgis.common.core.annotation.Excel;
import com.zondy.mapgis.common.core.web.domain.TenantBaseDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * 用户注册对象 sys_registered_user
 *
 * @author mapgis
 * @date 2025-01-08
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
@TableName("sys_registered_user")
@Schema(name = "用户注册对象")
public class SysRegisteredUser extends TenantBaseDO {
    private static final long serialVersionUID = 1L;

    /**
     * 注册用户ID
     */
    @Schema(description = "注册用户ID")
    @TableId(type = IdType.AUTO)
    private Long registeredUserId;

    /**
     * 用户账号
     */
    @Schema(description = "用户账号")
    @Excel(name = "用户账号")
    private String registeredUserName;

    /**
     * 用户昵称
     */
    @Schema(description = "用户昵称")
    @Excel(name = "用户昵称")
    private String registeredNickName;

    /**
     * 预加入部门ID
     */
    @Schema(description = "预加入部门ID")
    @Excel(name = "预加入部门ID")
    private Long deptId;

    /**
     * 注册信息
     */
    @Schema(description = "注册信息")
    private String registeredInfo;

    /**
     * 审核状态【0 审核中、1 审核通过、2 审核不通过】
     */
    @Schema(description = "审核状态【0 审核中、1 审核通过、2 审核不通过】")
    @Excel(name = "审核状态【0 审核中、1 审核通过、2 审核不通过】")
    private Integer checkStatus;

    /**
     * 审核人
     */
    @Schema(description = "审核人")
    @Excel(name = "审核人")
    private String checkUser;

    /**
     * 审核信息
     */
    @Schema(description = "审核信息")
    @Excel(name = "审核信息")
    private String checkInfo;

    @Data
    public static class SysRegisteredInfo {
        /**
         * 密码
         */
        private String password;

        /**
         * 用户邮箱
         */
        private String email;

        /**
         * 角色组
         */
        private Long[] roleIds;
    }
}
