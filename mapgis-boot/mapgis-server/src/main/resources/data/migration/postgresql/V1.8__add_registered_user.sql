-- ----------------------------
-- Sequence structure for sys_registered_user_registered_user_id_seq
-- ----------------------------
DROP SEQUENCE IF EXISTS "public"."sys_registered_user_registered_user_id_seq";
CREATE SEQUENCE "public"."sys_registered_user_registered_user_id_seq"
    INCREMENT 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    START 1
    CACHE 1;

-- ----------------------------
-- Table structure for sys_registered_user
-- ----------------------------
DROP TABLE IF EXISTS "public"."sys_registered_user";
CREATE TABLE "public"."sys_registered_user"
(
    "registered_user_id"   int8                                       NOT NULL DEFAULT nextval('sys_registered_user_registered_user_id_seq'::regclass),
    "registered_user_name" varchar(30) COLLATE "pg_catalog"."default" NOT NULL,
    "registered_nick_name" varchar(30) COLLATE "pg_catalog"."default" NOT NULL,
    "dept_id"              int8,
    "registered_info"      text COLLATE "pg_catalog"."default",
    "check_status"         int2                                                DEFAULT 0,
    "check_user"           varchar(64) COLLATE "pg_catalog"."default",
    "check_info"           text COLLATE "pg_catalog"."default",
    "create_by"            varchar(64) COLLATE "pg_catalog"."default"          DEFAULT ''::character varying,
    "create_time"          timestamp(6),
    "update_by"            varchar(64) COLLATE "pg_catalog"."default"          DEFAULT ''::character varying,
    "update_time"          timestamp(6),
    "tenant_id"            int8                                       NOT NULL DEFAULT 0
)
;
COMMENT ON COLUMN "public"."sys_registered_user"."registered_user_id" IS '注册用户ID';
COMMENT ON COLUMN "public"."sys_registered_user"."registered_user_name" IS '用户账号';
COMMENT ON COLUMN "public"."sys_registered_user"."registered_nick_name" IS '用户昵称';
COMMENT ON COLUMN "public"."sys_registered_user"."dept_id" IS '预加入部门ID';
COMMENT ON COLUMN "public"."sys_registered_user"."registered_info" IS '注册信息';
COMMENT ON COLUMN "public"."sys_registered_user"."check_status" IS '审核状态【0 审核中、1 审核通过、2 审核不通过】';
COMMENT ON COLUMN "public"."sys_registered_user"."check_user" IS '审核人';
COMMENT ON COLUMN "public"."sys_registered_user"."check_info" IS '审核信息';
COMMENT ON COLUMN "public"."sys_registered_user"."create_by" IS '创建者';
COMMENT ON COLUMN "public"."sys_registered_user"."create_time" IS '创建时间';
COMMENT ON COLUMN "public"."sys_registered_user"."update_by" IS '更新者';
COMMENT ON COLUMN "public"."sys_registered_user"."update_time" IS '更新时间';
COMMENT ON COLUMN "public"."sys_registered_user"."tenant_id" IS '租户编号';
COMMENT ON TABLE "public"."sys_registered_user" IS '用户注册表';

-- ----------------------------
-- Alter sequences owned by
-- ----------------------------
ALTER SEQUENCE "public"."sys_registered_user_registered_user_id_seq"
    OWNED BY "public"."sys_registered_user"."registered_user_id";
SELECT setval('"public"."sys_registered_user_registered_user_id_seq"', 1, false);

-- ----------------------------
-- Primary Key structure for table sys_registered_user
-- ----------------------------
ALTER TABLE "public"."sys_registered_user"
    ADD CONSTRAINT "sys_registered_user_pkey" PRIMARY KEY ("registered_user_id");