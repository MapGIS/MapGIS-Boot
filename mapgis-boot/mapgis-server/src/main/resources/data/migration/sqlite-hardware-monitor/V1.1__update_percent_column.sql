-- ----------------------------
-- Modify sys_cpu column percent to percentage
-- ----------------------------
ALTER TABLE "sys_cpu"
    RENAME TO "sys_cpu_old";

CREATE TABLE "sys_cpu"
(
    "cpu_id"     integer NOT NULL PRIMARY KEY AUTOINCREMENT,
    "percentage" float   NOT NULL,
    "time"       text    NOT NULL
);

INSERT INTO "sys_cpu" ("cpu_id", "percentage", "time")
SELECT "cpu_id", "percent", "time"
FROM "sys_cpu_old";

DROP TABLE "sys_cpu_old";

-- ----------------------------
-- Modify sys_memory column percent to percentage
-- ----------------------------
ALTER TABLE "sys_memory"
    RENAME TO "sys_memory_old";

CREATE TABLE "sys_memory"
(
    "memory_id"  integer NOT NULL PRIMARY KEY AUTOINCREMENT,
    "percentage" float   NOT NULL,
    "time"       text    NOT NULL
);

INSERT INTO "sys_memory" ("memory_id", "percentage", "time")
SELECT "memory_id", "percent", "time"
FROM "sys_memory_old";

DROP TABLE "sys_memory_old";