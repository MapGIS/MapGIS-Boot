/*
 Navicat Premium Dump SQL

 Source Server         : localhost-dm
 Source Server Type    : Dameng
 Source Server Version : 801480 (08.01.480)
 Source Host           : localhost:5236
 Source Schema         : mapgis-xxx-access-log

 Target Server Type    : Dameng
 Target Server Version : 801480 (08.01.480)
 File Encoding         : 65001

 Date: 20/08/2025 15:49:43
*/


-- ----------------------------
-- Table structure for sys_http_access
-- ----------------------------
DROP TABLE IF EXISTS sys_http_access;
CREATE TABLE sys_http_access
(
    access_id          BIGINT IDENTITY(1,1) NOT NULL,
    ipaddr             VARCHAR(128 CHAR) DEFAULT '',
    url                CLOB,
    method             CLOB,
    query_string       CLOB,
    request_headers    CLOB,
    request_body       CLOB,
    request_body_size  INT               DEFAULT 0,
    response_status    INT,
    response_headers   CLOB,
    response_body      CLOB,
    response_body_size INT               DEFAULT 0,
    time               INT,
    access_time        TIMESTAMP,
    PRIMARY KEY (access_id)
)
;
COMMENT ON COLUMN sys_http_access.access_id IS '访问ID';
COMMENT ON COLUMN sys_http_access.ipaddr IS '客户端IP';
COMMENT ON COLUMN sys_http_access.url IS '请求URL';
COMMENT ON COLUMN sys_http_access.method IS '方法名称';
COMMENT ON COLUMN sys_http_access.query_string IS '请求参数';
COMMENT ON COLUMN sys_http_access.request_headers IS '请求头';
COMMENT ON COLUMN sys_http_access.request_body IS '请求体';
COMMENT ON COLUMN sys_http_access.request_body_size IS '请求体大小';
COMMENT ON COLUMN sys_http_access.response_status IS '返回状态码';
COMMENT ON COLUMN sys_http_access.response_headers IS '响应头';
COMMENT ON COLUMN sys_http_access.response_body IS '响应体';
COMMENT ON COLUMN sys_http_access.response_body_size IS '响应体大小';
COMMENT ON COLUMN sys_http_access.time IS '耗时';
COMMENT ON COLUMN sys_http_access.access_time IS '开始时间';
COMMENT ON TABLE sys_http_access IS 'Http访问日志表';

-- ----------------------------
-- Records of sys_http_access
-- ----------------------------
