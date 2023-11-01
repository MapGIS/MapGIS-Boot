-- ----------------------------
-- Update table name
-- ----------------------------
ALTER TABLE "public"."sys_config"
    RENAME TO "sys_configdef";

ALTER TABLE "public"."sys_user"
    RENAME TO "sys_userdef";