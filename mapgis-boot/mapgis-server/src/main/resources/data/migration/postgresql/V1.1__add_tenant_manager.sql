-- ----------------------------
-- Sequence structure for sys_tenant_package_tenant_package_id_seq
-- ----------------------------
DROP SEQUENCE IF EXISTS "public"."sys_tenant_package_tenant_package_id_seq";
CREATE SEQUENCE "public"."sys_tenant_package_tenant_package_id_seq"
    INCREMENT 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    START 1
    CACHE 1;

-- ----------------------------
-- Sequence structure for sys_tenant_tenant_id_seq
-- ----------------------------
DROP SEQUENCE IF EXISTS "public"."sys_tenant_tenant_id_seq";
CREATE SEQUENCE "public"."sys_tenant_tenant_id_seq"
    INCREMENT 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    START 1
    CACHE 1;

-- ----------------------------
-- Table structure for sys_tenant
-- ----------------------------
DROP TABLE IF EXISTS "public"."sys_tenant";
CREATE TABLE "public"."sys_tenant"
(
    "tenant_id"         int8                                       NOT NULL DEFAULT nextval('sys_tenant_tenant_id_seq'::regclass),
    "tenant_name"       varchar(50) COLLATE "pg_catalog"."default" NOT NULL,
    "user_name"         varchar(30) COLLATE "pg_catalog"."default" NOT NULL,
    "tenant_package_id" int8                                       NOT NULL,
    "tenant_time"       timestamp(6)                               NOT NULL,
    "status"            char(1) COLLATE "pg_catalog"."default"     NOT NULL DEFAULT '0'::bpchar,
    "del_flag"          char(1) COLLATE "pg_catalog"."default"              DEFAULT '0'::bpchar,
    "create_by"         varchar(64) COLLATE "pg_catalog"."default"          DEFAULT ''::character varying,
    "create_time"       timestamp(6),
    "update_by"         varchar(64) COLLATE "pg_catalog"."default"          DEFAULT ''::character varying,
    "update_time"       timestamp(6),
    "remark"            varchar(500) COLLATE "pg_catalog"."default"
)
;
COMMENT ON COLUMN "public"."sys_tenant"."tenant_id" IS '租户ID';
COMMENT ON COLUMN "public"."sys_tenant"."tenant_name" IS '租户名称';
COMMENT ON COLUMN "public"."sys_tenant"."user_name" IS '管理员账号';
COMMENT ON COLUMN "public"."sys_tenant"."tenant_package_id" IS '租户套餐ID';
COMMENT ON COLUMN "public"."sys_tenant"."tenant_time" IS '租赁结束时间';
COMMENT ON COLUMN "public"."sys_tenant"."status" IS '租户状态（0正常 1停用）';
COMMENT ON COLUMN "public"."sys_tenant"."del_flag" IS '删除标志（0代表存在 2代表删除）';
COMMENT ON COLUMN "public"."sys_tenant"."create_by" IS '创建者';
COMMENT ON COLUMN "public"."sys_tenant"."create_time" IS '创建时间';
COMMENT ON COLUMN "public"."sys_tenant"."update_by" IS '更新者';
COMMENT ON COLUMN "public"."sys_tenant"."update_time" IS '更新时间';
COMMENT ON COLUMN "public"."sys_tenant"."remark" IS '备注';
COMMENT ON TABLE "public"."sys_tenant" IS '租户表';

-- ----------------------------
-- Records of sys_tenant
-- ----------------------------
INSERT INTO "public"."sys_tenant"
VALUES (1, '系统租户', 'admin', 0, '2099-12-31 00:00:00', '0', '0', 'admin', '2023-10-25 14:03:08', '', NULL, NULL);

-- ----------------------------
-- Table structure for sys_tenant_package
-- ----------------------------
DROP TABLE IF EXISTS "public"."sys_tenant_package";
CREATE TABLE "public"."sys_tenant_package"
(
    "tenant_package_id"   int8                                       NOT NULL DEFAULT nextval('sys_tenant_package_tenant_package_id_seq'::regclass),
    "tenant_package_name" varchar(30) COLLATE "pg_catalog"."default" NOT NULL,
    "menu_ids"            text COLLATE "pg_catalog"."default",
    "status"              char(1) COLLATE "pg_catalog"."default"     NOT NULL DEFAULT '0'::bpchar,
    "del_flag"            char(1) COLLATE "pg_catalog"."default"              DEFAULT '0'::bpchar,
    "create_by"           varchar(64) COLLATE "pg_catalog"."default"          DEFAULT ''::character varying,
    "create_time"         timestamp(6),
    "update_by"           varchar(64) COLLATE "pg_catalog"."default"          DEFAULT ''::character varying,
    "update_time"         timestamp(6),
    "remark"              varchar(500) COLLATE "pg_catalog"."default"
)
;
COMMENT ON COLUMN "public"."sys_tenant_package"."tenant_package_id" IS '租户套餐编号';
COMMENT ON COLUMN "public"."sys_tenant_package"."tenant_package_name" IS '租户套餐名称';
COMMENT ON COLUMN "public"."sys_tenant_package"."menu_ids" IS '关联的菜单编号';
COMMENT ON COLUMN "public"."sys_tenant_package"."status" IS '租户套餐状态（0正常 1停用）';
COMMENT ON COLUMN "public"."sys_tenant_package"."del_flag" IS '删除标志（0代表存在 2代表删除）';
COMMENT ON COLUMN "public"."sys_tenant_package"."create_by" IS '创建者';
COMMENT ON COLUMN "public"."sys_tenant_package"."create_time" IS '创建时间';
COMMENT ON COLUMN "public"."sys_tenant_package"."update_by" IS '更新者';
COMMENT ON COLUMN "public"."sys_tenant_package"."update_time" IS '更新时间';
COMMENT ON COLUMN "public"."sys_tenant_package"."remark" IS '备注';
COMMENT ON TABLE "public"."sys_tenant_package" IS '租户套餐表';

