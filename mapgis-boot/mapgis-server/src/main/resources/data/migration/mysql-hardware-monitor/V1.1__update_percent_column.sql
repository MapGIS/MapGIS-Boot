-- ----------------------------
-- Modify sys_cpu column percent to percentage
-- ----------------------------
ALTER TABLE `sys_cpu`
    CHANGE COLUMN `percent` `percentage` float NOT NULL COMMENT 'CPU使用率' AFTER `cpu_id`;

-- ----------------------------
-- Modify sys_memory column percent to percentage
-- ----------------------------
ALTER TABLE `sys_memory`
    CHANGE COLUMN `percent` `percentage` float NOT NULL COMMENT '内存使用率' AFTER `memory_id`;