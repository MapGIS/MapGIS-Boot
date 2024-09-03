-- ----------------------------
-- Add column open_type
-- ----------------------------
ALTER TABLE `sys_menu`
    ADD COLUMN `open_type` int(1) NULL DEFAULT 0 COMMENT '打开方式（0新页面 1当前页面 2内嵌）';