-- ----------------------------
-- Records of sys_tenant_package
-- ----------------------------

-- ----------------------------
-- Alter sequences owned by
-- ----------------------------
ALTER SEQUENCE "public"."sys_tenant_package_tenant_package_id_seq"
    OWNED BY "public"."sys_tenant_package"."tenant_package_id";
SELECT setval('"public"."sys_tenant_package_tenant_package_id_seq"', 1, false);

-- ----------------------------
-- Alter sequences owned by
-- ----------------------------
ALTER SEQUENCE "public"."sys_tenant_tenant_id_seq"
    OWNED BY "public"."sys_tenant"."tenant_id";
SELECT setval('"public"."sys_tenant_tenant_id_seq"', 100, false);

-- ----------------------------
-- Primary Key structure for table sys_tenant
-- ----------------------------
ALTER TABLE "public"."sys_tenant"
    ADD CONSTRAINT "sys_tenant_pkey" PRIMARY KEY ("tenant_id");

-- ----------------------------
-- Primary Key structure for table sys_tenant_package
-- ----------------------------
ALTER TABLE "public"."sys_tenant_package"
    ADD CONSTRAINT "sys_tenant_package_pkey" PRIMARY KEY ("tenant_package_id");

-- ----------------------------
-- Records of sys_menu
-- ----------------------------
INSERT INTO "public"."sys_menu"
VALUES (127, '租户套餐', 3, 1, 'tenantPackage', 'system/tenantPackage/index', '', 1, 0, 'C', '0', '0', 'system:tenantPackage:list',
        'shopping-cart', 'admin', '2023-10-26 13:37:00', '', NULL, '租户套餐菜单');
INSERT INTO "public"."sys_menu"
VALUES (128, '租户管理', 3, 1, 'tenant', 'system/tenant/index', '', 1, 0, 'C', '0', '0', 'system:tenant:list', 'cluster', 'admin',
        '2023-10-26 13:37:18', '', NULL, '租户管理菜单');
INSERT INTO "public"."sys_menu"
VALUES (1085, '租户套餐查询', 127, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:tenantPackage:query', '#', 'admin', '2023-10-26 13:37:00',
        '', NULL, '');
INSERT INTO "public"."sys_menu"
VALUES (1086, '租户套餐新增', 127, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:tenantPackage:add', '#', 'admin', '2023-10-26 13:37:00', '',
        NULL, '');
INSERT INTO "public"."sys_menu"
VALUES (1087, '租户套餐修改', 127, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:tenantPackage:edit', '#', 'admin', '2023-10-26 13:37:00', '',
        NULL, '');
INSERT INTO "public"."sys_menu"
VALUES (1088, '租户套餐删除', 127, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:tenantPackage:remove', '#', 'admin', '2023-10-26 13:37:00',
        '', NULL, '');
INSERT INTO "public"."sys_menu"
VALUES (1089, '租户套餐导出', 127, 5, '', '', '', 1, 0, 'F', '0', '0', 'system:tenantPackage:export', '#', 'admin', '2023-10-26 13:37:00',
        '', NULL, '');
INSERT INTO "public"."sys_menu"
VALUES (1090, '租户查询', 128, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:tenant:query', '#', 'admin', '2023-10-26 13:37:18', '', NULL,
        '');
