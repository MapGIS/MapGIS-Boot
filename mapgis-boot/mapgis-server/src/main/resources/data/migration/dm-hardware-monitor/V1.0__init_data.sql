/*
 Navicat Premium Dump SQL

 Source Server         : localhost-dm
 Source Server Type    : Dameng
 Source Server Version : 801480 (08.01.480)
 Source Host           : localhost:5236
 Source Schema         : mapgis-xxx-hardware-monitor

 Target Server Type    : Dameng
 Target Server Version : 801480 (08.01.480)
 File Encoding         : 65001

 Date: 20/08/2025 15:49:56
*/


-- ----------------------------
-- Table structure for sys_cpu
-- ----------------------------
DROP TABLE IF EXISTS sys_cpu;
CREATE TABLE sys_cpu
(
    cpu_id     BIGINT IDENTITY(1,1) NOT NULL,
    percentage REAL      NOT NULL,
    time       TIMESTAMP NOT NULL,
    PRIMARY KEY (cpu_id)
)
;
COMMENT ON COLUMN sys_cpu.cpu_id IS 'CPU编号';
COMMENT ON COLUMN sys_cpu.percentage IS 'CPU使用率';
COMMENT ON COLUMN sys_cpu.time IS '监控时间';
COMMENT ON TABLE sys_cpu IS 'CPU信息表';

-- ----------------------------
-- Records of sys_cpu
-- ----------------------------

-- ----------------------------
-- Table structure for sys_disk
-- ----------------------------
DROP TABLE IF EXISTS sys_disk;
CREATE TABLE sys_disk
(
    disk_id   BIGINT IDENTITY(1,1) NOT NULL,
    speed     REAL      NOT NULL,
    readwrite INT DEFAULT 0,
    time      TIMESTAMP NOT NULL,
    PRIMARY KEY (disk_id)
)
;
COMMENT ON COLUMN sys_disk.disk_id IS '磁盘编号';
COMMENT ON COLUMN sys_disk.speed IS '磁盘读写速度';
COMMENT ON COLUMN sys_disk.readwrite IS '读写状态（0读取 1写入）';
COMMENT ON COLUMN sys_disk.time IS '监控时间';
COMMENT ON TABLE sys_disk IS '磁盘信息表';

-- ----------------------------
-- Records of sys_disk
-- ----------------------------

-- ----------------------------
-- Table structure for sys_memory
-- ----------------------------
DROP TABLE IF EXISTS sys_memory;
CREATE TABLE sys_memory
(
    memory_id  BIGINT IDENTITY(1,1) NOT NULL,
    percentage REAL      NOT NULL,
    time       TIMESTAMP NOT NULL,
    PRIMARY KEY (memory_id)
)
;
COMMENT ON COLUMN sys_memory.memory_id IS '内存ID';
COMMENT ON COLUMN sys_memory.percentage IS '内存使用率';
COMMENT ON COLUMN sys_memory.time IS '监控时间';
COMMENT ON TABLE sys_memory IS '内存信息表';

-- ----------------------------
-- Records of sys_memory
-- ----------------------------

-- ----------------------------
-- Table structure for sys_network
-- ----------------------------
DROP TABLE IF EXISTS sys_network;
CREATE TABLE sys_network
(
    network_id BIGINT IDENTITY(1,1) NOT NULL,
    speed      REAL      NOT NULL,
    updown     INT DEFAULT 0,
    time       TIMESTAMP NOT NULL,
    PRIMARY KEY (network_id)
)
;
COMMENT ON COLUMN sys_network.network_id IS '网络ID';
COMMENT ON COLUMN sys_network.speed IS '网络访问速度';
COMMENT ON COLUMN sys_network.updown IS '上行下行状态（0上行 1下行）';
COMMENT ON COLUMN sys_network.time IS '监控时间';
COMMENT ON TABLE sys_network IS '网络信息表';

-- ----------------------------
-- Records of sys_network
-- ----------------------------
