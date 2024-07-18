package com.zondy.mapgis.system.api.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.zondy.mapgis.common.core.annotation.Excel;
import com.zondy.mapgis.common.core.web.domain.BaseEntity;
import com.zondy.mapgis.common.core.xss.Xss;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import java.util.Date;

/**
 * 租户对象 sys_tenant
 *
 * @author mapgis
 * @date 2023-10-25
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
@Schema(name = "租户对象")
public class SysTenant extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 租户ID
     */
    @Schema(description = "租户ID")
    private Long tenantId;

    /**
     * 租户名称
     */
    @Schema(description = "租户名称")
    @Excel(name = "租户名称")
    @NotBlank(message = "租户名称不能为空")
    private String tenantName;

    /**
     * 租户标识
     */
    @Schema(description = "租户标识")
    @Excel(name = "租户标识")
    @NotBlank(message = "租户标识不能为空")
    @Size(min = 0, max = 100, message = "租户标识长度不能超过100个字符")
    private String tenantKey;

    /**
     * 租户管理员账号
     */
    @Schema(description = "租户管理员账号")
    @Excel(name = "租户管理员账号")
    @Xss(message = "用户账号不能包含脚本字符")
    @NotBlank(message = "租户管理员账号不能为空")
    @Size(min = 0, max = 30, message = "用户账号长度不能超过30个字符")
    private String userName;

    /**
     * 租户管理员密码
     */
    @Schema(description = "租户管理员密码")
    @NotBlank(message = "密码不能为空")
    private String password;

    /**
     * 租户套餐ID
     */
    @Schema(description = "租户套餐ID")
    @Excel(name = "租户套餐ID")
    private Long tenantPackageId;

    /**
     * 租赁结束时间
     */
    @Schema(description = "租赁结束时间")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "租赁结束时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date tenantTime;

    /**
     * 租户状态（0正常 1停用）
     */
    @Schema(description = "租户状态（0正常 1停用）")
    @Excel(name = "租户状态", readConverterExp = "0=正常,1=停用")
    private String status;

    /**
     * 删除标志（0代表存在 2代表删除）
     */
    @Schema(description = "删除标志（0代表存在 2代表删除）")
    private String delFlag;

    /**
     * 确认密码，租户新增租户管理员用户自定义密码时
     */
    private String confirmPassword;

    public SysTenant(Long tenantId) {
        this.tenantId = tenantId;
    }
}
