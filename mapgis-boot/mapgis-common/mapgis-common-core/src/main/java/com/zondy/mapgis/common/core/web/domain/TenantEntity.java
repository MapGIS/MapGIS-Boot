package com.zondy.mapgis.common.core.web.domain;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * 租户Entity基类
 *
 * @author xiongbo
 * @since 2023/10/23 10:08
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
public class TenantEntity extends BaseEntity {
    /**
     * 租户ID
     */
    Long tenantId;
}
