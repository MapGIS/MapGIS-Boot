-- ----------------------------
-- Add email config
-- ----------------------------
INSERT INTO `sys_configdef`
VALUES (10, '安全配置-邮件配置', 'security.email',
        '{\"smtpServer\":{\"host\":\"\",\"port\":\"\",\"secureConnection\":\"NONE\",\"senderEmail\":\"\",\"senderName\":\"\",\"username\":\"\",\"password\":\"\"}}',
        'Y', 'admin', '2022-03-23 22:12:32', '', NULL, '邮件配置');