-- ----------------------------
-- Table structure for sys_registered_user
-- ----------------------------
DROP TABLE IF EXISTS `sys_registered_user`;
CREATE TABLE `sys_registered_user`
(
    `registered_user_id`   bigint(20)                                                   NOT NULL AUTO_INCREMENT COMMENT '注册用户ID',
    `registered_user_name` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '用户账号',
    `registered_nick_name` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '用户昵称',
    `dept_id`              bigint(20)                                                   NULL     DEFAULT NULL COMMENT '预加入部门ID',
    `registered_info`      longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci    NULL COMMENT '注册信息',
    `check_status`         smallint(6)                                                  NULL     DEFAULT 0 COMMENT '审核状态【0 审核中、1 审核通过、2 审核不通过】',
    `check_user`           varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT NULL COMMENT '审核人',
    `check_info`           longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci    NULL COMMENT '审核信息',
    `create_by`            varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT '' COMMENT '创建者',
    `create_time`          datetime                                                     NULL     DEFAULT NULL COMMENT '创建时间',
    `update_by`            varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT '' COMMENT '更新者',
    `update_time`          datetime                                                     NULL     DEFAULT NULL COMMENT '更新时间',
    `tenant_id`            bigint(20)                                                   NOT NULL DEFAULT 0 COMMENT '租户编号',
    PRIMARY KEY (`registered_user_id`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 1
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '用户注册表'
  ROW_FORMAT = DYNAMIC;
