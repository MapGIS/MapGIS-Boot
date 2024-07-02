-- ----------------------------
-- Add column tenant_key
-- ----------------------------
ALTER TABLE "public"."sys_tenant"
    ADD tenant_key varchar(100) COLLATE "pg_catalog"."default" NOT NULL DEFAULT ''::character varying;

-- ----------------------------
-- Modify column tenant_time default null
-- ----------------------------
ALTER TABLE "public"."sys_tenant"
    ALTER COLUMN "tenant_time" DROP NOT NULL;

-- ----------------------------
-- Modify system tenant record
-- ----------------------------
UPDATE "public"."sys_tenant"
SET "tenant_key"  = 'system-tenant',
    "tenant_time" = NULL
WHERE "tenant_id" = 1;
