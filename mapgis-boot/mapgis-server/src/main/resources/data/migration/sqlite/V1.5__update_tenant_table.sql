-- ----------------------------
-- Add column tenant_key
-- ----------------------------
ALTER TABLE "sys_tenant"
    ADD tenant_key text(100) NOT NULL DEFAULT '';

-- ----------------------------
-- Modify column tenant_time default null
-- ----------------------------
ALTER TABLE "sys_tenant"
    RENAME TO "sys_tenant_old";

CREATE TABLE "sys_tenant"
(
    "tenant_id"         integer     NOT NULL PRIMARY KEY AUTOINCREMENT,
    "tenant_name"       text(50)    NOT NULL,
    "tenant_key"        text(100)   NOT NULL,
    "user_name"         text(30)    NOT NULL,
    "tenant_package_id" integer(20) NOT NULL,
    "tenant_time"       date                 DEFAULT NULL,
    "status"            text(1)     NOT NULL DEFAULT '0',
    "del_flag"          text(1)              DEFAULT '0',
    "create_by"         text(64)             DEFAULT '',
    "create_time"       text                 DEFAULT NULL,
    "update_by"         text(64)             DEFAULT '',
    "update_time"       text,
    "remark"            text(500)
);

INSERT INTO "sys_tenant" ("tenant_id", "tenant_name", "tenant_key", "user_name", "tenant_package_id", "tenant_time", "status",
                          "del_flag", "create_by", "create_time", "update_by", "update_time", "remark")
SELECT "tenant_id",
       "tenant_name",
       "tenant_key",
       "user_name",
       "tenant_package_id",
       "tenant_time",
       "status",
       "del_flag",
       "create_by",
       "create_time",
       "update_by",
       "update_time",
       "remark"
FROM sys_tenant_old;

DROP TABLE "sys_tenant_old";

-- ----------------------------
-- Modify system tenant record
-- ----------------------------
UPDATE "sys_tenant"
SET "tenant_key"  = 'system-tenant',
    "tenant_time" = NULL
WHERE "tenant_id" = 1;