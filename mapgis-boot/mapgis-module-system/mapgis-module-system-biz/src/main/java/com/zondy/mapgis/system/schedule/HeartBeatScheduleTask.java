package com.zondy.mapgis.system.schedule;

import cn.hutool.core.net.NetUtil;
import com.zondy.mapgis.system.domain.SysHeartBeat;
import com.zondy.mapgis.system.service.ISysHeartBeatService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.lang.management.ManagementFactory;
import java.lang.management.RuntimeMXBean;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/**
 * 心跳调度器
 *
 * @author xiongbo
 * @since 2025/1/6 15:27
 */
@Component
public class HeartBeatScheduleTask {
    private static final String THREAD_NAME_PREFIX = "xxx-heart-beat";
    private static final int THREAD_COUNT = 1;
    private static final long INITIAL_DELAY = 60 * 1000L;

    /**
     * 线程调度执行器
     */
    private ScheduledThreadPoolExecutor threadPoolExecutor;

    /**
     * 间隔时间
     */
    private Long intervalSeconds;

    /**
     * 心跳服务
     */
    private ISysHeartBeatService heartBeatService;

    public HeartBeatScheduleTask(@Value("${heart-beat.interval-seconds:60}") Long intervalSeconds, ISysHeartBeatService heartBeatService) {
        this.intervalSeconds = intervalSeconds;
        this.heartBeatService = heartBeatService;
        // 使用守护线程去处理
        this.threadPoolExecutor = new ScheduledThreadPoolExecutor(THREAD_COUNT, r -> {
            Thread t = new Thread(r, THREAD_NAME_PREFIX);
            if (!t.isDaemon()) {
                t.setDaemon(true);
            }
            return t;
        });
        // 开始心跳
        this.beginHeartBeat();
    }

    /**
     * 开启心跳
     */
    private void beginHeartBeat() {
        HeartBeatRunnable heartBeatRunnable = new HeartBeatRunnable(heartBeatService);
        threadPoolExecutor.scheduleWithFixedDelay(heartBeatRunnable, INITIAL_DELAY, intervalSeconds * 1000L, TimeUnit.MILLISECONDS);
    }

    public static class HeartBeatRunnable implements Runnable {
        /**
         * 项目路径
         */
        private String projectPath;

        /**
         * 服务器ip（多网卡）
         */
        private List<String> serverIps;

        /**
         * 进程号
         */
        private String processNo;

        /**
         * 进程开始时间
         */
        private Date processStartTime;

        private ISysHeartBeatService heartBeatService;

        public HeartBeatRunnable(ISysHeartBeatService heartBeatService) {
            this.heartBeatService = heartBeatService;
            this.initServerInfo();
        }

        /**
         * 初始化心跳相关信息
         */
        private void initServerInfo() {
            RuntimeMXBean runtimeMXBean = ManagementFactory.getRuntimeMXBean();
            this.projectPath = System.getProperty("user.dir");
            this.serverIps = new ArrayList<>(NetUtil.localIpv4s());
            this.processNo = runtimeMXBean.getName().split("@")[0];
            this.processStartTime = Date.from(Instant.ofEpochMilli(runtimeMXBean.getStartTime()));
        }

        @Override
        public void run() {
            SysHeartBeat heartBeat = new SysHeartBeat();
            heartBeat.setProjectPath(this.projectPath);
            heartBeat.setServerIp(StringUtils.join(this.serverIps, ";"));
            heartBeat.setProcessNo(this.processNo);
            heartBeat.setProcessStartTime(this.processStartTime);
            heartBeat.setHeartBeatTime(new Date());
            heartBeatService.record(heartBeat);
        }
    }
}