INSERT INTO "public"."sys_menu"
VALUES (1091, '租户新增', 128, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:tenant:add', '#', 'admin', '2023-10-26 13:37:18', '', NULL, '');
INSERT INTO "public"."sys_menu"
VALUES (1092, '租户修改', 128, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:tenant:edit', '#', 'admin', '2023-10-26 13:37:18', '', NULL, '');
INSERT INTO "public"."sys_menu"
VALUES (1093, '租户删除', 128, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:tenant:remove', '#', 'admin', '2023-10-26 13:37:18', '', NULL,
        '');
INSERT INTO "public"."sys_menu"
VALUES (1094, '租户导出', 128, 5, '', '', '', 1, 0, 'F', '0', '0', 'system:tenant:export', '#', 'admin', '2023-10-26 13:37:18', '', NULL,
        '');

-- ----------------------------
-- add tenant_id
-- ----------------------------
ALTER TABLE "public"."sys_user"
    ADD "tenant_id" int8 NOT NULL DEFAULT 0;

COMMENT ON COLUMN "public"."sys_user"."tenant_id" IS '租户编号';

UPDATE "public"."sys_user"
SET tenant_id = 1;

ALTER TABLE "public"."sys_role"
    ADD "tenant_id" int8 NOT NULL DEFAULT 0;

COMMENT ON COLUMN "public"."sys_role"."tenant_id" IS '租户编号';

UPDATE "public"."sys_role"
SET tenant_id = 1;

ALTER TABLE "public"."sys_post"
    ADD "tenant_id" int8 NOT NULL DEFAULT 0;

COMMENT ON COLUMN "public"."sys_post"."tenant_id" IS '租户编号';

UPDATE "public"."sys_post"
SET tenant_id = 1;

ALTER TABLE "public"."sys_user_role"
    ADD "tenant_id" int8 NOT NULL DEFAULT 0;

COMMENT ON COLUMN "public"."sys_user_role"."tenant_id" IS '租户编号';

UPDATE "public"."sys_user_role"
SET tenant_id = 1;

ALTER TABLE "public"."sys_user_post"
    ADD "tenant_id" int8 NOT NULL DEFAULT 0;

COMMENT ON COLUMN "public"."sys_user_post"."tenant_id" IS '租户编号';

UPDATE "public"."sys_user_post"
SET tenant_id = 1;

ALTER TABLE "public"."sys_dept"
    ADD "tenant_id" int8 NOT NULL DEFAULT 0;

COMMENT ON COLUMN "public"."sys_dept"."tenant_id" IS '租户编号';

UPDATE "public"."sys_dept"
SET tenant_id = 1;

ALTER TABLE "public"."sys_role_dept"
    ADD "tenant_id" int8 NOT NULL DEFAULT 0;

COMMENT ON COLUMN "public"."sys_role_dept"."tenant_id" IS '租户编号';

UPDATE "public"."sys_role_dept"
SET tenant_id = 1;

ALTER TABLE "public"."sys_role_menu"
    ADD "tenant_id" int8 NOT NULL DEFAULT 0;

COMMENT ON COLUMN "public"."sys_role_menu"."tenant_id" IS '租户编号';

UPDATE "public"."sys_role_menu"
SET tenant_id = 1;

ALTER TABLE "public"."sys_user_group"
    ADD "tenant_id" int8 NOT NULL DEFAULT 0;

COMMENT ON COLUMN "public"."sys_user_group"."tenant_id" IS '租户编号';

UPDATE "public"."sys_user_group"
SET tenant_id = 1;

ALTER TABLE "public"."sys_user_group_role"
    ADD "tenant_id" int8 NOT NULL DEFAULT 0;

COMMENT ON COLUMN "public"."sys_user_group_role"."tenant_id" IS '租户编号';

UPDATE "public"."sys_user_group_role"
SET tenant_id = 1;

ALTER TABLE "public"."sys_user_group_user"
    ADD "tenant_id" int8 NOT NULL DEFAULT 0;

COMMENT ON COLUMN "public"."sys_user_group_user"."tenant_id" IS '租户编号';

UPDATE "public"."sys_user_group_user"
SET tenant_id = 1;

ALTER TABLE "public"."sys_oper_log"
    ADD "tenant_id" int8 NOT NULL DEFAULT 0;

COMMENT ON COLUMN "public"."sys_oper_log"."tenant_id" IS '租户编号';

UPDATE "public"."sys_oper_log"
SET tenant_id = 1;

ALTER TABLE "public"."sys_logininfor"
    ADD "tenant_id" int8 NOT NULL DEFAULT 0;

COMMENT ON COLUMN "public"."sys_logininfor"."tenant_id" IS '租户编号';

UPDATE "public"."sys_logininfor"
SET tenant_id = 1;

ALTER TABLE "public"."sys_notice"
    ADD "tenant_id" int8 NOT NULL DEFAULT 0;

COMMENT ON COLUMN "public"."sys_notice"."tenant_id" IS '租户编号';

UPDATE "public"."sys_notice"
SET tenant_id = 1;

ALTER TABLE "public"."sys_job"
    ADD "tenant_id" int8 NOT NULL DEFAULT 0;

COMMENT ON COLUMN "public"."sys_job"."tenant_id" IS '租户编号';

UPDATE "public"."sys_job"
SET tenant_id = 1;

ALTER TABLE "public"."sys_job_log"
    ADD "tenant_id" int8 NOT NULL DEFAULT 0;

COMMENT ON COLUMN "public"."sys_job_log"."tenant_id" IS '租户编号';

UPDATE "public"."sys_job_log"
SET tenant_id = 1;

ALTER TABLE "public"."file_storage"
    ADD "tenant_id" int8 NOT NULL DEFAULT 0;

COMMENT ON COLUMN "public"."file_storage"."tenant_id" IS '租户编号';

UPDATE "public"."file_storage"
SET tenant_id = 1;