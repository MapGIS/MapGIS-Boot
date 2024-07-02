-- ----------------------------
-- Add column tenant_key
-- ----------------------------
ALTER TABLE `sys_tenant`
    ADD tenant_key varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '租户标识';

-- ----------------------------
-- Modify column tenant_time default null
-- ----------------------------
ALTER TABLE `sys_tenant`
    MODIFY COLUMN tenant_time datetime NULL DEFAULT NULL COMMENT '租赁结束时间';

-- ----------------------------
-- Modify system tenant record
-- ----------------------------
UPDATE `sys_tenant`
SET `tenant_key`  = 'system-tenant',
    `tenant_time` = NULL
WHERE `tenant_id` = 1;