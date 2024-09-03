-- ----------------------------
-- Add column open_type
-- ----------------------------
ALTER TABLE "sys_menu"
    ADD "open_type" integer(1) DEFAULT 0;