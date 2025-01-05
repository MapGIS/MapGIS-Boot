package com.zondy.mapgis.system.logback;

import ch.qos.logback.classic.Level;
import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.AppenderBase;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.text.UnicodeUtil;
import cn.hutool.extra.spring.SpringUtil;
import com.zondy.mapgis.common.core.constant.ConfigConstants;
import com.zondy.mapgis.common.core.exception.ServiceException;
import com.zondy.mapgis.common.core.utils.JsonUtils;
import com.zondy.mapgis.common.core.utils.MailUtils;
import com.zondy.mapgis.common.core.utils.spring.SpringUtils;
import com.zondy.mapgis.system.api.domain.SysEmailConfig;
import com.zondy.mapgis.system.api.domain.SysMonitorConfig;
import com.zondy.mapgis.system.service.ISysConfigService;
import freemarker.template.Template;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.servlet.view.freemarker.FreeMarkerConfigurer;

import java.io.StringWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * @author xiongbo
 * @since 2025/1/3 18:20
 */
@Slf4j
public class LogEmailAlertingAppender extends AppenderBase<ILoggingEvent> {
    private static final List<ExceptionLog> EXCEPTION_LOG_LIST = new CopyOnWriteArrayList<>();

    /**
     * 异常日志
     */
    @Data
    public static class ExceptionLog {
        /**
         * 记录时间
         */
        private String time;
        /**
         * 日志级别
         */
        private String level;
        /**
         * 日志类
         */
        private String className;
        /**
         * 日志内容
         */
        private String content;
    }

    @Override
    protected void append(ILoggingEvent iLoggingEvent) {
        SysMonitorConfig.LogEmailNotification logEmailNotification = getLogEmailNotificationConfig();

        // 日志通知级别
        String level = logEmailNotification.getLevel();

        if (!SysMonitorConfig.LOG_LEVEL_OFF.equalsIgnoreCase(level)) {
            Level logLevel = iLoggingEvent.getLevel();
            // 日志通知有两种级别，warn与error，其中error级别的日志一定会告警，warn级别的日志只有配置项中的level是warn才会告警
            if (level.equalsIgnoreCase(logLevel.toString()) || SysMonitorConfig.LOG_LEVEL_ERROR.equalsIgnoreCase(logLevel.toString())) {
                ExceptionLog exceptionLog = new ExceptionLog();

                exceptionLog.setTime(DateUtil.now());
                exceptionLog.setLevel(logLevel.toString());
                exceptionLog.setClassName(iLoggingEvent.getLoggerName());
                exceptionLog.setContent(iLoggingEvent.getFormattedMessage());
                EXCEPTION_LOG_LIST.add(exceptionLog);

                // 如果是立即通知，则直接发邮件
                if (logEmailNotification.getFrequency().isZero()) {
                    emailAlerting();
                }
            }
        }
    }

    /**
     * 将记录的日志信息通过邮件发送，发送邮件后需清空日志信息
     */
    public static synchronized void emailAlerting() {
        SysMonitorConfig.LogEmailNotification logEmailNotification = getLogEmailNotificationConfig();

        // 日志通知级别
        String level = logEmailNotification.getLevel();

        if (!SysMonitorConfig.LOG_LEVEL_OFF.equalsIgnoreCase(level) && !EXCEPTION_LOG_LIST.isEmpty()) {
            List<ExceptionLog> tempLogList = new ArrayList<>(EXCEPTION_LOG_LIST);
            EXCEPTION_LOG_LIST.clear();

            SysEmailConfig.SmtpServer smtpServer = getSmtpServerConfig();
            Map<String, Object> logTable = new HashMap<>();
            logTable.put("logEntries", tempLogList);

            try {
                MailUtils.send(MailUtils.buildMailAccount(smtpServer.getHost(),
                                smtpServer.getPort(), smtpServer.getSecureConnection(), smtpServer.getSenderEmail(),
                                smtpServer.getSenderName(), smtpServer.getUsername(), smtpServer.getPassword()),
                        logEmailNotification.getEmails(),
                        UnicodeUtil.toString(logEmailNotification.getSubject()),
                        generateLogTable("emailAlerting.ftl", logTable),
                        true);
            } catch (ServiceException e) {
                log.error("邮件发送失败", e);
            }
        }
    }

    public static String generateLogTable(String templateName, Map<String, Object> logTable) {
        try {
            FreeMarkerConfigurer freeMarkerConfigurer = SpringUtil.getBean(FreeMarkerConfigurer.class);
            Template template = freeMarkerConfigurer.getConfiguration().getTemplate(templateName, "utf-8");
            StringWriter stringWriter = new StringWriter();
            template.process(logTable, stringWriter);
            stringWriter.flush();
            String s = stringWriter.toString();
            stringWriter.close();
            return s;
        } catch (Exception e) {
            log.error("邮件内容生成失败", e);
        }
        return "";
    }

    /**
     * 获取监控配置中的异常日志邮件通知配置
     *
     * @return 异常日志邮件通知配置
     */
    private static SysMonitorConfig.LogEmailNotification getLogEmailNotificationConfig() {
        String strConfig = SpringUtils.getBean(ISysConfigService.class).selectConfigValueByKey(ConfigConstants.CONFIG_KEY_MONITOR);
        SysMonitorConfig sysMonitorConfig = JsonUtils.parseObject(strConfig, SysMonitorConfig.class);
        SysMonitorConfig.LogEmailNotification logEmailNotification = sysMonitorConfig.getLogEmailNotification();

        return logEmailNotification;
    }

    /**
     * 获取邮件配置中的SMTP服务器配置
     *
     * @return SMTP服务器配置
     */
    private static SysEmailConfig.SmtpServer getSmtpServerConfig() {
        String strConfig = SpringUtils.getBean(ISysConfigService.class).selectConfigValueByKey(ConfigConstants.CONFIG_KEY_SECURITY_EMAIL);
        SysEmailConfig sysEmailConfig = JsonUtils.parseObject(strConfig, SysEmailConfig.class);
        SysEmailConfig.SmtpServer smtpServer = sysEmailConfig.getSmtpServer();

        return smtpServer;
    }
}
