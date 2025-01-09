package com.zondy.mapgis.auth.api.domain.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 用户注册对象
 *
 * @author xiongbo
 * @since 2022/3/15 18:00
 */
@Data
@Schema(name = "用户注册对象")
public class RegisterBody extends LoginBody {
    /**
     * 确认密码，注册用户确认密码时
     */
    private String confirmPassword;

    /**
     * 昵称名称
     */
    private String nickname;

    /**
     * 部门ID
     */
    private Long deptId;

    /**
     * 邮箱
     */
    private String email;
}
