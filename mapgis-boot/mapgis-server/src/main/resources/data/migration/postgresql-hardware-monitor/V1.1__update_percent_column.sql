-- ----------------------------
-- Modify sys_cpu column percent to percentage
-- ----------------------------
ALTER TABLE "public"."sys_cpu"
    RENAME COLUMN "percent" TO "percentage";

-- ----------------------------
-- Modify sys_memory column percent to percentage
-- ----------------------------
ALTER TABLE "public"."sys_memory"
    RENAME COLUMN "percent" TO "percentage";