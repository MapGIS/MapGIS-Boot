package com.zondy.mapgis.system.api.domain;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

/**
 * 用户注册配置对象
 *
 * @author xiongbo
 * @since 2022/11/11 15:21
 */
@Data
public class SysRegisterConfig {
    /**
     * 是否启用
     */
    Boolean enabled;

    /**
     * 注册用户的默认角色
     */
    Long[] defaultRoleIds;

    /**
     * 是否启用注册用户审核
     */
    @JsonProperty(required = false)
    Boolean enabledCheck;

    /**
     * 是否邮件通知审核结果
     */
    @JsonProperty(required = false)
    Boolean enabledEmailNotification;

    /**
     * 是否填写昵称
     */
    @JsonProperty(required = false)
    Boolean enabledNickname;

    /**
     * 昵称是否必填
     */
    @JsonProperty(required = false)
    Boolean enabledNicknameRequired;

    /**
     * 是否填写部门
     */
    @JsonProperty(required = false)
    Boolean enabledDepartment;

    /**
     * 部门是否必填
     */
    @JsonProperty(required = false)
    Boolean enabledDepartmentRequired;

    /**
     * 是否填写邮箱
     */
    @JsonProperty(required = false)
    Boolean enabledEmail;

    /**
     * 邮箱是否必填
     */
    @JsonProperty(required = false)
    Boolean enabledEmailRequired;

    public SysRegisterConfig() {
        enabled = true;
        defaultRoleIds = new Long[0];
        enabledCheck = false;
        enabledEmailNotification = false;
        enabledNickname = false;
        enabledNicknameRequired = false;
        enabledDepartment = false;
        enabledDepartmentRequired = false;
        enabledEmail = false;
        enabledEmailRequired = false;
    }
}
