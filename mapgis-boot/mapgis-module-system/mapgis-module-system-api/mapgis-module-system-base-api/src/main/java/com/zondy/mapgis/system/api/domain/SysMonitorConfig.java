package com.zondy.mapgis.system.api.domain;

import lombok.Data;
import org.springframework.boot.convert.DurationUnit;

import java.time.Duration;
import java.time.temporal.ChronoUnit;

/**
 * 监控配置
 *
 * @author xiongbo
 * @since 2025/1/4 14:29
 */
@Data
public class SysMonitorConfig {
    /**
     * 日志通知级别off
     */
    public static final String LOG_LEVEL_OFF = "off";

    /**
     * 日志通知级别warn
     */
    public static final String LOG_LEVEL_WARN = "warn";

    /**
     * 日志通知级别error
     */
    public static final String LOG_LEVEL_ERROR = "error";

    /**
     * SMTP 服务器配置
     */
    private LogEmailNotification logEmailNotification;

    public SysMonitorConfig() {
        logEmailNotification = new LogEmailNotification();
    }

    @Data
    public static class LogEmailNotification {
        /**
         * 日志级别：off、warn、error
         */
        private String level;

        /**
         * 通知级别：PT0S、PT1H、PT2H、PT3H、PT6H、PT12H、PT24H
         */
        @DurationUnit(ChronoUnit.SECONDS)
        private Duration frequency;

        /**
         * 通知邮箱，支持多个邮箱地址，逗号分割
         */
        private String emails;

        /**
         * 邮件标题
         */
        private String subject;

        public LogEmailNotification() {
            level = LOG_LEVEL_OFF;
            frequency = Duration.ofHours(1);
            emails = "";
            subject = "";
        }
    }
}
