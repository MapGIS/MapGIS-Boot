-- ----------------------------
-- Table structure for sys_heart_beat
-- ----------------------------
DROP TABLE IF EXISTS `sys_heart_beat`;
CREATE TABLE `sys_heart_beat`
(
    `heart_beat_id`      bigint(20)                                                    NOT NULL AUTO_INCREMENT COMMENT '心跳id',
    `project_path`       varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '项目路径',
    `server_ip`          varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '服务器ip',
    `process_no`         varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL COMMENT '进程号',
    `process_start_time` datetime                                                      NOT NULL COMMENT '进程开始时间',
    `heart_beat_time`    datetime                                                      NOT NULL COMMENT '心跳时间',
    PRIMARY KEY (`heart_beat_id`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 1
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '系统心跳表'
  ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Add heart beat menu
-- ----------------------------
INSERT INTO `sys_menu`
VALUES (130, '心跳监控', 1, 4, 'heartBeat', 'monitor/heartBeat/index', '', 1, 0, 'C', '0', '0', 'monitor:heartBeat:list', 'heart', 'admin',
        '2022-03-23 22:12:32', '', NULL, '系统心跳菜单', 0);