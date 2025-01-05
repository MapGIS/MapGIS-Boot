-- ----------------------------
-- Add monitor config
-- ----------------------------
INSERT INTO "public"."sys_configdef"
VALUES (11, '监控配置', 'monitor', '{"logEmailNotification":{"level":"off","frequency":"PT1H","emails":"","subject":""}}', 'Y', 'admin',
        '2022-03-23 22:12:32', '', NULL, '监控配置');

-- ----------------------------
-- Add monitor config menu
-- ----------------------------
INSERT INTO "public"."sys_menu"
VALUES (129, '监控配置', 1, 4, 'monitorConfig', 'monitor/config/index', '', 1, 0, 'C', '0', '0', 'system:config:query', 'robot', 'admin',
        '2022-10-14 17:51:53', '', NULL, '监控配置菜单', 0);
INSERT INTO "public"."sys_menu"
VALUES (1095, '配置修改', 129, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:config.edit', '#', 'admin', '2022-11-30 15:10:47', '', NULL, '',
        0);