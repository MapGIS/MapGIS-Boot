-- ----------------------------
-- Table structure for sys_service_token
-- ----------------------------
DROP TABLE IF EXISTS "sys_service_token";
CREATE TABLE "sys_service_token"
(
    "service_token_id" integer     NOT NULL PRIMARY KEY AUTOINCREMENT,
    "token"            text(255)   NOT NULL,
    "user_id"          integer(20),
    "expire_time"      text,
    "limit_type"       integer(1)  NOT NULL DEFAULT 0,
    "limit_info"       text(500),
    "duration"         text(64),
    "disabled"         integer(1)           DEFAULT 0,
    "total_count"      integer(11) NOT NULL DEFAULT 0,
    "visit_count"      integer(11) NOT NULL DEFAULT 0,
    "create_by"        text(64)             DEFAULT '',
    "create_time"      text,
    "update_by"        text(64)             DEFAULT '',
    "update_time"      text,
    "tenant_id"        integer(20) NOT NULL DEFAULT 0
);

-- ----------------------------
-- Records of sys_menu
-- ----------------------------
INSERT INTO "sys_menu"
VALUES (131, '访问控制', 3, 11, 'accessControl', 'security/accessControl/index', '', 1, 0, 'C', '0', '0', 'system:serviceToken:list',
        'lock', 'admin', '2024-11-24 14:12:14.040557', '', NULL, '服务令牌菜单', 0);
INSERT INTO "sys_menu"
VALUES (1096, '服务令牌查询', 131, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:serviceToken:query', '#', 'admin',
        '2024-11-24 14:12:14.040557', '', NULL, '', 0);
INSERT INTO "sys_menu"
VALUES (1097, '服务令牌新增', 131, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:serviceToken:add', '#', 'admin',
        '2024-11-24 14:12:14.040557', '', NULL, '', 0);
INSERT INTO "sys_menu"
VALUES (1098, '服务令牌修改', 131, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:serviceToken:edit', '#', 'admin',
        '2024-11-24 14:12:14.040557', '', NULL, '', 0);
INSERT INTO "sys_menu"
VALUES (1099, '服务令牌删除', 131, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:serviceToken:remove', '#', 'admin',
        '2024-11-24 14:12:14.040557', '', NULL, '', 0);
INSERT INTO "sys_menu"
VALUES (1100, '服务令牌导出', 131, 5, '', '', '', 1, 0, 'F', '0', '0', 'system:token:export', '#', 'admin', '2024-11-24 14:12:14.040557',
        '', NULL, '', 0);