-- ----------------------------
-- Add column open_type
-- ----------------------------
ALTER TABLE "public"."sys_menu"
    ADD COLUMN "open_type" int4 DEFAULT 0;

COMMENT ON COLUMN "public"."sys_menu"."open_type" IS '打开方式（0新页面 1当前页面 2内嵌）';