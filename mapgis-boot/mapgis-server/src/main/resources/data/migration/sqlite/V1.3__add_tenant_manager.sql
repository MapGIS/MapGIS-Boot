-- ----------------------------
-- Table structure for sys_tenant
-- ----------------------------
DROP TABLE IF EXISTS "sys_tenant";
CREATE TABLE "sys_tenant"
(
    "tenant_id"         integer     NOT NULL PRIMARY KEY AUTOINCREMENT,
    "tenant_name"       text(50)    NOT NULL,
    "user_name"         text(30)    NOT NULL,
    "tenant_package_id" integer(20) NOT NULL,
    "tenant_time"       date        NOT NULL,
    "status"            text(1)     NOT NULL DEFAULT '0',
    "del_flag"          text(1)              DEFAULT '0',
    "create_by"         text(64)             DEFAULT '',
    "create_time"       text                 DEFAULT NULL,
    "update_by"         text(64)             DEFAULT '',
    "update_time"       text,
    "remark"            text(500)
);

-- ----------------------------
-- Records of sys_tenant
-- ----------------------------
INSERT INTO "sys_tenant"
VALUES (1, '系统租户', 'admin', 0, '4102329600000', 0, 0, 'admin', '2023-10-25 14:03:08', '', NULL, NULL);

-- ----------------------------
-- Table structure for sys_tenant_package
-- ----------------------------
DROP TABLE IF EXISTS "sys_tenant_package";
CREATE TABLE "sys_tenant_package"
(
    "tenant_package_id"   integer  NOT NULL PRIMARY KEY AUTOINCREMENT,
    "tenant_package_name" text(30) NOT NULL,
    "menu_ids"            text,
    "status"              text(1)  NOT NULL DEFAULT '0',
    "del_flag"            text(1)           DEFAULT '0',
    "create_by"           text(64)          DEFAULT '',
    "create_time"         text,
    "update_by"           text(64)          DEFAULT '',
    "update_time"         text,
    "remark"              text(500)
);

-- ----------------------------
-- Records of sys_tenant_package
-- ----------------------------

-- ----------------------------
-- Records of sys_menu
-- ----------------------------
INSERT INTO "sys_menu"
VALUES (127, '租户套餐', 3, 1, 'tenantPackage', 'system/tenantPackage/index', '', 1, 0, 'C', '0', '0', 'system:tenantPackage:list',
        'shopping-cart', 'admin', '2023-10-26 13:37:00', '', NULL, '租户套餐菜单');
INSERT INTO "sys_menu"
VALUES (128, '租户管理', 3, 1, 'tenant', 'system/tenant/index', '', 1, 0, 'C', '0', '0', 'system:tenant:list', 'cluster', 'admin',
        '2023-10-26 13:37:18', '', NULL, '租户管理菜单');
INSERT INTO "sys_menu"
VALUES (1085, '租户套餐查询', 127, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:tenantPackage:query', '#', 'admin', '2023-10-26 13:37:00',
        '', NULL, '');
INSERT INTO "sys_menu"
VALUES (1086, '租户套餐新增', 127, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:tenantPackage:add', '#', 'admin', '2023-10-26 13:37:00', '',
        NULL, '');
INSERT INTO "sys_menu"
VALUES (1087, '租户套餐修改', 127, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:tenantPackage:edit', '#', 'admin', '2023-10-26 13:37:00', '',
        NULL, '');
INSERT INTO "sys_menu"
VALUES (1088, '租户套餐删除', 127, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:tenantPackage:remove', '#', 'admin', '2023-10-26 13:37:00',
        '', NULL, '');
INSERT INTO "sys_menu"
VALUES (1089, '租户套餐导出', 127, 5, '', '', '', 1, 0, 'F', '0', '0', 'system:tenantPackage:export', '#', 'admin', '2023-10-26 13:37:00',
        '', NULL, '');
INSERT INTO "sys_menu"
VALUES (1090, '租户查询', 128, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:tenant:query', '#', 'admin', '2023-10-26 13:37:18', '', NULL,
        '');
