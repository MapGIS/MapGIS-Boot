-- ----------------------------
-- Table structure for sys_service_token
-- ----------------------------
DROP TABLE IF EXISTS `sys_service_token`;
CREATE TABLE `sys_service_token`
(
    `service_token_id` bigint(20)                                                    NOT NULL AUTO_INCREMENT COMMENT '服务令牌D',
    `token`            varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '令牌值',
    `user_id`          bigint(20)                                                    NULL     DEFAULT NULL COMMENT '用户ID',
    `expire_time`      datetime                                                      NULL     DEFAULT NULL COMMENT '过期日期',
    `limit_type`       smallint(6)                                                   NOT NULL DEFAULT 0 COMMENT '限制类型',
    `limit_info`       varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT NULL COMMENT '限制信息',
    `duration`         varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT NULL COMMENT '持续时间',
    `disabled`         smallint(6)                                                   NULL     DEFAULT 0 COMMENT '是否禁用',
    `total_count`      int(11)                                                       NOT NULL DEFAULT 0 COMMENT '总访问次数',
    `visit_count`      int(11)                                                       NOT NULL DEFAULT 0 COMMENT '已访问次数',
    `create_by`        varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '创建者',
    `create_time`      datetime                                                      NULL     DEFAULT NULL COMMENT '创建时间',
    `update_by`        varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '更新者',
    `update_time`      datetime                                                      NULL     DEFAULT NULL COMMENT '更新时间',
    `tenant_id`        bigint(20)                                                    NOT NULL DEFAULT 0 COMMENT '租户编号',
    PRIMARY KEY (`service_token_id`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 1
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '服务令牌表'
  ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Add service token menu
-- ----------------------------
INSERT INTO `sys_menu`
VALUES (131, '访问控制', 3, 11, 'accessControl', 'security/accessControl/index', '', 1, 0, 'C', '0', '0', 'system:serviceToken:list',
        'lock', 0, 'admin', '2024-11-24 14:12:14', '', NULL, '服务令牌菜单');
INSERT INTO `sys_menu`
VALUES (1096, '服务令牌查询', 131, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:serviceToken:query', '#', 0, 'admin', '2024-11-24 14:12:14',
        '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1097, '服务令牌新增', 131, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:serviceToken:add', '#', 0, 'admin', '2024-11-24 14:12:14',
        '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1098, '服务令牌修改', 131, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:serviceToken:edit', '#', 0, 'admin', '2024-11-24 14:12:14',
        '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1099, '服务令牌删除', 131, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:serviceToken:remove', '#', 0, 'admin', '2024-11-24 14:12:14',
        '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1100, '服务令牌导出', 131, 5, '', '', '', 1, 0, 'F', '0', '0', 'system:token:export', '#', 0, 'admin', '2024-11-24 14:12:14', '',
        NULL, '');