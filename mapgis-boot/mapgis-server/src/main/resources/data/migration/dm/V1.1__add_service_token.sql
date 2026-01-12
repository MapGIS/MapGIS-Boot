-- ----------------------------
-- Table structure for sys_service_token
-- ----------------------------
DROP TABLE IF EXISTS sys_service_token;
CREATE TABLE sys_service_token
(
    service_token_id BIGINT IDENTITY(1, 1) NOT NULL,
    token            VARCHAR(255)          NOT NULL,
    user_id          BIGINT,
    expire_time      TIMESTAMP(6),
    limit_type       SMALLINT    DEFAULT 0 NOT NULL,
    limit_info       VARCHAR(500),
    duration         VARCHAR(64),
    disabled         SMALLINT    DEFAULT 0,
    total_count      INT         DEFAULT 0 NOT NULL,
    visit_count      INT         DEFAULT 0 NOT NULL,
    create_by        VARCHAR(64) DEFAULT '',
    create_time      TIMESTAMP(6),
    update_by        VARCHAR(64) DEFAULT '',
    update_time      TIMESTAMP(6),
    tenant_id        BIGINT      DEFAULT 0 NOT NULL
)
;
COMMENT ON COLUMN sys_service_token.service_token_id IS '服务令牌D';
COMMENT ON COLUMN sys_service_token.token IS '令牌值';
COMMENT ON COLUMN sys_service_token.user_id IS '用户ID';
COMMENT ON COLUMN sys_service_token.expire_time IS '过期日期';
COMMENT ON COLUMN sys_service_token.limit_type IS '限制类型';
COMMENT ON COLUMN sys_service_token.limit_info IS '限制信息';
COMMENT ON COLUMN sys_service_token.duration IS '持续时间';
COMMENT ON COLUMN sys_service_token.disabled IS '是否禁用';
COMMENT ON COLUMN sys_service_token.total_count IS '总访问次数';
COMMENT ON COLUMN sys_service_token.visit_count IS '已访问次数';
COMMENT ON COLUMN sys_service_token.create_by IS '创建者';
COMMENT ON COLUMN sys_service_token.create_time IS '创建时间';
COMMENT ON COLUMN sys_service_token.update_by IS '更新者';
COMMENT ON COLUMN sys_service_token.update_time IS '更新时间';
COMMENT ON COLUMN sys_service_token.tenant_id IS '租户编号';
COMMENT ON TABLE sys_service_token IS '服务令牌表';

-- ----------------------------
-- Records of sys_menu
-- ----------------------------
SET IDENTITY_INSERT sys_menu ON;
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (131, '访问控制', 3, 11, 'accessControl', 'security/accessControl/index', '', 1, 0, 'C', '0', '0', 'system:serviceToken:list',
        'lock', 'admin', TO_TIMESTAMP('2024-11-24 14:12:14', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '服务令牌菜单', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1096, '服务令牌查询', 131, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:serviceToken:query', '#', 'admin',
        TO_TIMESTAMP('2024-11-24 14:12:14', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1097, '服务令牌新增', 131, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:serviceToken:add', '#', 'admin',
        TO_TIMESTAMP('2024-11-24 14:12:14', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1098, '服务令牌修改', 131, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:serviceToken:edit', '#', 'admin',
        TO_TIMESTAMP('2024-11-24 14:12:14', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1099, '服务令牌删除', 131, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:serviceToken:remove', '#', 'admin',
        TO_TIMESTAMP('2024-11-24 14:12:14', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1100, '服务令牌导出', 131, 5, '', '', '', 1, 0, 'F', '0', '0', 'system:token:export', '#', 'admin',
        TO_TIMESTAMP('2024-11-24 14:12:14', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
SET IDENTITY_INSERT sys_menu OFF;
