package com.zondy.mapgis.system.api.domain;

import lombok.Data;

import java.util.Date;

/**
 * 服务令牌配置对象
 *
 * @author xiongbo
 * @since 2026/1/8 14:32
 */
@Data
public class SysServiceTokenConfig {
    /**
     * 服务令牌ID
     */
    private Long serviceTokenId;

    /**
     * 令牌值
     */
    private String tokenValue;

    /**
     * 令牌所属用户名称
     */
    private String userName;

    /**
     * 过期时间
     */
    private Date expireTime;

    /**
     * 访问策略
     */
    private Long limitType;

    /**
     * 限制信息
     */
    private String limitInfo;

    /**
     * 有效期限
     */
    private String duration;

    /**
     * 是否禁用
     */
    private Long disabled;

    /**
     * 总访问次数
     */
    private Long totalCount;

    /**
     * 已访问次数
     */
    private Long visitCount;

    /**
     * 创建者
     */
    private String createBy;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 更新者
     */
    private String updateBy;

    /**
     * 更新时间
     */
    private Date updateTime;
}
