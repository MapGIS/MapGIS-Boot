package com.zondy.mapgis.common.core.web.domain;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * 支持租户的基础DO
 * Created on 2024/4/14
 *
 * @author Chelsea
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
public abstract class TenantBaseDO extends BaseDO {

    /**
     * 租户id
     */
    private Long tenantId;
}
