package com.zondy.mapgis.system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.zondy.mapgis.system.domain.SysHeartBeat;

import java.util.List;

/**
 * 系统心跳Service接口
 *
 * @author mapgis
 * @date 2025-01-06
 */
public interface ISysHeartBeatService extends IService<SysHeartBeat> {
    /**
     * 查询系统心跳列表
     *
     * @param searchName 关键字（可搜索项目路径、IP和进程号）
     * @param beginTime  心跳开始时间
     * @param endTime    心跳结束时间
     * @return 系统心跳集合
     */
    public List<SysHeartBeat> selectHeartBeatList(String searchName, String beginTime, String endTime);

    /**
     * 记录心跳
     *
     * @param heartBeat 心跳
     */
    public void record(SysHeartBeat heartBeat);
}
