package com.zondy.mapgis.system.api.domain;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 简单配置对象
 *
 * @author xiongbo
 * @since 2024/9/11 17:11
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(name = "简单配置对象")
public class SysSimpleConfig {
    /**
     * 参数键名
     */
    private String configKey;

    /**
     * 参数键值
     */
    private String configValue;
}
