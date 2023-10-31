package com.zondy.mapgis.system.domain;

import com.zondy.mapgis.common.core.annotation.Excel;
import com.zondy.mapgis.common.core.web.domain.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotBlank;

/**
 * 租户套餐对象 sys_tenant_package
 *
 * @author mapgis
 * @date 2023-10-24
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
@Schema(name = "租户套餐对象")
public class SysTenantPackage extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 租户套餐编号
     */
    @Schema(description = "租户套餐编号")
    private Long tenantPackageId;

    /**
     * 租户套餐名称
     */
    @Schema(description = "租户套餐名称")
    @Excel(name = "租户套餐名称")
    @NotBlank(message = "租户套餐名称不能为空")
    private String tenantPackageName;

    /**
     * 关联的菜单编号
     */
    @Schema(description = "关联的菜单编号")
    @Excel(name = "关联的菜单编号")
    private String menuIds;

    /**
     * 租户套餐状态（0正常 1停用）
     */
    @Schema(description = "租户套餐状态（0正常 1停用）")
    @Excel(name = "租户套餐状态", readConverterExp = "0=正常,1=停用")
    private String status;

    /**
     * 删除标志（0代表存在 2代表删除）
     */
    @Schema(description = "删除标志（0代表存在 2代表删除）")
    private String delFlag;

}
