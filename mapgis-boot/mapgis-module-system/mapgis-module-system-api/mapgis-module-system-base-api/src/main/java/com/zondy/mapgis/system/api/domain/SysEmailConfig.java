package com.zondy.mapgis.system.api.domain;

import lombok.Data;

/**
 * 邮件配置
 *
 * @author xiongbo
 * @since 2025/1/2 17:41
 */
@Data
public class SysEmailConfig {
    /**
     * SMTP 服务器配置
     */
    private SmtpServer smtpServer;

    public SysEmailConfig() {
        smtpServer = new SmtpServer();
    }

    @Data
    public static class SmtpServer {
        /**
         * SMTP 地址
         */
        private String host;

        /**
         * SMTP 端口
         */
        private String port;

        /**
         * 安全协议：NONE/SSL/STARTTLS
         */
        private String secureConnection = "None";

        /**
         * 发件人邮箱地址
         */
        private String senderEmail;

        /**
         * 发件人显示名称
         */
        private String senderName;

        /**
         * 用户账号
         */
        private String username;

        /**
         * 用户密码
         */
        private String password;
    }
}
