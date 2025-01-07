package com.zondy.mapgis.system.domain;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.zondy.mapgis.common.core.annotation.Excel;
import com.zondy.mapgis.common.core.mybatis.SmartDateTypeHandler;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;

/**
 * 系统心跳对象 sys_heart_beat
 *
 * @author mapgis
 * @date 2025-01-06
 */
@Data
@Accessors(chain = true)
@TableName("sys_heart_beat")
@Schema(name = "系统心跳对象")
public class SysHeartBeat implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 心跳id
     */
    @Schema(description = "心跳id")
    @TableId(type = IdType.AUTO)
    private Long heartBeatId;

    /**
     * 项目路径
     */
    @Schema(description = "项目路径")
    @Excel(name = "项目路径")
    private String projectPath;

    /**
     * 服务器ip
     */
    @Schema(description = "服务器ip")
    @Excel(name = "服务器ip")
    private String serverIp;

    /**
     * 进程号
     */
    @Schema(description = "进程号")
    @Excel(name = "进程号")
    private String processNo;

    /**
     * 进程开始时间
     */
    @Schema(description = "进程开始时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "进程开始时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    @TableField(fill = FieldFill.INSERT_UPDATE, typeHandler = SmartDateTypeHandler.class)
    private Date processStartTime;

    /**
     * 心跳时间
     */
    @Schema(description = "心跳时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "心跳时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    @TableField(fill = FieldFill.INSERT_UPDATE, typeHandler = SmartDateTypeHandler.class)
    private Date heartBeatTime;
}
