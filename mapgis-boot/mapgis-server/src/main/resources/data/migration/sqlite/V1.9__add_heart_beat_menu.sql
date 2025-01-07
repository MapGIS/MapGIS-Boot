-- ----------------------------
-- Table structure for sys_heart_beat
-- ----------------------------
DROP TABLE IF EXISTS "sys_heart_beat";
CREATE TABLE "sys_heart_beat"
(
    "heart_beat_id"      integer   NOT NULL PRIMARY KEY AUTOINCREMENT,
    "project_path"       text(255) NOT NULL,
    "server_ip"          text(255) NOT NULL,
    "process_no"         text(32)  NOT NULL,
    "process_start_time" text      NOT NULL,
    "heart_beat_time"    text      NOT NULL
);

-- ----------------------------
-- Add heart beat menu
-- ----------------------------
INSERT INTO "sys_menu"
VALUES (130, '心跳监控', 1, 4, 'heartBeat', 'monitor/heartBeat/index', '', 1, 0, 'C', '0', '0', 'monitor:heartBeat:list', 'heart', 'admin',
        '2022-03-23 22:12:32', '', NULL, '系统心跳菜单', 0);