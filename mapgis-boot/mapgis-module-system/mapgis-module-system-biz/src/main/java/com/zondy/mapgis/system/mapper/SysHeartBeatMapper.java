package com.zondy.mapgis.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zondy.mapgis.system.domain.SysHeartBeat;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 系统心跳Mapper接口
 *
 * @author mapgis
 * @date 2025-01-06
 */
public interface SysHeartBeatMapper extends BaseMapper<SysHeartBeat> {
    /**
     * 查看心跳列表
     *
     * @param searchName 关键字
     * @param beginTime  开始时间
     * @param endTime    结束时间
     * @return
     */
    List<SysHeartBeat> selectHeartBeatList(@Param("searchName") String searchName,
                                           @Param("beginTime") String beginTime,
                                           @Param("endTime") String endTime);
}
