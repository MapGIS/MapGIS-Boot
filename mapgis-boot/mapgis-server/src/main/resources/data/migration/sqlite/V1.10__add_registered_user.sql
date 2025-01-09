-- ----------------------------
-- Table structure for sys_registered_user
-- ----------------------------
DROP TABLE IF EXISTS "sys_registered_user";
CREATE TABLE "sys_registered_user"
(
    "registered_user_id"   integer     NOT NULL PRIMARY KEY AUTOINCREMENT,
    "registered_user_name" text(30)    NOT NULL,
    "registered_nick_name" text(30)    NOT NULL,
    "dept_id"              integer(20),
    "registered_info"      text,
    "check_status"         integer(6)           DEFAULT 0,
    "check_user"           text(64),
    "check_info"           text,
    "create_by"            text(64)             DEFAULT '',
    "create_time"          text                 DEFAULT NULL,
    "update_by"            text(64)             DEFAULT '',
    "update_time"          text                 DEFAULT NULL,
    "tenant_id"            integer(20) NOT NULL DEFAULT 0
);