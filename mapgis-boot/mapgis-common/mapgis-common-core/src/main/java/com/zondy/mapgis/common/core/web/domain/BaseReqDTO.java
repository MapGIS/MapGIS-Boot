package com.zondy.mapgis.common.core.web.domain;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * 基础数据传输请求对象
 *
 * @author xiongbo
 * @since 2026/1/4 14:22
 */
@Data
@Accessors(chain = true)
public abstract class BaseReqDTO implements Serializable {
    /**
     * 请求参数
     */
    @Schema(description = "请求参数")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private Map<String, Object> params = new HashMap<>();
}