INSERT INTO "sys_menu"
VALUES (1091, '租户新增', 128, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:tenant:add', '#', 'admin', '2023-10-26 13:37:18', '', NULL, '');
INSERT INTO "sys_menu"
VALUES (1092, '租户修改', 128, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:tenant:edit', '#', 'admin', '2023-10-26 13:37:18', '', NULL, '');
INSERT INTO "sys_menu"
VALUES (1093, '租户删除', 128, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:tenant:remove', '#', 'admin', '2023-10-26 13:37:18', '', NULL,
        '');
INSERT INTO "sys_menu"
VALUES (1094, '租户导出', 128, 5, '', '', '', 1, 0, 'F', '0', '0', 'system:tenant:export', '#', 'admin', '2023-10-26 13:37:18', '', NULL,
        '');

-- ----------------------------
-- add tenant_id
-- ----------------------------
ALTER TABLE "sys_user"
    ADD "tenant_id" integer(20) NOT NULL DEFAULT 0;
UPDATE "sys_user"
SET tenant_id = 1;

ALTER TABLE "sys_role"
    ADD "tenant_id" integer(20) NOT NULL DEFAULT 0;
UPDATE "sys_role"
SET tenant_id = 1;

ALTER TABLE "sys_post"
    ADD "tenant_id" integer(20) NOT NULL DEFAULT 0;
UPDATE "sys_post"
SET tenant_id = 1;

ALTER TABLE "sys_user_role"
    ADD "tenant_id" integer(20) NOT NULL DEFAULT 0;
UPDATE "sys_user_role"
SET tenant_id = 1;

ALTER TABLE "sys_user_post"
    ADD "tenant_id" integer(20) NOT NULL DEFAULT 0;
UPDATE "sys_user_post"
SET tenant_id = 1;

ALTER TABLE "sys_dept"
    ADD "tenant_id" integer(20) NOT NULL DEFAULT 0;
UPDATE "sys_dept"
SET tenant_id = 1;

ALTER TABLE "sys_role_dept"
    ADD "tenant_id" integer(20) NOT NULL DEFAULT 0;
UPDATE "sys_role_dept"
SET tenant_id = 1;

ALTER TABLE "sys_role_menu"
    ADD "tenant_id" integer(20) NOT NULL DEFAULT 0;
UPDATE "sys_role_menu"
SET tenant_id = 1;

ALTER TABLE "sys_user_group"
    ADD "tenant_id" integer(20) NOT NULL DEFAULT 0;
UPDATE "sys_user_group"
SET tenant_id = 1;

ALTER TABLE "sys_user_group_role"
    ADD "tenant_id" integer(20) NOT NULL DEFAULT 0;
UPDATE "sys_user_group_role"
SET tenant_id = 1;

ALTER TABLE "sys_user_group_user"
    ADD "tenant_id" integer(20) NOT NULL DEFAULT 0;
UPDATE "sys_user_group_user"
SET tenant_id = 1;

ALTER TABLE "sys_oper_log"
    ADD "tenant_id" integer(20) NOT NULL DEFAULT 0;
UPDATE "sys_oper_log"
SET tenant_id = 1;

ALTER TABLE "sys_logininfor"
    ADD "tenant_id" integer(20) NOT NULL DEFAULT 0;
UPDATE "sys_logininfor"
SET tenant_id = 1;

ALTER TABLE "sys_notice"
    ADD "tenant_id" integer(20) NOT NULL DEFAULT 0;
UPDATE "sys_notice"
SET tenant_id = 1;

ALTER TABLE "sys_job"
    ADD "tenant_id" integer(20) NOT NULL DEFAULT 0;
UPDATE "sys_job"
SET tenant_id = 1;

ALTER TABLE "sys_job_log"
    ADD "tenant_id" integer(20) NOT NULL DEFAULT 0;
UPDATE "sys_job_log"
SET tenant_id = 1;

ALTER TABLE "file_storage"
    ADD "tenant_id" integer(20) NOT NULL DEFAULT 0;
UPDATE "file_storage"
SET tenant_id = 1;