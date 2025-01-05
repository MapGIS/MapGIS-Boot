package com.zondy.mapgis.system.schedule;

import ch.qos.logback.classic.Logger;
import ch.qos.logback.classic.LoggerContext;
import com.zondy.mapgis.common.core.constant.ConfigConstants;
import com.zondy.mapgis.common.core.utils.JsonUtils;
import com.zondy.mapgis.common.core.utils.spring.SpringUtils;
import com.zondy.mapgis.system.api.domain.SysMonitorConfig;
import com.zondy.mapgis.system.logback.LogEmailAlertingAppender;
import com.zondy.mapgis.system.service.ISysConfigService;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.concurrent.ThreadPoolTaskScheduler;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.Instant;
import java.util.concurrent.ScheduledFuture;

/**
 * @author xiongbo
 * @since 2025/1/3 18:21
 */
@Component
public class LogEmailAlertingScheduleTask implements DisposableBean, InitializingBean {
    private static final String ALERTING_LOG = "ALERTING_LOG";

    @Autowired
    private ThreadPoolTaskScheduler taskScheduler;

    private ScheduledFuture alertingFuture = null;

    @Override
    public void destroy() {
        try {
            if (alertingFuture != null) {
                alertingFuture.cancel(true);
            }
        } catch (Exception ignored) {
        }

        // 移除Appender
        LoggerContext lc = (LoggerContext) LoggerFactory.getILoggerFactory();
        Logger logger = lc.getLogger("ROOT");

        if (logger.iteratorForAppenders().hasNext()) {
            logger.detachAppender(ALERTING_LOG);
        }
    }

    /**
     * 配置修改后可重新开始
     */
    public void restart() {
        destroy();
        afterPropertiesSet();
    }

    @Override
    public void afterPropertiesSet() {
        addAlertingAppender();

        String strConfig = SpringUtils.getBean(ISysConfigService.class).selectConfigValueByKey(ConfigConstants.CONFIG_KEY_MONITOR);
        SysMonitorConfig sysMonitorConfig = JsonUtils.parseObject(strConfig, SysMonitorConfig.class);
        SysMonitorConfig.LogEmailNotification logEmailNotification = sysMonitorConfig.getLogEmailNotification();

        // 只要不是立即通知，就周期性的通知
        if (!logEmailNotification.getFrequency().isZero()) {
            alertingFuture = taskScheduler.scheduleWithFixedDelay(
                    LogEmailAlertingAppender::emailAlerting,
                    Instant.now().plusSeconds(300),
                    Duration.ofSeconds(logEmailNotification.getFrequency().getSeconds()));
        }
    }

    public static void addAlertingAppender() {
        LoggerContext lc = (LoggerContext) LoggerFactory.getILoggerFactory();
        Logger logger = lc.getLogger("ROOT");
        LogEmailAlertingAppender appender = new LogEmailAlertingAppender();
        appender.setName(ALERTING_LOG);
        appender.setContext(lc);
        appender.start();
        logger.addAppender(appender);
        logger.setAdditive(false);
    }
}
