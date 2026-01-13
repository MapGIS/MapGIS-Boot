package com.zondy.mapgis.system.dto;

import com.zondy.mapgis.common.core.web.domain.BaseReqDTO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 服务令牌传输请求对象
 *
 * @author xiongbo
 * @since 2026/1/4 14:45
 */
@Data
@Accessors(chain = true)
@Schema(name = "服务令牌传输请求对象")
public class SysServiceTokenReqDTO extends BaseReqDTO {
    /**
     * 服务令牌ID
     */
    @Schema(description = "服务令牌ID")
    private Long serviceTokenId;

    /**
     * 令牌值
     */
    @Schema(description = "令牌值")
    private String tokenValue;

    /**
     * 令牌所属用户名称
     */
    @Schema(description = "用户名称")
    private String userName;

    /**
     * 令牌所属用户密码
     */
    @Schema(description = "用户密码")
    private String password;

    /**
     * 访问策略
     */
    @Schema(description = "访问策略（1:令牌 2:令牌+ip 3:令牌+refer）")
    private Long limitType;

    /**
     * 限制信息
     */
    @Schema(description = "限制信息，不同访问策略对应的客户端信息")
    private String limitInfo;

    /**
     * 有效期限
     */
    @Schema(description = "有效期限")
    private String duration;

    /**
     * 是否禁用
     */
    @Schema(description = "是否禁用")
    private Long disabled;

    /**
     * 总访问次数
     */
    @Schema(description = "总访问次数")
    private Long totalCount;
}
