-- ----------------------------
-- Sequence structure for sys_service_token_service_token_id_seq
-- ----------------------------
DROP SEQUENCE IF EXISTS "public"."sys_service_token_service_token_id_seq";
CREATE SEQUENCE "public"."sys_service_token_service_token_id_seq"
    INCREMENT 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    START 1
    CACHE 1;

-- ----------------------------
-- Table structure for sys_service_token
-- ----------------------------
DROP TABLE IF EXISTS "public"."sys_service_token";
CREATE TABLE "public"."sys_service_token"
(
    "service_token_id" int8                                        NOT NULL DEFAULT nextval('sys_service_token_service_token_id_seq'::regclass),
    "token"            varchar(255) COLLATE "pg_catalog"."default" NOT NULL,
    "user_id"          int8,
    "expire_time"      timestamp(6),
    "limit_type"       int2                                        NOT NULL DEFAULT 0,
    "limit_info"       varchar(500) COLLATE "pg_catalog"."default",
    "duration"         varchar(64) COLLATE "pg_catalog"."default",
    "disabled"         int2                                                 DEFAULT 0,
    "total_count"      int4                                        NOT NULL DEFAULT 0,
    "visit_count"      int4                                        NOT NULL DEFAULT 0,
    "create_by"        varchar(64) COLLATE "pg_catalog"."default"           DEFAULT ''::character varying,
    "create_time"      timestamp(6),
    "update_by"        varchar(64) COLLATE "pg_catalog"."default"           DEFAULT ''::character varying,
    "update_time"      timestamp(6),
    "tenant_id"        int8                                        NOT NULL DEFAULT 0
)
;
COMMENT ON COLUMN "public"."sys_service_token"."service_token_id" IS '服务令牌ID';
COMMENT ON COLUMN "public"."sys_service_token"."token" IS '令牌值';
COMMENT ON COLUMN "public"."sys_service_token"."user_id" IS '用户ID';
COMMENT ON COLUMN "public"."sys_service_token"."expire_time" IS '过期时间';
COMMENT ON COLUMN "public"."sys_service_token"."limit_type" IS '访问策略';
COMMENT ON COLUMN "public"."sys_service_token"."limit_info" IS '限制信息';
COMMENT ON COLUMN "public"."sys_service_token"."duration" IS '有效期限';
COMMENT ON COLUMN "public"."sys_service_token"."disabled" IS '是否禁用';
COMMENT ON COLUMN "public"."sys_service_token"."total_count" IS '总访问次数';
COMMENT ON COLUMN "public"."sys_service_token"."visit_count" IS '已访问次数';
COMMENT ON COLUMN "public"."sys_service_token"."create_by" IS '创建者';
COMMENT ON COLUMN "public"."sys_service_token"."create_time" IS '创建时间';
COMMENT ON COLUMN "public"."sys_service_token"."update_by" IS '更新者';
COMMENT ON COLUMN "public"."sys_service_token"."update_time" IS '更新时间';
COMMENT ON COLUMN "public"."sys_service_token"."tenant_id" IS '租户编号';
COMMENT ON TABLE "public"."sys_service_token" IS '服务令牌表';

-- ----------------------------
-- Records of sys_service_token
-- ----------------------------

-- ----------------------------
-- Primary Key structure for table sys_service_token
-- ----------------------------
ALTER TABLE "public"."sys_service_token"
    ADD CONSTRAINT "sys_service_token_pkey" PRIMARY KEY ("service_token_id");

-- ----------------------------
-- Insert Records of sys_menu
-- ----------------------------
INSERT INTO "public"."sys_menu"
VALUES (131, '访问控制', 3, 11, 'accessControl', 'security/accessControl/index', '', 1, 0, 'C', '0', '0', 'system:serviceToken:list',
        'lock', 'admin', '2024-11-24 14:12:14.040557', '', NULL, '服务令牌菜单', 0);
INSERT INTO "public"."sys_menu"
VALUES (1096, '服务令牌查询', 131, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:serviceToken:query', '#', 'admin',
        '2024-11-24 14:12:14.040557', '', NULL, '', 0);
INSERT INTO "public"."sys_menu"
VALUES (1097, '服务令牌新增', 131, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:serviceToken:add', '#', 'admin',
        '2024-11-24 14:12:14.040557', '', NULL, '', 0);
INSERT INTO "public"."sys_menu"
VALUES (1098, '服务令牌修改', 131, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:serviceToken:edit', '#', 'admin',
        '2024-11-24 14:12:14.040557', '', NULL, '', 0);
INSERT INTO "public"."sys_menu"
VALUES (1099, '服务令牌删除', 131, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:serviceToken:remove', '#', 'admin',
        '2024-11-24 14:12:14.040557', '', NULL, '', 0);
INSERT INTO "public"."sys_menu"
VALUES (1100, '服务令牌导出', 131, 5, '', '', '', 1, 0, 'F', '0', '0', 'system:serviceToken:export', '#', 'admin',
        '2024-11-24 14:12:14.040557', '', NULL, '', 0);
