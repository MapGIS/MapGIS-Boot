package com.zondy.mapgis.system.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.zondy.mapgis.common.core.annotation.Excel;
import com.zondy.mapgis.common.core.web.domain.BaseRespDTO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.Date;

/**
 * 服务令牌传输响应对象
 *
 * @author xiongbo
 * @since 2026/1/4 14:06
 */
@Data
@Accessors(chain = true)
@Schema(name = "服务令牌传输响应对象")
public class SysServiceTokenRespDTO extends BaseRespDTO {
    /**
     * 服务令牌ID
     */
    @Schema(description = "服务令牌ID")
    private Long serviceTokenId;

    /**
     * 令牌值
     */
    @Schema(description = "令牌值")
    @Excel(name = "令牌值")
    private String tokenValue;

    /**
     * 令牌所属用户名称
     */
    @Schema(description = "用户名称")
    private String userName;

    /**
     * 过期时间
     */
    @Schema(description = "过期时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "过期时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date expireTime;

    /**
     * 访问策略
     */
    @Schema(description = "访问策略（1:令牌 2:令牌+ip 3:令牌+refer）")
    @Excel(name = "访问策略")
    private Long limitType;

    /**
     * 限制信息
     */
    @Schema(description = "限制信息，不同访问策略对应的客户端信息")
    @Excel(name = "限制信息")
    private String limitInfo;

    /**
     * 有效期限
     */
    @Schema(description = "有效期限")
    @Excel(name = "有效期限")
    private String duration;

    /**
     * 是否禁用
     */
    @Schema(description = "是否禁用")
    @Excel(name = "是否禁用")
    private Long disabled;

    /**
     * 总访问次数
     */
    @Schema(description = "总访问次数")
    private Long totalCount;

    /**
     * 已访问次数
     */
    @Schema(description = "已访问次数")
    private Long visitCount;
}
