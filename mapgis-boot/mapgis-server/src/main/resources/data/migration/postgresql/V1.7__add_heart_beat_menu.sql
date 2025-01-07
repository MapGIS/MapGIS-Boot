-- ----------------------------
-- Sequence structure for sys_heart_beat_heart_beat_id_seq
-- ----------------------------
DROP SEQUENCE IF EXISTS "public"."sys_heart_beat_heart_beat_id_seq";
CREATE SEQUENCE "public"."sys_heart_beat_heart_beat_id_seq"
    INCREMENT 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    START 1
    CACHE 1;

-- ----------------------------
-- Table structure for sys_heart_beat
-- ----------------------------
-- ----------------------------
-- Table structure for sys_heart_beat
-- ----------------------------
DROP TABLE IF EXISTS "public"."sys_heart_beat";
CREATE TABLE "public"."sys_heart_beat"
(
    "heart_beat_id"      int8                                        NOT NULL DEFAULT nextval('sys_heart_beat_heart_beat_id_seq'::regclass),
    "project_path"       varchar(255) COLLATE "pg_catalog"."default" NOT NULL,
    "server_ip"          varchar(255) COLLATE "pg_catalog"."default" NOT NULL,
    "process_no"         varchar(32) COLLATE "pg_catalog"."default"  NOT NULL,
    "process_start_time" timestamp(6)                                NOT NULL,
    "heart_beat_time"    timestamp(6)                                NOT NULL
)
;
COMMENT ON COLUMN "public"."sys_heart_beat"."heart_beat_id" IS '心跳id';
COMMENT ON COLUMN "public"."sys_heart_beat"."project_path" IS '项目路径';
COMMENT ON COLUMN "public"."sys_heart_beat"."server_ip" IS '服务器ip';
COMMENT ON COLUMN "public"."sys_heart_beat"."process_no" IS '进程号';
COMMENT ON COLUMN "public"."sys_heart_beat"."process_start_time" IS '进程开始时间';
COMMENT ON COLUMN "public"."sys_heart_beat"."heart_beat_time" IS '心跳时间';
COMMENT ON TABLE "public"."sys_heart_beat" IS '系统心跳表';

-- ----------------------------
-- Alter sequences owned by
-- ----------------------------
ALTER SEQUENCE "public"."sys_heart_beat_heart_beat_id_seq"
    OWNED BY "public"."sys_heart_beat"."heart_beat_id";
SELECT setval('"public"."sys_heart_beat_heart_beat_id_seq"', 1, true);

-- ----------------------------
-- Primary Key structure for table sys_heart_beat
-- ----------------------------
ALTER TABLE "public"."sys_heart_beat"
    ADD CONSTRAINT "sys_heart_beat_pkey" PRIMARY KEY ("heart_beat_id");

-- ----------------------------
-- Add heart beat menu
-- ----------------------------
INSERT INTO "public"."sys_menu"
VALUES (130, '心跳监控', 1, 4, 'heartBeat', 'monitor/heartBeat/index', '', 1, 0, 'C', '0', '0', 'monitor:heartBeat:list', 'heart', 'admin',
        '2022-03-23 22:12:32', '', NULL, '系统心跳菜单', 0);