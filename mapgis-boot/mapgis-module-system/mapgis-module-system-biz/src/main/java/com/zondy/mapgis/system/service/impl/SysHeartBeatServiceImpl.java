package com.zondy.mapgis.system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zondy.mapgis.system.domain.SysHeartBeat;
import com.zondy.mapgis.system.mapper.SysHeartBeatMapper;
import com.zondy.mapgis.system.service.ISysHeartBeatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 系统心跳Service业务层处理
 *
 * @author mapgis
 * @date 2025-01-06
 */
@Service
public class SysHeartBeatServiceImpl extends ServiceImpl<SysHeartBeatMapper, SysHeartBeat> implements ISysHeartBeatService {
    @Autowired
    private SysHeartBeatMapper sysHeartBeatMapper;

    /**
     * 查询系统心跳列表
     *
     * @param searchName 关键字（可搜索项目路径、IP和进程号）
     * @param beginTime  心跳开始时间
     * @param endTime    心跳结束时间
     * @return 系统心跳集合
     */
    @Override
    public List<SysHeartBeat> selectHeartBeatList(String searchName, String beginTime, String endTime) {
        List<SysHeartBeat> sysHeartBeatList = sysHeartBeatMapper.selectHeartBeatList(searchName, beginTime, endTime);
        return sysHeartBeatList;
    }

    /**
     * 记录心跳
     *
     * @param heartBeat 心跳
     */
    @Override
    public void record(SysHeartBeat heartBeat) {
        final SysHeartBeat heartBeatOld = sysHeartBeatMapper.selectOne(new LambdaQueryWrapper<SysHeartBeat>()
                .eq(SysHeartBeat::getProjectPath, heartBeat.getProjectPath())
                .eq(SysHeartBeat::getServerIp, heartBeat.getServerIp())
                .eq(SysHeartBeat::getProcessNo, heartBeat.getProcessNo()));

        if (heartBeatOld == null) {
            sysHeartBeatMapper.insert(heartBeat);
        } else {
            SysHeartBeat heartBeatNew = new SysHeartBeat();

            heartBeatNew.setHeartBeatId(heartBeatOld.getHeartBeatId());
            heartBeatNew.setProcessStartTime(heartBeatOld.getProcessStartTime());
            heartBeatNew.setHeartBeatTime(heartBeat.getHeartBeatTime());
            sysHeartBeatMapper.updateById(heartBeatNew);
        }
    }
}
