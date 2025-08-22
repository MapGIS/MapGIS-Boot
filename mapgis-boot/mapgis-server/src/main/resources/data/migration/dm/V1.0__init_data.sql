/*
 Navicat Premium Dump SQL

 Source Server         : localhost-dm
 Source Server Type    : Dameng
 Source Server Version : 801480 (08.01.480)
 Source Host           : localhost:5236
 Source Schema         : mapgis-xxx

 Target Server Type    : Dameng
 Target Server Version : 801480 (08.01.480)
 File Encoding         : 65001

 Date: 20/08/2025 15:48:45
*/


-- ----------------------------
-- Table structure for file_storage
-- ----------------------------
DROP TABLE IF EXISTS file_storage;
CREATE TABLE file_storage
(
    file_id     BIGINT IDENTITY(1, 1) NOT NULL,
    engine      VARCHAR(255 CHAR),
    bucket      VARCHAR(255 CHAR),
    name        TEXT,
    suffix      VARCHAR(255 CHAR),
    size_kb     BIGINT,
    size        VARCHAR(255 CHAR),
    url         TEXT,
    thumbnail   CLOB,
    create_by   VARCHAR(64 CHAR) DEFAULT '',
    create_time TIMESTAMP,
    update_by   VARCHAR(64 CHAR) DEFAULT '',
    update_time TIMESTAMP,
    remark      VARCHAR(500 CHAR),
    tenant_id   BIGINT           DEFAULT 0 NOT NULL,
    PRIMARY KEY (file_id)
)
;
COMMENT ON COLUMN file_storage.file_id IS '文件ID';
COMMENT ON COLUMN file_storage.engine IS '存储引擎';
COMMENT ON COLUMN file_storage.bucket IS '存储桶';
COMMENT ON COLUMN file_storage.name IS '文件名称';
COMMENT ON COLUMN file_storage.suffix IS '文件后缀';
COMMENT ON COLUMN file_storage.size_kb IS '文件大小kb';
COMMENT ON COLUMN file_storage.size IS '文件大小（格式化后）';
COMMENT ON COLUMN file_storage.url IS '文件地址';
COMMENT ON COLUMN file_storage.thumbnail IS '图片缩略图';
COMMENT ON COLUMN file_storage.create_by IS '创建者';
COMMENT ON COLUMN file_storage.create_time IS '创建时间';
COMMENT ON COLUMN file_storage.update_by IS '更新者';
COMMENT ON COLUMN file_storage.update_time IS '更新时间';
COMMENT ON COLUMN file_storage.remark IS '备注';
COMMENT ON COLUMN file_storage.tenant_id IS '租户编号';
COMMENT ON TABLE file_storage IS '文件存储表';

-- ----------------------------
-- Records of file_storage
-- ----------------------------

-- ----------------------------
-- Table structure for gen_table
-- ----------------------------
DROP TABLE IF EXISTS gen_table;
CREATE TABLE gen_table
(
    table_id          BIGINT IDENTITY(1, 1) NOT NULL,
    table_name        VARCHAR(200 CHAR) DEFAULT '',
    table_comment     VARCHAR(500 CHAR) DEFAULT '',
    sub_table_name    VARCHAR(64 CHAR),
    sub_table_fk_name VARCHAR(64 CHAR),
    class_name        VARCHAR(100 CHAR) DEFAULT '',
    tpl_category      VARCHAR(200 CHAR) DEFAULT 'crud',
    package_name      VARCHAR(100 CHAR),
    module_name       VARCHAR(30 CHAR),
    business_name     VARCHAR(30 CHAR),
    function_name     VARCHAR(50 CHAR),
    function_author   VARCHAR(50 CHAR),
    gen_type          CHAR(1 CHAR)      DEFAULT '0',
    gen_path          VARCHAR(200 CHAR) DEFAULT '/',
    options           VARCHAR(1000 CHAR),
    create_by         VARCHAR(64 CHAR)  DEFAULT '',
    create_time       TIMESTAMP,
    update_by         VARCHAR(64 CHAR)  DEFAULT '',
    update_time       TIMESTAMP,
    remark            VARCHAR(500 CHAR),
    PRIMARY KEY (table_id)
)
;
COMMENT ON COLUMN gen_table.table_id IS '编号';
COMMENT ON COLUMN gen_table.table_name IS '表名称';
COMMENT ON COLUMN gen_table.table_comment IS '表描述';
COMMENT ON COLUMN gen_table.sub_table_name IS '关联子表的表名';
COMMENT ON COLUMN gen_table.sub_table_fk_name IS '子表关联的外键名';
COMMENT ON COLUMN gen_table.class_name IS '实体类名称';
COMMENT ON COLUMN gen_table.tpl_category IS '使用的模板（crud单表操作 tree树表操作）';
COMMENT ON COLUMN gen_table.package_name IS '生成包路径';
COMMENT ON COLUMN gen_table.module_name IS '生成模块名';
COMMENT ON COLUMN gen_table.business_name IS '生成业务名';
COMMENT ON COLUMN gen_table.function_name IS '生成功能名';
COMMENT ON COLUMN gen_table.function_author IS '生成功能作者';
COMMENT ON COLUMN gen_table.gen_type IS '生成代码方式（0zip压缩包 1自定义路径）';
COMMENT ON COLUMN gen_table.gen_path IS '生成路径（不填默认项目路径）';
COMMENT ON COLUMN gen_table.options IS '其它生成选项';
COMMENT ON COLUMN gen_table.create_by IS '创建者';
COMMENT ON COLUMN gen_table.create_time IS '创建时间';
COMMENT ON COLUMN gen_table.update_by IS '更新者';
COMMENT ON COLUMN gen_table.update_time IS '更新时间';
COMMENT ON COLUMN gen_table.remark IS '备注';
COMMENT ON TABLE gen_table IS '代码生成业务表';

-- ----------------------------
-- Records of gen_table
-- ----------------------------

-- ----------------------------
-- Table structure for gen_table_column
-- ----------------------------
DROP TABLE IF EXISTS gen_table_column;
CREATE TABLE gen_table_column
(
    column_id      BIGINT IDENTITY(1, 1) NOT NULL,
    table_id       BIGINT,
    column_name    VARCHAR(200 CHAR),
    column_comment VARCHAR(500 CHAR),
    column_type    VARCHAR(100 CHAR),
    java_type      VARCHAR(500 CHAR),
    java_field     VARCHAR(200 CHAR),
    is_pk          CHAR(1 CHAR),
    is_increment   CHAR(1 CHAR),
    is_required    CHAR(1 CHAR),
    is_insert      CHAR(1 CHAR),
    is_edit        CHAR(1 CHAR),
    is_list        CHAR(1 CHAR),
    is_query       CHAR(1 CHAR),
    query_type     VARCHAR(200 CHAR) DEFAULT 'EQ',
    html_type      VARCHAR(200 CHAR),
    dict_type      VARCHAR(200 CHAR) DEFAULT '',
    sort           INT,
    create_by      VARCHAR(64 CHAR)  DEFAULT '',
    create_time    TIMESTAMP,
    update_by      VARCHAR(64 CHAR)  DEFAULT '',
    update_time    TIMESTAMP,
    PRIMARY KEY (column_id)
)
;
COMMENT ON COLUMN gen_table_column.column_id IS '编号';
COMMENT ON COLUMN gen_table_column.table_id IS '归属表编号';
COMMENT ON COLUMN gen_table_column.column_name IS '列名称';
COMMENT ON COLUMN gen_table_column.column_comment IS '列描述';
COMMENT ON COLUMN gen_table_column.column_type IS '列类型';
COMMENT ON COLUMN gen_table_column.java_type IS 'JAVA类型';
COMMENT ON COLUMN gen_table_column.java_field IS 'JAVA字段名';
COMMENT ON COLUMN gen_table_column.is_pk IS '是否主键（1是）';
COMMENT ON COLUMN gen_table_column.is_increment IS '是否自增（1是）';
COMMENT ON COLUMN gen_table_column.is_required IS '是否必填（1是）';
COMMENT ON COLUMN gen_table_column.is_insert IS '是否为插入字段（1是）';
COMMENT ON COLUMN gen_table_column.is_edit IS '是否编辑字段（1是）';
COMMENT ON COLUMN gen_table_column.is_list IS '是否列表字段（1是）';
COMMENT ON COLUMN gen_table_column.is_query IS '是否查询字段（1是）';
COMMENT ON COLUMN gen_table_column.query_type IS '查询方式（等于、不等于、大于、小于、范围）';
COMMENT ON COLUMN gen_table_column.html_type IS '显示类型（文本框、文本域、下拉框、复选框、单选框、日期控件）';
COMMENT ON COLUMN gen_table_column.dict_type IS '字典类型';
COMMENT ON COLUMN gen_table_column.sort IS '排序';
COMMENT ON COLUMN gen_table_column.create_by IS '创建者';
COMMENT ON COLUMN gen_table_column.create_time IS '创建时间';
COMMENT ON COLUMN gen_table_column.update_by IS '更新者';
COMMENT ON COLUMN gen_table_column.update_time IS '更新时间';
COMMENT ON TABLE gen_table_column IS '代码生成业务表字段';

-- ----------------------------
-- Records of gen_table_column
-- ----------------------------

-- ----------------------------
-- Table structure for sys_auth_config
-- ----------------------------
DROP TABLE IF EXISTS sys_auth_config;
CREATE TABLE sys_auth_config
(
    config_id          INT IDENTITY(1, 1) NOT NULL,
    type               VARCHAR(255 CHAR) DEFAULT '',
    name               VARCHAR(255 CHAR) DEFAULT '',
    icon               CLOB,
    help               VARCHAR(255 CHAR) DEFAULT '',
    client_id          VARCHAR(255 CHAR) DEFAULT '',
    client_secret      VARCHAR(255 CHAR) DEFAULT '',
    redirect_uri       VARCHAR(255 CHAR) DEFAULT '',
    auth_request_class VARCHAR(500 CHAR) DEFAULT '',
    status             CHAR(1 CHAR)      DEFAULT '0',
    create_by          VARCHAR(64 CHAR)  DEFAULT '',
    create_time        TIMESTAMP,
    update_by          VARCHAR(64 CHAR)  DEFAULT '',
    update_time        TIMESTAMP,
    remark             VARCHAR(500 CHAR),
    PRIMARY KEY (config_id)
)
;
COMMENT ON COLUMN sys_auth_config.config_id IS '配置ID';
COMMENT ON COLUMN sys_auth_config.type IS '登录平台';
COMMENT ON COLUMN sys_auth_config.name IS '登录名称';
COMMENT ON COLUMN sys_auth_config.icon IS '登录图标';
COMMENT ON COLUMN sys_auth_config.help IS '登录帮助';
COMMENT ON COLUMN sys_auth_config.client_id IS '客户端Id';
COMMENT ON COLUMN sys_auth_config.client_secret IS '客户端秘钥';
COMMENT ON COLUMN sys_auth_config.redirect_uri IS '回调地址';
COMMENT ON COLUMN sys_auth_config.auth_request_class IS '授权请求类';
COMMENT ON COLUMN sys_auth_config.status IS '状态（0正常 1停用）';
COMMENT ON COLUMN sys_auth_config.create_by IS '创建者';
COMMENT ON COLUMN sys_auth_config.create_time IS '创建时间';
COMMENT ON COLUMN sys_auth_config.update_by IS '更新者';
COMMENT ON COLUMN sys_auth_config.update_time IS '更新时间';
COMMENT ON COLUMN sys_auth_config.remark IS '备注';
COMMENT ON TABLE sys_auth_config IS '第三方登录配置表';

-- ----------------------------
-- Records of sys_auth_config
-- ----------------------------

-- ----------------------------
-- Table structure for sys_auth_user
-- ----------------------------
DROP TABLE IF EXISTS sys_auth_user;
CREATE TABLE sys_auth_user
(
    auth_id     BIGINT IDENTITY(1, 1) NOT NULL,
    uuid        VARCHAR(500 CHAR) NOT NULL,
    user_id     BIGINT,
    login_name  VARCHAR(30 CHAR)  NOT NULL,
    user_name   VARCHAR(30 CHAR)  DEFAULT '',
    avatar      VARCHAR(500 CHAR) DEFAULT '',
    email       VARCHAR(255 CHAR) DEFAULT '',
    source      VARCHAR(255 CHAR) DEFAULT '',
    create_time TIMESTAMP,
    PRIMARY KEY (auth_id)
)
;
COMMENT ON COLUMN sys_auth_user.auth_id IS '授权ID';
COMMENT ON COLUMN sys_auth_user.uuid IS '第三方平台用户唯一ID';
COMMENT ON COLUMN sys_auth_user.user_id IS '系统用户ID';
COMMENT ON COLUMN sys_auth_user.login_name IS '登录账号';
COMMENT ON COLUMN sys_auth_user.user_name IS '用户昵称';
COMMENT ON COLUMN sys_auth_user.avatar IS '头像地址';
COMMENT ON COLUMN sys_auth_user.email IS '用户邮箱';
COMMENT ON COLUMN sys_auth_user.source IS '用户来源';
COMMENT ON COLUMN sys_auth_user.create_time IS '创建时间';
COMMENT ON TABLE sys_auth_user IS '第三方授权表';

-- ----------------------------
-- Records of sys_auth_user
-- ----------------------------

-- ----------------------------
-- Table structure for sys_configdef
-- ----------------------------
DROP TABLE IF EXISTS sys_configdef;
CREATE TABLE sys_configdef
(
    config_id    INT IDENTITY(100, 1) NOT NULL,
    config_name  VARCHAR(100 CHAR) DEFAULT '',
    config_key   VARCHAR(100 CHAR) DEFAULT '',
    config_value CLOB,
    config_type  CHAR(1 CHAR)      DEFAULT 'N',
    create_by    VARCHAR(64 CHAR)  DEFAULT '',
    create_time  TIMESTAMP,
    update_by    VARCHAR(64 CHAR)  DEFAULT '',
    update_time  TIMESTAMP,
    remark       VARCHAR(500 CHAR),
    PRIMARY KEY (config_id)
)
;
COMMENT ON COLUMN sys_configdef.config_id IS '参数主键';
COMMENT ON COLUMN sys_configdef.config_name IS '参数名称';
COMMENT ON COLUMN sys_configdef.config_key IS '参数键名';
COMMENT ON COLUMN sys_configdef.config_value IS '参数键值';
COMMENT ON COLUMN sys_configdef.config_type IS '系统内置（Y是 N否）';
COMMENT ON COLUMN sys_configdef.create_by IS '创建者';
COMMENT ON COLUMN sys_configdef.create_time IS '创建时间';
COMMENT ON COLUMN sys_configdef.update_by IS '更新者';
COMMENT ON COLUMN sys_configdef.update_time IS '更新时间';
COMMENT ON COLUMN sys_configdef.remark IS '备注';
COMMENT ON TABLE sys_configdef IS '参数配置表';

-- ----------------------------
-- Records of sys_configdef
-- ----------------------------
SET IDENTITY_INSERT sys_configdef ON;
INSERT INTO sys_configdef (config_id, config_name, config_key, config_value, config_type, create_by, create_time, update_by, update_time,
                           remark)
VALUES (1, '安全配置-初始密码配置', 'security.initPassword', 'MapGIS123', 'Y', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '用户初始密码');
INSERT INTO sys_configdef (config_id, config_name, config_key, config_value, config_type, create_by, create_time, update_by, update_time,
                           remark)
VALUES (2, '安全配置-用户注册配置', 'security.register', '{"enabled":true,"defaultRoleIds":[3]}', 'Y', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '用户注册管理');
INSERT INTO sys_configdef (config_id, config_name, config_key, config_value, config_type, create_by, create_time, update_by, update_time,
                           remark)
VALUES (3, '系统配置-基本配置', 'system.base',
        '{"header":{"defaultLogoAndTitle":true,"logo":"","title":""},"footer":{"copyright":"Copyright © 2025 武汉中地数码科技有限公司"}}',
        'Y', 'admin', TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '系统基本配置');
INSERT INTO sys_configdef (config_id, config_name, config_key, config_value, config_type, create_by, create_time, update_by, update_time,
                           remark)
VALUES (4, '安全配置-密码安全配置', 'security.passwordProtected', '{"enabled":true,"maxRetryCount":5,"lockTime":10,"isLockedByIp":true}',
        'Y', 'admin', TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '密码安全配置');
INSERT INTO sys_configdef (config_id, config_name, config_key, config_value, config_type, create_by, create_time, update_by, update_time,
                           remark)
VALUES (5, '安全配置-登录配置', 'security.login',
        '{"soloLoginEnabled":true,"captchaEnabled":true,"tipEnabled":true,"failedMessageEnabled":false,"captchaType":"math","maxRetryCount":1,"recordTime":10}',
        'Y', 'admin', TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '用户登录配置');
INSERT INTO sys_configdef (config_id, config_name, config_key, config_value, config_type, create_by, create_time, update_by, update_time,
                           remark)
VALUES (6, '安全配置-第三方登录配置', 'security.oauth', '{"defaultUserGroupIds":[1]}', 'Y', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '第三方登录配置');
INSERT INTO sys_configdef (config_id, config_name, config_key, config_value, config_type, create_by, create_time, update_by, update_time,
                           remark)
VALUES (7, '安全配置-CAS登录配置', 'security.cas', '{"enabled":false,"isReserveDefaultLogin":false,"casServerUrl":""}', 'Y', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, 'CAS登录配置');
INSERT INTO sys_configdef (config_id, config_name, config_key, config_value, config_type, create_by, create_time, update_by, update_time,
                           remark)
VALUES (8, '安全配置-LDAP登录配置', 'security.ldap',
        '{"enabled":false,"url":"","base":"","userDn":"","password":"","defaultUserGroupIds":[1],"roleMapping":[]}', 'Y', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, 'LDAP登录配置');
INSERT INTO sys_configdef (config_id, config_name, config_key, config_value, config_type, create_by, create_time, update_by, update_time,
                           remark)
VALUES (9, '日志配置', 'log', '{"systemLoglevel":"INFO","httpAccessEnabled":false,"httpAccessMonitorUrls":[]}', 'Y', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '日志配置');
INSERT INTO sys_configdef (config_id, config_name, config_key, config_value, config_type, create_by, create_time, update_by, update_time,
                           remark)
VALUES (10, '安全配置-邮件配置', 'security.email',
        '{"smtpServer":{"host":"","port":"","secureConnection":"NONE","senderEmail":"","senderName":"","username":"","password":""}}', 'Y',
        'admin', TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '邮件配置');
INSERT INTO sys_configdef (config_id, config_name, config_key, config_value, config_type, create_by, create_time, update_by, update_time,
                           remark)
VALUES (11, '监控配置', 'monitor', '{"logEmailNotification":{"level":"off","frequency":"PT1H","emails":"","subject":""}}', 'Y', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '监控配置');
SET IDENTITY_INSERT sys_configdef OFF;

-- ----------------------------
-- Table structure for sys_dept
-- ----------------------------
DROP TABLE IF EXISTS sys_dept;
CREATE TABLE sys_dept
(
    dept_id     BIGINT IDENTITY(200, 1) NOT NULL,
    parent_id   BIGINT           DEFAULT 0,
    ancestors   VARCHAR(50 CHAR) DEFAULT '',
    dept_name   VARCHAR(30 CHAR) DEFAULT '',
    order_num   INT              DEFAULT 0,
    del_flag    CHAR(1 CHAR)     DEFAULT '0',
    create_by   VARCHAR(64 CHAR) DEFAULT '',
    create_time TIMESTAMP,
    update_by   VARCHAR(64 CHAR) DEFAULT '',
    update_time TIMESTAMP,
    tenant_id   BIGINT           DEFAULT 0 NOT NULL,
    PRIMARY KEY (dept_id)
)
;
COMMENT ON COLUMN sys_dept.dept_id IS '部门id';
COMMENT ON COLUMN sys_dept.parent_id IS '父部门id';
COMMENT ON COLUMN sys_dept.ancestors IS '祖级列表';
COMMENT ON COLUMN sys_dept.dept_name IS '部门名称';
COMMENT ON COLUMN sys_dept.order_num IS '显示顺序';
COMMENT ON COLUMN sys_dept.del_flag IS '删除标志（0代表存在 2代表删除）';
COMMENT ON COLUMN sys_dept.create_by IS '创建者';
COMMENT ON COLUMN sys_dept.create_time IS '创建时间';
COMMENT ON COLUMN sys_dept.update_by IS '更新者';
COMMENT ON COLUMN sys_dept.update_time IS '更新时间';
COMMENT ON COLUMN sys_dept.tenant_id IS '租户编号';
COMMENT ON TABLE sys_dept IS '部门表';

-- ----------------------------
-- Records of sys_dept
-- ----------------------------
SET IDENTITY_INSERT sys_dept ON;
INSERT INTO sys_dept (dept_id, parent_id, ancestors, dept_name, order_num, del_flag, create_by, create_time, update_by, update_time,
                      tenant_id)
VALUES (100, 0, '0', '内置部门', 0, '0', 'admin', TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, 1);
SET IDENTITY_INSERT sys_dept OFF;

-- ----------------------------
-- Table structure for sys_dict_data
-- ----------------------------
DROP TABLE IF EXISTS sys_dict_data;
CREATE TABLE sys_dict_data
(
    dict_code   BIGINT IDENTITY(100, 1) NOT NULL,
    dict_sort   INT               DEFAULT 0,
    dict_label  VARCHAR(100 CHAR) DEFAULT '',
    dict_value  VARCHAR(100 CHAR) DEFAULT '',
    dict_type   VARCHAR(100 CHAR) DEFAULT '',
    css_class   VARCHAR(100 CHAR),
    list_class  VARCHAR(100 CHAR),
    is_default  CHAR(1 CHAR)      DEFAULT 'N',
    status      CHAR(1 CHAR)      DEFAULT '0',
    create_by   VARCHAR(64 CHAR)  DEFAULT '',
    create_time TIMESTAMP,
    update_by   VARCHAR(64 CHAR)  DEFAULT '',
    update_time TIMESTAMP,
    remark      VARCHAR(500 CHAR),
    PRIMARY KEY (dict_code)
)
;
COMMENT ON COLUMN sys_dict_data.dict_code IS '字典编码';
COMMENT ON COLUMN sys_dict_data.dict_sort IS '字典排序';
COMMENT ON COLUMN sys_dict_data.dict_label IS '字典标签';
COMMENT ON COLUMN sys_dict_data.dict_value IS '字典键值';
COMMENT ON COLUMN sys_dict_data.dict_type IS '字典类型';
COMMENT ON COLUMN sys_dict_data.css_class IS '样式属性（其他样式扩展）';
COMMENT ON COLUMN sys_dict_data.list_class IS '表格回显样式';
COMMENT ON COLUMN sys_dict_data.is_default IS '是否默认（Y是 N否）';
COMMENT ON COLUMN sys_dict_data.status IS '状态（0正常 1停用）';
COMMENT ON COLUMN sys_dict_data.create_by IS '创建者';
COMMENT ON COLUMN sys_dict_data.create_time IS '创建时间';
COMMENT ON COLUMN sys_dict_data.update_by IS '更新者';
COMMENT ON COLUMN sys_dict_data.update_time IS '更新时间';
COMMENT ON COLUMN sys_dict_data.remark IS '备注';
COMMENT ON TABLE sys_dict_data IS '字典数据表';

-- ----------------------------
-- Records of sys_dict_data
-- ----------------------------
SET IDENTITY_INSERT sys_dict_data ON;
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by,
                           create_time, update_by, update_time, remark)
VALUES (1, 1, '男', '0', 'sys_user_sex', '', '', 'Y', '0', 'admin', TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '',
        NULL, '性别男');
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by,
                           create_time, update_by, update_time, remark)
VALUES (2, 2, '女', '1', 'sys_user_sex', '', '', 'N', '0', 'admin', TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '',
        NULL, '性别女');
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by,
                           create_time, update_by, update_time, remark)
VALUES (3, 1, '显示', '0', 'sys_show_hide', '', 'primary', 'Y', '0', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '显示菜单');
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by,
                           create_time, update_by, update_time, remark)
VALUES (4, 2, '隐藏', '1', 'sys_show_hide', '', 'danger', 'N', '0', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '隐藏菜单');
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by,
                           create_time, update_by, update_time, remark)
VALUES (5, 1, '正常', '0', 'sys_normal_disable', '', 'primary', 'Y', '0', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '正常状态');
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by,
                           create_time, update_by, update_time, remark)
VALUES (6, 2, '停用', '1', 'sys_normal_disable', '', 'danger', 'N', '0', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '停用状态');
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by,
                           create_time, update_by, update_time, remark)
VALUES (7, 1, '正常', '0', 'sys_job_status', '', 'primary', 'Y', '0', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '正常状态');
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by,
                           create_time, update_by, update_time, remark)
VALUES (8, 2, '暂停', '1', 'sys_job_status', '', 'danger', 'N', '0', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '停用状态');
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by,
                           create_time, update_by, update_time, remark)
VALUES (9, 1, '默认', 'DEFAULT', 'sys_job_group', '', '', 'Y', '0', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '默认分组');
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by,
                           create_time, update_by, update_time, remark)
VALUES (10, 2, '系统', 'SYSTEM', 'sys_job_group', '', '', 'N', '0', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '系统分组');
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by,
                           create_time, update_by, update_time, remark)
VALUES (11, 1, '是', 'Y', 'sys_yes_no', '', 'primary', 'Y', '0', 'admin', TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'),
        '', NULL, '系统默认是');
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by,
                           create_time, update_by, update_time, remark)
VALUES (12, 2, '否', 'N', 'sys_yes_no', '', 'danger', 'N', '0', 'admin', TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'),
        '', NULL, '系统默认否');
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by,
                           create_time, update_by, update_time, remark)
VALUES (13, 1, '通知', '1', 'sys_notice_type', '', 'warning', 'Y', '0', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '通知');
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by,
                           create_time, update_by, update_time, remark)
VALUES (14, 2, '公告', '2', 'sys_notice_type', '', 'success', 'N', '0', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '公告');
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by,
                           create_time, update_by, update_time, remark)
VALUES (15, 1, '正常', '0', 'sys_notice_status', '', 'primary', 'Y', '0', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '正常状态');
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by,
                           create_time, update_by, update_time, remark)
VALUES (16, 2, '关闭', '1', 'sys_notice_status', '', 'danger', 'N', '0', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '关闭状态');
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by,
                           create_time, update_by, update_time, remark)
VALUES (17, 99, '其他', '0', 'sys_oper_type', '', 'info', 'N', '0', 'admin',
        TO_TIMESTAMP('2022-08-15 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '其他操作');
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by,
                           create_time, update_by, update_time, remark)
VALUES (18, 1, '新增', '1', 'sys_oper_type', '', 'info', 'N', '0', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '新增操作');
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by,
                           create_time, update_by, update_time, remark)
VALUES (19, 2, '修改', '2', 'sys_oper_type', '', 'info', 'N', '0', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '修改操作');
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by,
                           create_time, update_by, update_time, remark)
VALUES (20, 3, '删除', '3', 'sys_oper_type', '', 'danger', 'N', '0', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '删除操作');
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by,
                           create_time, update_by, update_time, remark)
VALUES (21, 4, '授权', '4', 'sys_oper_type', '', 'primary', 'N', '0', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '授权操作');
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by,
                           create_time, update_by, update_time, remark)
VALUES (22, 5, '导出', '5', 'sys_oper_type', '', 'warning', 'N', '0', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '导出操作');
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by,
                           create_time, update_by, update_time, remark)
VALUES (23, 6, '导入', '6', 'sys_oper_type', '', 'warning', 'N', '0', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '导入操作');
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by,
                           create_time, update_by, update_time, remark)
VALUES (24, 7, '强退', '7', 'sys_oper_type', '', 'danger', 'N', '0', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '强退操作');
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by,
                           create_time, update_by, update_time, remark)
VALUES (25, 8, '生成代码', '8', 'sys_oper_type', '', 'warning', 'N', '0', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '生成操作');
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by,
                           create_time, update_by, update_time, remark)
VALUES (26, 9, '清空数据', '9', 'sys_oper_type', '', 'danger', 'N', '0', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '清空操作');
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by,
                           create_time, update_by, update_time, remark)
VALUES (27, 1, '成功', '0', 'sys_common_status', '', 'primary', 'N', '0', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '正常状态');
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by,
                           create_time, update_by, update_time, remark)
VALUES (28, 2, '失败', '1', 'sys_common_status', '', 'danger', 'N', '0', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '停用状态');
SET IDENTITY_INSERT sys_dict_data OFF;

-- ----------------------------
-- Table structure for sys_dict_type
-- ----------------------------
DROP TABLE IF EXISTS sys_dict_type;
CREATE TABLE sys_dict_type
(
    dict_id     BIGINT IDENTITY(100, 1) NOT NULL,
    dict_name   VARCHAR(100 CHAR) DEFAULT '',
    dict_type   VARCHAR(100 CHAR) DEFAULT '',
    status      CHAR(1 CHAR)      DEFAULT '0',
    create_by   VARCHAR(64 CHAR)  DEFAULT '',
    create_time TIMESTAMP,
    update_by   VARCHAR(64 CHAR)  DEFAULT '',
    update_time TIMESTAMP,
    remark      VARCHAR(500 CHAR),
    PRIMARY KEY (dict_id)
)
;
COMMENT ON COLUMN sys_dict_type.dict_id IS '字典主键';
COMMENT ON COLUMN sys_dict_type.dict_name IS '字典名称';
COMMENT ON COLUMN sys_dict_type.dict_type IS '字典类型';
COMMENT ON COLUMN sys_dict_type.status IS '状态（0正常 1停用）';
COMMENT ON COLUMN sys_dict_type.create_by IS '创建者';
COMMENT ON COLUMN sys_dict_type.create_time IS '创建时间';
COMMENT ON COLUMN sys_dict_type.update_by IS '更新者';
COMMENT ON COLUMN sys_dict_type.update_time IS '更新时间';
COMMENT ON COLUMN sys_dict_type.remark IS '备注';
COMMENT ON TABLE sys_dict_type IS '字典类型表';

-- ----------------------------
-- Records of sys_dict_type
-- ----------------------------
SET IDENTITY_INSERT sys_dict_type ON;
INSERT INTO sys_dict_type (dict_id, dict_name, dict_type, status, create_by, create_time, update_by, update_time, remark)
VALUES (1, '用户性别', 'sys_user_sex', '0', 'admin', TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL,
        '用户性别列表');
INSERT INTO sys_dict_type (dict_id, dict_name, dict_type, status, create_by, create_time, update_by, update_time, remark)
VALUES (2, '菜单状态', 'sys_show_hide', '0', 'admin', TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL,
        '菜单状态列表');
INSERT INTO sys_dict_type (dict_id, dict_name, dict_type, status, create_by, create_time, update_by, update_time, remark)
VALUES (3, '系统开关', 'sys_normal_disable', '0', 'admin', TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL,
        '系统开关列表');
INSERT INTO sys_dict_type (dict_id, dict_name, dict_type, status, create_by, create_time, update_by, update_time, remark)
VALUES (4, '任务状态', 'sys_job_status', '0', 'admin', TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL,
        '任务状态列表');
INSERT INTO sys_dict_type (dict_id, dict_name, dict_type, status, create_by, create_time, update_by, update_time, remark)
VALUES (5, '任务分组', 'sys_job_group', '0', 'admin', TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL,
        '任务分组列表');
INSERT INTO sys_dict_type (dict_id, dict_name, dict_type, status, create_by, create_time, update_by, update_time, remark)
VALUES (6, '系统是否', 'sys_yes_no', '0', 'admin', TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL,
        '系统是否列表');
INSERT INTO sys_dict_type (dict_id, dict_name, dict_type, status, create_by, create_time, update_by, update_time, remark)
VALUES (7, '通知类型', 'sys_notice_type', '0', 'admin', TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL,
        '通知类型列表');
INSERT INTO sys_dict_type (dict_id, dict_name, dict_type, status, create_by, create_time, update_by, update_time, remark)
VALUES (8, '通知状态', 'sys_notice_status', '0', 'admin', TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL,
        '通知状态列表');
INSERT INTO sys_dict_type (dict_id, dict_name, dict_type, status, create_by, create_time, update_by, update_time, remark)
VALUES (9, '操作类型', 'sys_oper_type', '0', 'admin', TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL,
        '操作类型列表');
INSERT INTO sys_dict_type (dict_id, dict_name, dict_type, status, create_by, create_time, update_by, update_time, remark)
VALUES (10, '系统状态', 'sys_common_status', '0', 'admin', TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL,
        '登录状态列表');
SET IDENTITY_INSERT sys_dict_type OFF;

-- ----------------------------
-- Table structure for sys_heart_beat
-- ----------------------------
DROP TABLE IF EXISTS sys_heart_beat;
CREATE TABLE sys_heart_beat
(
    heart_beat_id      BIGINT IDENTITY(1, 1) NOT NULL,
    project_path       VARCHAR(255 CHAR) NOT NULL,
    server_ip          VARCHAR(255 CHAR) NOT NULL,
    process_no         VARCHAR(32 CHAR)  NOT NULL,
    process_start_time TIMESTAMP         NOT NULL,
    heart_beat_time    TIMESTAMP         NOT NULL,
    PRIMARY KEY (heart_beat_id)
)
;
COMMENT ON COLUMN sys_heart_beat.heart_beat_id IS '心跳id';
COMMENT ON COLUMN sys_heart_beat.project_path IS '项目路径';
COMMENT ON COLUMN sys_heart_beat.server_ip IS '服务器ip';
COMMENT ON COLUMN sys_heart_beat.process_no IS '进程号';
COMMENT ON COLUMN sys_heart_beat.process_start_time IS '进程开始时间';
COMMENT ON COLUMN sys_heart_beat.heart_beat_time IS '心跳时间';
COMMENT ON TABLE sys_heart_beat IS '系统心跳表';

-- ----------------------------
-- Records of sys_heart_beat
-- ----------------------------

-- ----------------------------
-- Table structure for sys_job
-- ----------------------------
DROP TABLE IF EXISTS sys_job;
CREATE TABLE sys_job
(
    job_id          BIGINT IDENTITY(1, 1) NOT NULL,
    job_name        VARCHAR(64 CHAR)  DEFAULT ''        NOT NULL,
    job_group       VARCHAR(64 CHAR)  DEFAULT 'DEFAULT' NOT NULL,
    invoke_target   VARCHAR(500 CHAR)                   NOT NULL,
    cron_expression VARCHAR(255 CHAR) DEFAULT '',
    misfire_policy  VARCHAR(20 CHAR)  DEFAULT '3',
    concurrent      CHAR(1 CHAR)      DEFAULT '1',
    status          CHAR(1 CHAR)      DEFAULT '0',
    create_by       VARCHAR(64 CHAR)  DEFAULT '',
    create_time     TIMESTAMP,
    update_by       VARCHAR(64 CHAR)  DEFAULT '',
    update_time     TIMESTAMP,
    remark          VARCHAR(500 CHAR) DEFAULT '',
    tenant_id       BIGINT            DEFAULT 0         NOT NULL,
    PRIMARY KEY (job_id, job_name, job_group)
)
;
COMMENT ON COLUMN sys_job.job_id IS '任务ID';
COMMENT ON COLUMN sys_job.job_name IS '任务名称';
COMMENT ON COLUMN sys_job.job_group IS '任务组名';
COMMENT ON COLUMN sys_job.invoke_target IS '调用目标字符串';
COMMENT ON COLUMN sys_job.cron_expression IS 'cron执行表达式';
COMMENT ON COLUMN sys_job.misfire_policy IS '计划执行错误策略（1立即执行 2执行一次 3放弃执行）';
COMMENT ON COLUMN sys_job.concurrent IS '是否并发执行（0允许 1禁止）';
COMMENT ON COLUMN sys_job.status IS '状态（0正常 1暂停）';
COMMENT ON COLUMN sys_job.create_by IS '创建者';
COMMENT ON COLUMN sys_job.create_time IS '创建时间';
COMMENT ON COLUMN sys_job.update_by IS '更新者';
COMMENT ON COLUMN sys_job.update_time IS '更新时间';
COMMENT ON COLUMN sys_job.remark IS '备注信息';
COMMENT ON COLUMN sys_job.tenant_id IS '租户编号';
COMMENT ON TABLE sys_job IS '定时任务调度表';

-- ----------------------------
-- Records of sys_job
-- ----------------------------

-- ----------------------------
-- Table structure for sys_job_log
-- ----------------------------
DROP TABLE IF EXISTS sys_job_log;
CREATE TABLE sys_job_log
(
    job_log_id     BIGINT IDENTITY(1, 1) NOT NULL,
    job_name       VARCHAR(64 CHAR)             NOT NULL,
    job_group      VARCHAR(64 CHAR)             NOT NULL,
    invoke_target  VARCHAR(500 CHAR)            NOT NULL,
    job_message    VARCHAR(500 CHAR),
    status         CHAR(1 CHAR)       DEFAULT '0',
    exception_info VARCHAR(2000 CHAR) DEFAULT '',
    create_time    TIMESTAMP,
    tenant_id      BIGINT             DEFAULT 0 NOT NULL,
    PRIMARY KEY (job_log_id)
)
;
COMMENT ON COLUMN sys_job_log.job_log_id IS '任务日志ID';
COMMENT ON COLUMN sys_job_log.job_name IS '任务名称';
COMMENT ON COLUMN sys_job_log.job_group IS '任务组名';
COMMENT ON COLUMN sys_job_log.invoke_target IS '调用目标字符串';
COMMENT ON COLUMN sys_job_log.job_message IS '日志信息';
COMMENT ON COLUMN sys_job_log.status IS '执行状态（0正常 1失败）';
COMMENT ON COLUMN sys_job_log.exception_info IS '异常信息';
COMMENT ON COLUMN sys_job_log.create_time IS '创建时间';
COMMENT ON COLUMN sys_job_log.tenant_id IS '租户编号';
COMMENT ON TABLE sys_job_log IS '定时任务调度日志表';

-- ----------------------------
-- Records of sys_job_log
-- ----------------------------

-- ----------------------------
-- Table structure for sys_logininfor
-- ----------------------------
DROP TABLE IF EXISTS sys_logininfor;
CREATE TABLE sys_logininfor
(
    info_id    BIGINT IDENTITY(1, 1) NOT NULL,
    user_name  VARCHAR(50 CHAR)  DEFAULT '',
    ipaddr     VARCHAR(128 CHAR) DEFAULT '',
    browser    VARCHAR(50 CHAR)  DEFAULT '',
    os         VARCHAR(50 CHAR)  DEFAULT '',
    status     CHAR(1 CHAR)      DEFAULT '0',
    msg        VARCHAR(255 CHAR) DEFAULT '',
    login_time TIMESTAMP,
    tenant_id  BIGINT            DEFAULT 0 NOT NULL,
    PRIMARY KEY (info_id)
)
;
COMMENT ON COLUMN sys_logininfor.info_id IS '访问ID';
COMMENT ON COLUMN sys_logininfor.user_name IS '用户账号';
COMMENT ON COLUMN sys_logininfor.ipaddr IS '登录IP地址';
COMMENT ON COLUMN sys_logininfor.browser IS '浏览器类型';
COMMENT ON COLUMN sys_logininfor.os IS '操作系统';
COMMENT ON COLUMN sys_logininfor.status IS '登录状态（0成功 1失败）';
COMMENT ON COLUMN sys_logininfor.msg IS '提示消息';
COMMENT ON COLUMN sys_logininfor.login_time IS '访问时间';
COMMENT ON COLUMN sys_logininfor.tenant_id IS '租户编号';
COMMENT ON TABLE sys_logininfor IS '系统访问记录';

-- ----------------------------
-- Records of sys_logininfor
-- ----------------------------

-- ----------------------------
-- Table structure for sys_menu
-- ----------------------------
DROP TABLE IF EXISTS sys_menu;
CREATE TABLE sys_menu
(
    menu_id      BIGINT IDENTITY(2000, 1) NOT NULL,
    menu_name    VARCHAR(50 CHAR) NOT NULL,
    parent_id    BIGINT            DEFAULT 0,
    order_num    INT               DEFAULT 0,
    path         VARCHAR(200 CHAR) DEFAULT '',
    component    VARCHAR(255 CHAR),
    query_string VARCHAR(255 CHAR),
    is_frame     INT               DEFAULT 1,
    is_cache     INT               DEFAULT 0,
    menu_type    CHAR(1 CHAR)      DEFAULT '',
    visible      CHAR(1 CHAR)      DEFAULT '0',
    status       CHAR(1 CHAR)      DEFAULT '0',
    perms        VARCHAR(100 CHAR),
    icon         VARCHAR(100 CHAR) DEFAULT '#',
    create_by    VARCHAR(64 CHAR)  DEFAULT '',
    create_time  TIMESTAMP,
    update_by    VARCHAR(64 CHAR)  DEFAULT '',
    update_time  TIMESTAMP,
    remark       VARCHAR(500 CHAR) DEFAULT '',
    open_type    INT               DEFAULT 0,
    PRIMARY KEY (menu_id)
)
;
COMMENT ON COLUMN sys_menu.menu_id IS '菜单ID';
COMMENT ON COLUMN sys_menu.menu_name IS '菜单名称';
COMMENT ON COLUMN sys_menu.parent_id IS '父菜单ID';
COMMENT ON COLUMN sys_menu.order_num IS '显示顺序';
COMMENT ON COLUMN sys_menu.path IS '路由地址';
COMMENT ON COLUMN sys_menu.component IS '组件路径';
COMMENT ON COLUMN sys_menu.query_string IS '路由参数';
COMMENT ON COLUMN sys_menu.is_frame IS '是否为外链（0是 1否）';
COMMENT ON COLUMN sys_menu.is_cache IS '是否缓存（0缓存 1不缓存）';
COMMENT ON COLUMN sys_menu.menu_type IS '菜单类型（M目录 C菜单 F按钮）';
COMMENT ON COLUMN sys_menu.visible IS '菜单状态（0显示 1隐藏）';
COMMENT ON COLUMN sys_menu.status IS '菜单状态（0正常 1停用）';
COMMENT ON COLUMN sys_menu.perms IS '权限标识';
COMMENT ON COLUMN sys_menu.icon IS '菜单图标';
COMMENT ON COLUMN sys_menu.create_by IS '创建者';
COMMENT ON COLUMN sys_menu.create_time IS '创建时间';
COMMENT ON COLUMN sys_menu.update_by IS '更新者';
COMMENT ON COLUMN sys_menu.update_time IS '更新时间';
COMMENT ON COLUMN sys_menu.remark IS '备注';
COMMENT ON COLUMN sys_menu.open_type IS '打开方式（0新页面 1当前页面 2内嵌）';
COMMENT ON TABLE sys_menu IS '菜单权限表';

-- ----------------------------
-- Records of sys_menu
-- ----------------------------
SET IDENTITY_INSERT sys_menu ON;
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1, '监控管理', 0, 1, 'monitor', NULL, '', 1, 0, 'M', '0', '0', '', 'monitor', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '监控管理目录', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (2, '日志管理', 0, 2, 'log', NULL, '', 1, 0, 'M', '0', '0', '', 'log', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '日志管理目录', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (3, '安全管理', 0, 3, 'security', NULL, '', 1, 0, 'M', '0', '0', '', 'safety-certificate', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '安全管理目录', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (4, '计划任务', 0, 4, 'schedule', NULL, '', 1, 0, 'M', '0', '0', '', 'job', 'admin',
        TO_TIMESTAMP('2022-10-11 14:20:47', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '定时任务目录', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (5, '消息中心', 0, 5, 'message', NULL, '', 1, 0, 'M', '0', '0', '', 'bell', 'admin',
        TO_TIMESTAMP('2022-10-12 08:56:41', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '消息中心目录', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (6, '开发扩展', 0, 6, 'dev', NULL, '', 1, 0, 'M', '0', '0', '', 'tool', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '开发扩展目录', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (7, '系统配置', 0, 7, 'config', NULL, '', 1, 0, 'M', '0', '0', '', 'setting', 'admin',
        TO_TIMESTAMP('2022-10-11 18:33:09', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '系统设置目录', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (100, '在线用户', 1, 1, 'online', 'monitor/online/index', '', 1, 1, 'C', '0', '0', 'monitor:online:list', 'online', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '在线用户菜单', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (101, '服务器监控', 1, 2, 'server', 'monitor/server/index', '', 1, 1, 'C', '0', '0', 'monitor:server:list', 'server', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '服务器监控菜单', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (102, '登录日志', 2, 1, 'logininfor', 'system/logininfor/index', '', 1, 1, 'C', '0', '0', 'system:logininfor:list', 'logininfor',
        'admin', TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '登录日志菜单', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (103, '操作日志', 2, 2, 'operlog', 'system/operlog/index', '', 1, 1, 'C', '0', '0', 'system:operlog:list', 'form', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '操作日志菜单', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (104, '用户管理', 3, 2, 'user', 'system/user/index', '', 1, 0, 'C', '0', '0', 'system:user:list', 'user', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '用户管理菜单', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (105, '角色管理', 3, 4, 'role', 'system/role/index', '', 1, 0, 'C', '0', '0', 'system:role:list', 'peoples', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '角色管理菜单', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (106, '菜单管理', 3, 5, 'menu', 'system/menu/index', '', 1, 0, 'C', '0', '0', 'system:menu:list', 'treeTable', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '菜单管理菜单', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (107, '部门管理', 3, 6, 'dept', 'system/dept/index', '', 1, 0, 'C', '0', '0', 'system:dept:list', 'tree', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '部门管理菜单', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (108, '岗位管理', 3, 7, 'post', 'system/post/index', '', 1, 0, 'C', '0', '0', 'system:post:list', 'post', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '岗位管理菜单', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (109, '定时任务', 4, 1, 'job', 'monitor/job/index', '', 1, 0, 'C', '0', '0', 'monitor:job:list', 'job', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '定时任务菜单', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (110, '通知公告', 5, 1, 'notice', 'system/notice/index', '', 1, 1, 'C', '0', '0', 'system:notice:list', 'message', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '通知公告菜单', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (111, '接口文档', 6, 1, 'swagger', 'tool/swagger/index', '', 1, 0, 'C', '0', '0', 'tool:swagger:list', 'swagger', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '系统接口菜单', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (112, '数据字典', 6, 2, 'dict', 'system/dict/index', '', 1, 0, 'C', '0', '0', 'system:dict:list', 'dict', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '字典管理菜单', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (113, '代码生成', 6, 3, 'gen', 'tool/gen/index', '', 1, 0, 'C', '0', '0', 'tool:gen:list', 'code', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '代码生成菜单', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (114, '微应用路由配置', 6, 4, 'microApp', 'system/microApp/index', '', 1, 0, 'C', '0', '0', 'system:microApp:list',
        'deployment-unit', 'admin', TO_TIMESTAMP('2022-09-26 13:54:31', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '微应用路由配置菜单', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (115, '安全配置', 3, 1, 'securityConfig', 'security/config/index', NULL, 1, 0, 'C', '0', '0', 'system:config:query', 'validCode',
        'admin', TO_TIMESTAMP('2022-10-14 17:51:53', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '安全配置菜单', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (116, '基本配置', 7, 1, 'base', 'config/base/index', NULL, 1, 0, 'C', '0', '0', 'system:config:query', 'profile', 'admin',
        TO_TIMESTAMP('2022-10-15 15:45:11', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '基本配置菜单', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (117, '第三方登录配置', 3, 8, 'oauth', 'security/authConfig/index', NULL, 1, 0, 'C', '0', '0', 'system:authConfig:list',
        'security-scan', 'admin', TO_TIMESTAMP('2022-10-21 16:11:18', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '第三方登录配置菜单', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (118, 'CAS登录配置', 3, 9, 'cas', 'security/casConfig/index', NULL, 1, 0, 'C', '0', '0', 'system:config:query', 'cas', 'admin',
        TO_TIMESTAMP('2022-10-27 14:55:00', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, 'CAS登录配置菜单', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (119, '主题配置', 7, 2, 'theme', 'config/theme/index', NULL, 1, 0, 'C', '0', '0', '', 'skin', 'admin',
        TO_TIMESTAMP('2022-10-31 11:39:51', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '主题配置菜单', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (120, 'LDAP登录配置', 3, 10, 'ldap', 'security/ldapConfig/index', NULL, 1, 0, 'C', '0', '0', 'system:config:query', 'ldap', 'admin',
        TO_TIMESTAMP('2022-11-03 14:55:44', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, 'LDAP登录配置菜单', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (121, '系统日志', 2, 3, 'systemlog', 'log/systemlog/index', NULL, 1, 1, 'C', '0', '0', 'system:systemlog:list', 'edit', 'admin',
        TO_TIMESTAMP('2022-11-23 11:07:53', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '系统日志菜单', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (122, '服务访问日志', 2, 4, 'assesslog', 'log/assesslog/index', NULL, 1, 1, 'C', '0', '0', 'system:assesslog:list', 'file-text',
        'admin', TO_TIMESTAMP('2022-11-28 17:23:54', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '服务访问日志菜单', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (123, '日志配置', 2, 5, 'logConfig', 'log/config/index', NULL, 1, 0, 'C', '0', '0', 'system:config:query', 'file-done', 'admin',
        TO_TIMESTAMP('2022-11-30 11:45:39', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '日志配置菜单', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (124, '服务器性能监控', 1, 3, 'performance', 'monitor/performance/index', NULL, 1, 1, 'C', '0', '0',
        'monitor:serverPerformance:list', 'fund', 'admin', TO_TIMESTAMP('2022-12-06 10:54:54', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL,
        '服务器性能监控菜单', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (125, '用户组管理', 3, 3, 'usergroup', 'system/usergroup/index', NULL, 1, 0, 'C', '0', '0', 'system:usergroup:list', 'team', 'admin',
        TO_TIMESTAMP('2022-12-23 16:32:49', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '用户组管理菜单', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (126, '文件管理', 0, 3, 'file', 'file/storage/index', '', 1, 0, 'C', '0', '0', 'file:storage:list', 'copy', 'admin',
        TO_TIMESTAMP('2023-09-21 10:15:33', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '文件管理菜单', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (127, '租户套餐', 3, 1, 'tenantPackage', 'system/tenantPackage/index', '', 1, 0, 'C', '0', '0', 'system:tenantPackage:list',
        'shopping-cart', 'admin', TO_TIMESTAMP('2023-10-26 13:37:00', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '租户套餐菜单', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (128, '租户管理', 3, 1, 'tenant', 'system/tenant/index', '', 1, 0, 'C', '0', '0', 'system:tenant:list', 'cluster', 'admin',
        TO_TIMESTAMP('2023-10-26 13:37:18', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '租户管理菜单', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (129, '监控配置', 1, 4, 'monitorConfig', 'monitor/config/index', '', 1, 0, 'C', '0', '0', 'system:config:query', 'robot', 'admin',
        TO_TIMESTAMP('2022-10-14 17:51:53', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '监控配置菜单', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (130, '心跳监控', 1, 4, 'heartBeat', 'monitor/heartBeat/index', '', 1, 0, 'C', '0', '0', 'monitor:heartBeat:list', 'heart', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '系统心跳菜单', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1000, '在线查询', 100, 1, '', '', '', 1, 0, 'F', '0', '0', 'monitor:online:query', '#', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1001, '批量强退', 100, 2, '', '', '', 1, 0, 'F', '0', '0', 'monitor:online:batchLogout', '#', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1002, '单条强退', 100, 3, '', '', '', 1, 0, 'F', '0', '0', 'monitor:online:forceLogout', '#', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1003, '登录查询', 102, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:logininfor:query', '#', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1004, '登录删除', 102, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:logininfor:remove', '#', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1005, '日志导出', 102, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:logininfor:export', '#', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1006, '账号解锁', 102, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:logininfor:unlock', '#', 'admin',
        TO_TIMESTAMP('2022-08-15 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1007, '操作查询', 103, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:operlog:query', '#', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1008, '操作删除', 103, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:operlog:remove', '#', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1009, '日志导出', 103, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:operlog:export', '#', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1010, '用户查询', 104, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:user:query', '#', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1011, '用户新增', 104, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:user:add', '#', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1012, '用户修改', 104, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:user:edit', '#', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1013, '用户删除', 104, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:user:remove', '#', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1014, '用户导出', 104, 5, '', '', '', 1, 0, 'F', '0', '0', 'system:user:export', '#', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1015, '用户导入', 104, 6, '', '', '', 1, 0, 'F', '0', '0', 'system:user:import', '#', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1016, '重置密码', 104, 7, '', '', '', 1, 0, 'F', '0', '0', 'system:user:resetPwd', '#', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1017, '角色查询', 105, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:role:query', '#', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1018, '角色新增', 105, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:role:add', '#', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1019, '角色修改', 105, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:role:edit', '#', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1020, '角色删除', 105, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:role:remove', '#', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1021, '角色导出', 105, 5, '', '', '', 1, 0, 'F', '0', '0', 'system:role:export', '#', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1022, '菜单查询', 106, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:menu:query', '#', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1023, '菜单新增', 106, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:menu:add', '#', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1024, '菜单修改', 106, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:menu:edit', '#', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1025, '菜单删除', 106, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:menu:remove', '#', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1026, '部门查询', 107, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:dept:query', '#', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1027, '部门新增', 107, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:dept:add', '#', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1028, '部门修改', 107, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:dept:edit', '#', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1029, '部门删除', 107, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:dept:remove', '#', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1030, '岗位导出', 108, 5, '', '', '', 1, 0, 'F', '0', '0', 'system:post:export', '#', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1031, '岗位查询', 108, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:post:query', '#', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1032, '岗位新增', 108, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:post:add', '#', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1033, '岗位修改', 108, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:post:edit', '#', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1034, '岗位删除', 108, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:post:remove', '#', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1035, '任务查询', 109, 1, '', '', '', 1, 0, 'F', '0', '0', 'monitor:job:query', '#', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1036, '任务新增', 109, 2, '', '', '', 1, 0, 'F', '0', '0', 'monitor:job:add', '#', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1037, '任务修改', 109, 3, '', '', '', 1, 0, 'F', '0', '0', 'monitor:job:edit', '#', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1038, '任务删除', 109, 4, '', '', '', 1, 0, 'F', '0', '0', 'monitor:job:remove', '#', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1039, '状态修改', 109, 5, '', '', '', 1, 0, 'F', '0', '0', 'monitor:job:changeStatus', '#', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1040, '任务导出', 109, 7, '', '', '', 1, 0, 'F', '0', '0', 'monitor:job:export', '#', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1041, '公告查询', 110, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:notice:query', '#', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1042, '公告新增', 110, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:notice:add', '#', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1043, '公告修改', 110, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:notice:edit', '#', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1044, '公告删除', 110, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:notice:remove', '#', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1045, '字典查询', 112, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:dict:query', '#', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1046, '字典新增', 112, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:dict:add', '#', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1047, '字典修改', 112, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:dict:edit', '#', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1048, '字典删除', 112, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:dict:remove', '#', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1049, '字典导出', 112, 5, '', '', '', 1, 0, 'F', '0', '0', 'system:dict:export', '#', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1050, '生成查询', 113, 1, '', '', '', 1, 0, 'F', '0', '0', 'tool:gen:query', '#', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1051, '生成修改', 113, 2, '', '', '', 1, 0, 'F', '0', '0', 'tool:gen:edit', '#', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1052, '生成删除', 113, 3, '', '', '', 1, 0, 'F', '0', '0', 'tool:gen:remove', '#', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1053, '导入代码', 113, 4, '', '', '', 1, 0, 'F', '0', '0', 'tool:gen:import', '#', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1054, '预览代码', 113, 5, '', '', '', 1, 0, 'F', '0', '0', 'tool:gen:preview', '#', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1055, '生成代码', 113, 6, '', '', '', 1, 0, 'F', '0', '0', 'tool:gen:code', '#', 'admin',
        TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1056, '微应用路由查询', 114, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:microApp:query', '#', 'admin',
        TO_TIMESTAMP('2022-09-26 13:54:31', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1057, '微应用路由新增', 114, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:microApp:add', '#', 'admin',
        TO_TIMESTAMP('2022-09-26 13:54:31', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1058, '微应用路由修改', 114, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:microApp:edit', '#', 'admin',
        TO_TIMESTAMP('2022-09-26 13:54:31', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1059, '微应用路由删除', 114, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:microApp:remove', '#', 'admin',
        TO_TIMESTAMP('2022-09-26 13:54:31', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1060, '微应用路由导出', 114, 5, '', '', '', 1, 0, 'F', '0', '0', 'system:microApp:export', '#', 'admin',
        TO_TIMESTAMP('2022-09-26 13:54:31', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1061, '配置修改', 115, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:config:edit', '#', 'admin',
        TO_TIMESTAMP('2022-10-14 17:54:02', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1062, '配置修改', 116, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:config:edit', '#', 'admin',
        TO_TIMESTAMP('2022-10-15 15:45:38', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1063, '第三方登录配置查询', 117, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:authConfig:query', '#', 'admin',
        TO_TIMESTAMP('2022-10-21 16:11:18', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1064, '第三方登录配置新增', 117, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:authConfig:add', '#', 'admin',
        TO_TIMESTAMP('2022-10-21 16:11:18', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1065, '第三方登录配置修改', 117, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:authConfig:edit', '#', 'admin',
        TO_TIMESTAMP('2022-10-21 16:11:18', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1066, '第三方登录配置删除', 117, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:authConfig:remove', '#', 'admin',
        TO_TIMESTAMP('2022-10-21 16:11:18', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1067, '第三方登录配置导出', 117, 5, '', '', '', 1, 0, 'F', '0', '0', 'system:authConfig:export', '#', 'admin',
        TO_TIMESTAMP('2022-10-21 16:11:18', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1068, '第三方登录角色配置查询', 117, 6, '', '', '', 1, 0, 'F', '0', '0', 'system:config:query', '#', 'admin',
        TO_TIMESTAMP('2022-11-03 14:07:26', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1069, '第三方登录角色配置修改', 117, 7, '', '', '', 1, 0, 'F', '0', '0', 'system:config:edit', '#', 'admin',
        TO_TIMESTAMP('2022-11-03 14:08:45', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1070, '配置修改', 118, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:config:edit', '#', 'admin',
        TO_TIMESTAMP('2022-10-27 14:55:41', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1071, '配置修改', 120, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:config:edit', '#', 'admin',
        TO_TIMESTAMP('2022-11-03 14:56:11', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1072, '日志导出', 121, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:systemlog:export', '#', 'admin',
        TO_TIMESTAMP('2022-11-23 14:52:25', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1073, '日志导出', 122, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:assesslog:export', '#', 'admin',
        TO_TIMESTAMP('2022-11-28 17:23:54', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1074, '配置修改', 123, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:config.edit', '#', 'admin',
        TO_TIMESTAMP('2022-11-30 15:10:47', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1075, '用户组查询', 125, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:usergroup:query', '#', 'admin',
        TO_TIMESTAMP('2022-12-23 16:32:50', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1076, '用户组新增', 125, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:usergroup:add', '#', 'admin',
        TO_TIMESTAMP('2022-12-23 16:32:50', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1077, '用户组修改', 125, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:usergroup:edit', '#', 'admin',
        TO_TIMESTAMP('2022-12-23 16:32:50', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1078, '用户组删除', 125, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:usergroup:remove', '#', 'admin',
        TO_TIMESTAMP('2022-12-23 16:32:50', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1079, '用户组导出', 125, 5, '', '', '', 1, 0, 'F', '0', '0', 'system:usergroup:export', '#', 'admin',
        TO_TIMESTAMP('2022-12-23 16:32:50', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1080, '文件存储查询', 126, 1, '', '', '', 1, 0, 'F', '0', '0', 'file:storage:query', '#', 'admin',
        TO_TIMESTAMP('2023-09-21 10:15:33', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1081, '文件存储新增', 126, 2, '', '', '', 1, 0, 'F', '0', '0', 'file:storage:add', '#', 'admin',
        TO_TIMESTAMP('2023-09-21 10:15:33', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1082, '文件存储修改', 126, 3, '', '', '', 1, 0, 'F', '0', '0', 'file:storage:edit', '#', 'admin',
        TO_TIMESTAMP('2023-09-21 10:15:33', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1083, '文件存储删除', 126, 4, '', '', '', 1, 0, 'F', '0', '0', 'file:storage:remove', '#', 'admin',
        TO_TIMESTAMP('2023-09-21 10:15:33', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1084, '文件存储导出', 126, 5, '', '', '', 1, 0, 'F', '0', '0', 'file:storage:export', '#', 'admin',
        TO_TIMESTAMP('2023-09-21 10:15:33', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1085, '租户套餐查询', 127, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:tenantPackage:query', '#', 'admin',
        TO_TIMESTAMP('2023-10-26 13:37:00', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1086, '租户套餐新增', 127, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:tenantPackage:add', '#', 'admin',
        TO_TIMESTAMP('2023-10-26 13:37:00', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1087, '租户套餐修改', 127, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:tenantPackage:edit', '#', 'admin',
        TO_TIMESTAMP('2023-10-26 13:37:00', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1088, '租户套餐删除', 127, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:tenantPackage:remove', '#', 'admin',
        TO_TIMESTAMP('2023-10-26 13:37:00', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1089, '租户套餐导出', 127, 5, '', '', '', 1, 0, 'F', '0', '0', 'system:tenantPackage:export', '#', 'admin',
        TO_TIMESTAMP('2023-10-26 13:37:00', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1090, '租户查询', 128, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:tenant:query', '#', 'admin',
        TO_TIMESTAMP('2023-10-26 13:37:18', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1091, '租户新增', 128, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:tenant:add', '#', 'admin',
        TO_TIMESTAMP('2023-10-26 13:37:18', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1092, '租户修改', 128, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:tenant:edit', '#', 'admin',
        TO_TIMESTAMP('2023-10-26 13:37:18', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1093, '租户删除', 128, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:tenant:remove', '#', 'admin',
        TO_TIMESTAMP('2023-10-26 13:37:18', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1094, '租户导出', 128, 5, '', '', '', 1, 0, 'F', '0', '0', 'system:tenant:export', '#', 'admin',
        TO_TIMESTAMP('2023-10-26 13:37:18', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query_string, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark, open_type)
VALUES (1095, '配置修改', 129, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:config.edit', '#', 'admin',
        TO_TIMESTAMP('2022-11-30 15:10:47', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '', 0);
SET IDENTITY_INSERT sys_menu OFF;

-- ----------------------------
-- Table structure for sys_micro_app
-- ----------------------------
DROP TABLE IF EXISTS sys_micro_app;
CREATE TABLE sys_micro_app
(
    micro_app_id BIGINT IDENTITY(1, 1) NOT NULL,
    name         VARCHAR(255 CHAR) NOT NULL,
    entry        VARCHAR(255 CHAR) NOT NULL,
    active_rule  VARCHAR(255 CHAR) NOT NULL,
    create_by    VARCHAR(64 CHAR) DEFAULT '',
    create_time  TIMESTAMP,
    update_by    VARCHAR(64 CHAR) DEFAULT '',
    update_time  TIMESTAMP,
    PRIMARY KEY (micro_app_id)
)
;
COMMENT ON COLUMN sys_micro_app.micro_app_id IS '微应用';
COMMENT ON COLUMN sys_micro_app.create_by IS '创建者';
COMMENT ON COLUMN sys_micro_app.create_time IS '创建时间';
COMMENT ON COLUMN sys_micro_app.update_by IS '更新者';
COMMENT ON COLUMN sys_micro_app.update_time IS '更新时间';
COMMENT ON TABLE sys_micro_app IS '微应用路由表';

-- ----------------------------
-- Records of sys_micro_app
-- ----------------------------

-- ----------------------------
-- Table structure for sys_notice
-- ----------------------------
DROP TABLE IF EXISTS sys_notice;
CREATE TABLE sys_notice
(
    notice_id      INT IDENTITY(1, 1) NOT NULL,
    notice_title   VARCHAR(50 CHAR)           NOT NULL,
    notice_type    CHAR(1 CHAR)               NOT NULL,
    notice_content BLOB,
    status         CHAR(1 CHAR)     DEFAULT '0',
    create_by      VARCHAR(64 CHAR) DEFAULT '',
    create_time    TIMESTAMP,
    update_by      VARCHAR(64 CHAR) DEFAULT '',
    update_time    TIMESTAMP,
    remark         VARCHAR(255 CHAR),
    tenant_id      BIGINT           DEFAULT 0 NOT NULL,
    PRIMARY KEY (notice_id)
)
;
COMMENT ON COLUMN sys_notice.notice_id IS '公告ID';
COMMENT ON COLUMN sys_notice.notice_title IS '公告标题';
COMMENT ON COLUMN sys_notice.notice_type IS '公告类型（1通知 2公告）';
COMMENT ON COLUMN sys_notice.notice_content IS '公告内容';
COMMENT ON COLUMN sys_notice.status IS '公告状态（0正常 1关闭）';
COMMENT ON COLUMN sys_notice.create_by IS '创建者';
COMMENT ON COLUMN sys_notice.create_time IS '创建时间';
COMMENT ON COLUMN sys_notice.update_by IS '更新者';
COMMENT ON COLUMN sys_notice.update_time IS '更新时间';
COMMENT ON COLUMN sys_notice.remark IS '备注';
COMMENT ON COLUMN sys_notice.tenant_id IS '租户编号';
COMMENT ON TABLE sys_notice IS '通知公告表';

-- ----------------------------
-- Records of sys_notice
-- ----------------------------

-- ----------------------------
-- Table structure for sys_oper_log
-- ----------------------------
DROP TABLE IF EXISTS sys_oper_log;
CREATE TABLE sys_oper_log
(
    oper_id        BIGINT IDENTITY(1, 1) NOT NULL,
    title          VARCHAR(50 CHAR)   DEFAULT '',
    business_type  INT                DEFAULT 0,
    method         VARCHAR(200 CHAR)  DEFAULT '',
    request_method VARCHAR(10 CHAR)   DEFAULT '',
    operator_type  INT                DEFAULT 0,
    oper_name      VARCHAR(50 CHAR)   DEFAULT '',
    dept_name      VARCHAR(50 CHAR)   DEFAULT '',
    oper_url       VARCHAR(255 CHAR)  DEFAULT '',
    oper_ip        VARCHAR(128 CHAR)  DEFAULT '',
    oper_param     VARCHAR(2000 CHAR) DEFAULT '',
    json_result    VARCHAR(2000 CHAR) DEFAULT '',
    status         INT                DEFAULT 0,
    error_msg      VARCHAR(2000 CHAR) DEFAULT '',
    oper_time      TIMESTAMP,
    cost_time      BIGINT             DEFAULT 0,
    tenant_id      BIGINT             DEFAULT 0 NOT NULL,
    PRIMARY KEY (oper_id)
)
;
COMMENT ON COLUMN sys_oper_log.oper_id IS '日志主键';
COMMENT ON COLUMN sys_oper_log.title IS '模块标题';
COMMENT ON COLUMN sys_oper_log.business_type IS '业务类型（0其它 1新增 2修改 3删除）';
COMMENT ON COLUMN sys_oper_log.method IS '方法名称';
COMMENT ON COLUMN sys_oper_log.request_method IS '请求方式';
COMMENT ON COLUMN sys_oper_log.operator_type IS '操作类别（0其它 1后台用户 2手机端用户）';
COMMENT ON COLUMN sys_oper_log.oper_name IS '操作人员';
COMMENT ON COLUMN sys_oper_log.dept_name IS '部门名称';
COMMENT ON COLUMN sys_oper_log.oper_url IS '请求URL';
COMMENT ON COLUMN sys_oper_log.oper_ip IS '主机地址';
COMMENT ON COLUMN sys_oper_log.oper_param IS '请求参数';
COMMENT ON COLUMN sys_oper_log.json_result IS '返回参数';
COMMENT ON COLUMN sys_oper_log.status IS '操作状态（0正常 1异常）';
COMMENT ON COLUMN sys_oper_log.error_msg IS '错误消息';
COMMENT ON COLUMN sys_oper_log.oper_time IS '操作时间';
COMMENT ON COLUMN sys_oper_log.cost_time IS '消耗时间';
COMMENT ON COLUMN sys_oper_log.tenant_id IS '租户编号';
COMMENT ON TABLE sys_oper_log IS '操作日志记录';

-- ----------------------------
-- Records of sys_oper_log
-- ----------------------------

-- ----------------------------
-- Table structure for sys_post
-- ----------------------------
DROP TABLE IF EXISTS sys_post;
CREATE TABLE sys_post
(
    post_id     BIGINT IDENTITY(1, 1) NOT NULL,
    post_code   VARCHAR(64 CHAR)           NOT NULL,
    post_name   VARCHAR(50 CHAR)           NOT NULL,
    post_sort   INT                        NOT NULL,
    create_by   VARCHAR(64 CHAR) DEFAULT '',
    create_time TIMESTAMP,
    update_by   VARCHAR(64 CHAR) DEFAULT '',
    update_time TIMESTAMP,
    remark      VARCHAR(500 CHAR),
    tenant_id   BIGINT           DEFAULT 0 NOT NULL,
    PRIMARY KEY (post_id)
)
;
COMMENT ON COLUMN sys_post.post_id IS '岗位ID';
COMMENT ON COLUMN sys_post.post_code IS '岗位编码';
COMMENT ON COLUMN sys_post.post_name IS '岗位名称';
COMMENT ON COLUMN sys_post.post_sort IS '显示顺序';
COMMENT ON COLUMN sys_post.create_by IS '创建者';
COMMENT ON COLUMN sys_post.create_time IS '创建时间';
COMMENT ON COLUMN sys_post.update_by IS '更新者';
COMMENT ON COLUMN sys_post.update_time IS '更新时间';
COMMENT ON COLUMN sys_post.remark IS '备注';
COMMENT ON COLUMN sys_post.tenant_id IS '租户编号';
COMMENT ON TABLE sys_post IS '岗位信息表';

-- ----------------------------
-- Records of sys_post
-- ----------------------------

-- ----------------------------
-- Table structure for sys_registered_user
-- ----------------------------
DROP TABLE IF EXISTS sys_registered_user;
CREATE TABLE sys_registered_user
(
    registered_user_id   BIGINT IDENTITY(1, 1) NOT NULL,
    registered_user_name VARCHAR(30 CHAR)           NOT NULL,
    registered_nick_name VARCHAR(30 CHAR)           NOT NULL,
    dept_id              BIGINT,
    registered_info      CLOB,
    check_status         SMALLINT         DEFAULT 0,
    check_user           VARCHAR(64 CHAR),
    check_info           CLOB,
    create_by            VARCHAR(64 CHAR) DEFAULT '',
    create_time          TIMESTAMP,
    update_by            VARCHAR(64 CHAR) DEFAULT '',
    update_time          TIMESTAMP,
    tenant_id            BIGINT           DEFAULT 0 NOT NULL,
    PRIMARY KEY (registered_user_id)
)
;
COMMENT ON COLUMN sys_registered_user.registered_user_id IS '注册用户ID';
COMMENT ON COLUMN sys_registered_user.registered_user_name IS '用户账号';
COMMENT ON COLUMN sys_registered_user.registered_nick_name IS '用户昵称';
COMMENT ON COLUMN sys_registered_user.dept_id IS '预加入部门ID';
COMMENT ON COLUMN sys_registered_user.registered_info IS '注册信息';
COMMENT ON COLUMN sys_registered_user.check_status IS '审核状态【0 审核中、1 审核通过、2 审核不通过】';
COMMENT ON COLUMN sys_registered_user.check_user IS '审核人';
COMMENT ON COLUMN sys_registered_user.check_info IS '审核信息';
COMMENT ON COLUMN sys_registered_user.create_by IS '创建者';
COMMENT ON COLUMN sys_registered_user.create_time IS '创建时间';
COMMENT ON COLUMN sys_registered_user.update_by IS '更新者';
COMMENT ON COLUMN sys_registered_user.update_time IS '更新时间';
COMMENT ON COLUMN sys_registered_user.tenant_id IS '租户编号';
COMMENT ON TABLE sys_registered_user IS '用户注册表';

-- ----------------------------
-- Records of sys_registered_user
-- ----------------------------

-- ----------------------------
-- Table structure for sys_role
-- ----------------------------
DROP TABLE IF EXISTS sys_role;
CREATE TABLE sys_role
(
    role_id             BIGINT IDENTITY(100, 1) NOT NULL,
    role_name           VARCHAR(30 CHAR)           NOT NULL,
    role_key            VARCHAR(100 CHAR)          NOT NULL,
    role_sort           INT                        NOT NULL,
    data_scope          CHAR(1 CHAR)     DEFAULT '1',
    menu_check_strictly TINYINT          DEFAULT 1,
    dept_check_strictly TINYINT          DEFAULT 1,
    is_sys              TINYINT          DEFAULT 0,
    del_flag            CHAR(1 CHAR)     DEFAULT '0',
    create_by           VARCHAR(64 CHAR) DEFAULT '',
    create_time         TIMESTAMP,
    update_by           VARCHAR(64 CHAR) DEFAULT '',
    update_time         TIMESTAMP,
    remark              VARCHAR(500 CHAR),
    tenant_id           BIGINT           DEFAULT 0 NOT NULL,
    PRIMARY KEY (role_id)
)
;
COMMENT ON COLUMN sys_role.role_id IS '角色ID';
COMMENT ON COLUMN sys_role.role_name IS '角色名称';
COMMENT ON COLUMN sys_role.role_key IS '角色权限字符串';
COMMENT ON COLUMN sys_role.role_sort IS '显示顺序';
COMMENT ON COLUMN sys_role.data_scope IS '数据范围（1：全部数据权限 2：自定数据权限 3：本部门数据权限 4：本部门及以下数据权限）';
COMMENT ON COLUMN sys_role.menu_check_strictly IS '菜单树选择项是否关联显示';
COMMENT ON COLUMN sys_role.dept_check_strictly IS '部门树选择项是否关联显示';
COMMENT ON COLUMN sys_role.is_sys IS '默认角色（0否 1是）';
COMMENT ON COLUMN sys_role.del_flag IS '删除标志（0代表存在 2代表删除）';
COMMENT ON COLUMN sys_role.create_by IS '创建者';
COMMENT ON COLUMN sys_role.create_time IS '创建时间';
COMMENT ON COLUMN sys_role.update_by IS '更新者';
COMMENT ON COLUMN sys_role.update_time IS '更新时间';
COMMENT ON COLUMN sys_role.remark IS '备注';
COMMENT ON COLUMN sys_role.tenant_id IS '租户编号';
COMMENT ON TABLE sys_role IS '角色信息表';

-- ----------------------------
-- Records of sys_role
-- ----------------------------
SET IDENTITY_INSERT sys_role ON;
INSERT INTO sys_role (role_id, role_name, role_key, role_sort, data_scope, menu_check_strictly, dept_check_strictly, is_sys, del_flag,
                      create_by, create_time, update_by, update_time, remark, tenant_id)
VALUES (1, '系统管理员', 'admin', 1, '1', 1, 1, 1, '0', 'admin', TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '',
        NULL, '内置的系统管理员角色，拥有整个服务器的管理权限', 1);
INSERT INTO sys_role (role_id, role_name, role_key, role_sort, data_scope, menu_check_strictly, dept_check_strictly, is_sys, del_flag,
                      create_by, create_time, update_by, update_time, remark, tenant_id)
VALUES (2, '第三方用户', 'third', 2, '5', 1, 1, 1, '0', 'admin', TO_TIMESTAMP('2022-10-24 11:44:51', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '',
        NULL, '内置的第三方用户角色，表示用户是使用第三方登录', 1);
INSERT INTO sys_role (role_id, role_name, role_key, role_sort, data_scope, menu_check_strictly, dept_check_strictly, is_sys, del_flag,
                      create_by, create_time, update_by, update_time, remark, tenant_id)
VALUES (3, '普通用户', 'user', 3, '1', 1, 1, 1, '0', 'admin', TO_TIMESTAMP('2022-10-17 15:18:18', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL,
        '内置的普通用户角色', 1);
SET IDENTITY_INSERT sys_role OFF;

-- ----------------------------
-- Table structure for sys_role_dept
-- ----------------------------
DROP TABLE IF EXISTS sys_role_dept;
CREATE TABLE sys_role_dept
(
    role_id   BIGINT           NOT NULL,
    dept_id   BIGINT           NOT NULL,
    tenant_id BIGINT DEFAULT 0 NOT NULL,
    PRIMARY KEY (role_id, dept_id)
)
;
COMMENT ON COLUMN sys_role_dept.role_id IS '角色ID';
COMMENT ON COLUMN sys_role_dept.dept_id IS '部门ID';
COMMENT ON COLUMN sys_role_dept.tenant_id IS '租户编号';
COMMENT ON TABLE sys_role_dept IS '角色和部门关联表';

-- ----------------------------
-- Records of sys_role_dept
-- ----------------------------

-- ----------------------------
-- Table structure for sys_role_menu
-- ----------------------------
DROP TABLE IF EXISTS sys_role_menu;
CREATE TABLE sys_role_menu
(
    role_id   BIGINT           NOT NULL,
    menu_id   BIGINT           NOT NULL,
    tenant_id BIGINT DEFAULT 0 NOT NULL,
    PRIMARY KEY (role_id, menu_id)
)
;
COMMENT ON COLUMN sys_role_menu.role_id IS '角色ID';
COMMENT ON COLUMN sys_role_menu.menu_id IS '菜单ID';
COMMENT ON COLUMN sys_role_menu.tenant_id IS '租户编号';
COMMENT ON TABLE sys_role_menu IS '角色和菜单关联表';

-- ----------------------------
-- Records of sys_role_menu
-- ----------------------------
INSERT INTO sys_role_menu (role_id, menu_id, tenant_id)
VALUES (2, 6, 1);
INSERT INTO sys_role_menu (role_id, menu_id, tenant_id)
VALUES (2, 7, 1);
INSERT INTO sys_role_menu (role_id, menu_id, tenant_id)
VALUES (2, 111, 1);
INSERT INTO sys_role_menu (role_id, menu_id, tenant_id)
VALUES (2, 119, 1);
INSERT INTO sys_role_menu (role_id, menu_id, tenant_id)
VALUES (3, 6, 1);
INSERT INTO sys_role_menu (role_id, menu_id, tenant_id)
VALUES (3, 7, 1);
INSERT INTO sys_role_menu (role_id, menu_id, tenant_id)
VALUES (3, 111, 1);
INSERT INTO sys_role_menu (role_id, menu_id, tenant_id)
VALUES (3, 119, 1);

-- ----------------------------
-- Table structure for sys_tenant
-- ----------------------------
DROP TABLE IF EXISTS sys_tenant;
CREATE TABLE sys_tenant
(
    tenant_id         BIGINT IDENTITY(100, 1) NOT NULL,
    tenant_name       VARCHAR(50 CHAR)             NOT NULL,
    user_name         VARCHAR(30 CHAR)             NOT NULL,
    tenant_package_id BIGINT                       NOT NULL,
    tenant_time       TIMESTAMP,
    status            CHAR(1 CHAR)     DEFAULT '0' NOT NULL,
    del_flag          CHAR(1 CHAR)     DEFAULT '0',
    create_by         VARCHAR(64 CHAR) DEFAULT '',
    create_time       TIMESTAMP,
    update_by         VARCHAR(64 CHAR) DEFAULT '',
    update_time       TIMESTAMP,
    remark            VARCHAR(500 CHAR),
    tenant_key        VARCHAR(100 CHAR)            NOT NULL,
    PRIMARY KEY (tenant_id)
)
;
COMMENT ON COLUMN sys_tenant.tenant_id IS '租户ID';
COMMENT ON COLUMN sys_tenant.tenant_name IS '租户名称';
COMMENT ON COLUMN sys_tenant.user_name IS '管理员账号';
COMMENT ON COLUMN sys_tenant.tenant_package_id IS '租户套餐ID';
COMMENT ON COLUMN sys_tenant.tenant_time IS '租赁结束时间';
COMMENT ON COLUMN sys_tenant.status IS '租户状态（0正常 1停用）';
COMMENT ON COLUMN sys_tenant.del_flag IS '删除标志（0代表存在 2代表删除）';
COMMENT ON COLUMN sys_tenant.create_by IS '创建者';
COMMENT ON COLUMN sys_tenant.create_time IS '创建时间';
COMMENT ON COLUMN sys_tenant.update_by IS '更新者';
COMMENT ON COLUMN sys_tenant.update_time IS '更新时间';
COMMENT ON COLUMN sys_tenant.remark IS '备注';
COMMENT ON COLUMN sys_tenant.tenant_key IS '租户标识';
COMMENT ON TABLE sys_tenant IS '租户表';

-- ----------------------------
-- Records of sys_tenant
-- ----------------------------
SET IDENTITY_INSERT sys_tenant ON;
INSERT INTO sys_tenant (tenant_id, tenant_name, user_name, tenant_package_id, tenant_time, status, del_flag, create_by, create_time,
                        update_by, update_time, remark, tenant_key)
VALUES (1, '系统租户', 'admin', 0, NULL, '0', '0', 'admin', TO_TIMESTAMP('2023-10-25 14:03:08', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL,
        NULL, 'system-tenant');
SET IDENTITY_INSERT sys_tenant OFF;

-- ----------------------------
-- Table structure for sys_tenant_package
-- ----------------------------
DROP TABLE IF EXISTS sys_tenant_package;
CREATE TABLE sys_tenant_package
(
    tenant_package_id   BIGINT IDENTITY(1, 1) NOT NULL,
    tenant_package_name VARCHAR(30 CHAR)             NOT NULL,
    menu_ids            TEXT,
    status              CHAR(1 CHAR)     DEFAULT '0' NOT NULL,
    del_flag            CHAR(1 CHAR)     DEFAULT '0',
    create_by           VARCHAR(64 CHAR) DEFAULT '',
    create_time         TIMESTAMP,
    update_by           VARCHAR(64 CHAR) DEFAULT '',
    update_time         TIMESTAMP,
    remark              VARCHAR(500 CHAR),
    PRIMARY KEY (tenant_package_id)
)
;
COMMENT ON COLUMN sys_tenant_package.tenant_package_id IS '租户套餐编号';
COMMENT ON COLUMN sys_tenant_package.tenant_package_name IS '租户套餐名称';
COMMENT ON COLUMN sys_tenant_package.menu_ids IS '关联的菜单编号';
COMMENT ON COLUMN sys_tenant_package.status IS '租户套餐状态（0正常 1停用）';
COMMENT ON COLUMN sys_tenant_package.del_flag IS '删除标志（0代表存在 2代表删除）';
COMMENT ON COLUMN sys_tenant_package.create_by IS '创建者';
COMMENT ON COLUMN sys_tenant_package.create_time IS '创建时间';
COMMENT ON COLUMN sys_tenant_package.update_by IS '更新者';
COMMENT ON COLUMN sys_tenant_package.update_time IS '更新时间';
COMMENT ON COLUMN sys_tenant_package.remark IS '备注';
COMMENT ON TABLE sys_tenant_package IS '租户套餐表';

-- ----------------------------
-- Records of sys_tenant_package
-- ----------------------------

-- ----------------------------
-- Table structure for sys_user_group
-- ----------------------------
DROP TABLE IF EXISTS sys_user_group;
CREATE TABLE sys_user_group
(
    user_group_id   BIGINT IDENTITY(100, 1) NOT NULL,
    user_group_name VARCHAR(30 CHAR)           NOT NULL,
    create_by       VARCHAR(64 CHAR) DEFAULT '',
    create_time     TIMESTAMP,
    update_by       VARCHAR(64 CHAR) DEFAULT '',
    update_time     TIMESTAMP,
    remark          VARCHAR(500 CHAR),
    tenant_id       BIGINT           DEFAULT 0 NOT NULL,
    PRIMARY KEY (user_group_id)
)
;
COMMENT ON COLUMN sys_user_group.user_group_id IS '用户组ID';
COMMENT ON COLUMN sys_user_group.user_group_name IS '用户组名称';
COMMENT ON COLUMN sys_user_group.create_by IS '创建者';
COMMENT ON COLUMN sys_user_group.create_time IS '创建时间';
COMMENT ON COLUMN sys_user_group.update_by IS '更新者';
COMMENT ON COLUMN sys_user_group.update_time IS '更新时间';
COMMENT ON COLUMN sys_user_group.remark IS '备注';
COMMENT ON COLUMN sys_user_group.tenant_id IS '租户编号';
COMMENT ON TABLE sys_user_group IS '用户组表';

-- ----------------------------
-- Records of sys_user_group
-- ----------------------------
SET IDENTITY_INSERT sys_user_group ON;
INSERT INTO sys_user_group (user_group_id, user_group_name, create_by, create_time, update_by, update_time, remark, tenant_id)
VALUES (1, '第三方用户组', 'admin', TO_TIMESTAMP('2022-12-27 11:30:51', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '内置的第三方用户组', 1);
SET IDENTITY_INSERT sys_user_group OFF;

-- ----------------------------
-- Table structure for sys_user_group_role
-- ----------------------------
DROP TABLE IF EXISTS sys_user_group_role;
CREATE TABLE sys_user_group_role
(
    user_group_id BIGINT           NOT NULL,
    role_id       BIGINT           NOT NULL,
    tenant_id     BIGINT DEFAULT 0 NOT NULL,
    PRIMARY KEY (user_group_id, role_id)
)
;
COMMENT ON COLUMN sys_user_group_role.user_group_id IS '用户组ID';
COMMENT ON COLUMN sys_user_group_role.role_id IS '角色ID';
COMMENT ON COLUMN sys_user_group_role.tenant_id IS '租户编号';
COMMENT ON TABLE sys_user_group_role IS '用户组和角色关联表';

-- ----------------------------
-- Records of sys_user_group_role
-- ----------------------------
INSERT INTO sys_user_group_role (user_group_id, role_id, tenant_id)
VALUES (1, 2, 1);

-- ----------------------------
-- Table structure for sys_user_group_user
-- ----------------------------
DROP TABLE IF EXISTS sys_user_group_user;
CREATE TABLE sys_user_group_user
(
    user_group_id BIGINT           NOT NULL,
    user_id       BIGINT           NOT NULL,
    tenant_id     BIGINT DEFAULT 0 NOT NULL,
    PRIMARY KEY (user_group_id, user_id)
)
;
COMMENT ON COLUMN sys_user_group_user.user_group_id IS '用户组ID';
COMMENT ON COLUMN sys_user_group_user.user_id IS '用户ID';
COMMENT ON COLUMN sys_user_group_user.tenant_id IS '租户编号';
COMMENT ON TABLE sys_user_group_user IS '用户组和用户关联表';

-- ----------------------------
-- Records of sys_user_group_user
-- ----------------------------

-- ----------------------------
-- Table structure for sys_user_post
-- ----------------------------
DROP TABLE IF EXISTS sys_user_post;
CREATE TABLE sys_user_post
(
    user_id   BIGINT           NOT NULL,
    post_id   BIGINT           NOT NULL,
    tenant_id BIGINT DEFAULT 0 NOT NULL,
    PRIMARY KEY (user_id, post_id)
)
;
COMMENT ON COLUMN sys_user_post.user_id IS '用户ID';
COMMENT ON COLUMN sys_user_post.post_id IS '岗位ID';
COMMENT ON COLUMN sys_user_post.tenant_id IS '租户编号';
COMMENT ON TABLE sys_user_post IS '用户与岗位关联表';

-- ----------------------------
-- Records of sys_user_post
-- ----------------------------

-- ----------------------------
-- Table structure for sys_user_role
-- ----------------------------
DROP TABLE IF EXISTS sys_user_role;
CREATE TABLE sys_user_role
(
    user_id   BIGINT           NOT NULL,
    role_id   BIGINT           NOT NULL,
    tenant_id BIGINT DEFAULT 0 NOT NULL,
    PRIMARY KEY (user_id, role_id)
)
;
COMMENT ON COLUMN sys_user_role.user_id IS '用户ID';
COMMENT ON COLUMN sys_user_role.role_id IS '角色ID';
COMMENT ON COLUMN sys_user_role.tenant_id IS '租户编号';
COMMENT ON TABLE sys_user_role IS '用户和角色关联表';

-- ----------------------------
-- Records of sys_user_role
-- ----------------------------
INSERT INTO sys_user_role (user_id, role_id, tenant_id)
VALUES (1, 1, 1);

-- ----------------------------
-- Table structure for sys_userdef
-- ----------------------------
DROP TABLE IF EXISTS sys_userdef;
CREATE TABLE sys_userdef
(
    user_id     BIGINT IDENTITY(100, 1) NOT NULL,
    dept_id     BIGINT,
    user_name   VARCHAR(30 CHAR)            NOT NULL,
    nick_name   VARCHAR(30 CHAR)            NOT NULL,
    email       VARCHAR(50 CHAR)  DEFAULT '',
    phonenumber VARCHAR(11 CHAR)  DEFAULT '',
    sex         CHAR(1 CHAR)      DEFAULT '0',
    avatar      VARCHAR(100 CHAR) DEFAULT '',
    password    VARCHAR(100 CHAR) DEFAULT '',
    status      CHAR(1 CHAR)      DEFAULT '0',
    del_flag    CHAR(1 CHAR)      DEFAULT '0',
    login_ip    VARCHAR(128 CHAR) DEFAULT '',
    login_date  TIMESTAMP,
    create_by   VARCHAR(64 CHAR)  DEFAULT '',
    create_time TIMESTAMP,
    update_by   VARCHAR(64 CHAR)  DEFAULT '',
    update_time TIMESTAMP,
    remark      VARCHAR(500 CHAR),
    tenant_id   BIGINT            DEFAULT 0 NOT NULL,
    PRIMARY KEY (user_id)
)
;
COMMENT ON COLUMN sys_userdef.user_id IS '用户ID';
COMMENT ON COLUMN sys_userdef.dept_id IS '部门ID';
COMMENT ON COLUMN sys_userdef.user_name IS '用户账号';
COMMENT ON COLUMN sys_userdef.nick_name IS '用户昵称';
COMMENT ON COLUMN sys_userdef.email IS '用户邮箱';
COMMENT ON COLUMN sys_userdef.phonenumber IS '手机号码';
COMMENT ON COLUMN sys_userdef.sex IS '用户性别（0男 1女 2未知）';
COMMENT ON COLUMN sys_userdef.avatar IS '头像地址';
COMMENT ON COLUMN sys_userdef.password IS '密码';
COMMENT ON COLUMN sys_userdef.status IS '账号状态（0正常 1停用）';
COMMENT ON COLUMN sys_userdef.del_flag IS '删除标志（0代表存在 2代表删除）';
COMMENT ON COLUMN sys_userdef.login_ip IS '最后登录IP';
COMMENT ON COLUMN sys_userdef.login_date IS '最后登录时间';
COMMENT ON COLUMN sys_userdef.create_by IS '创建者';
COMMENT ON COLUMN sys_userdef.create_time IS '创建时间';
COMMENT ON COLUMN sys_userdef.update_by IS '更新者';
COMMENT ON COLUMN sys_userdef.update_time IS '更新时间';
COMMENT ON COLUMN sys_userdef.remark IS '备注';
COMMENT ON COLUMN sys_userdef.tenant_id IS '租户编号';
COMMENT ON TABLE sys_userdef IS '用户信息表';

-- ----------------------------
-- Records of sys_userdef
-- ----------------------------
SET IDENTITY_INSERT sys_userdef ON;
INSERT INTO sys_userdef (user_id, dept_id, user_name, nick_name, email, phonenumber, sex, avatar, password, status, del_flag, login_ip,
                         login_date, create_by, create_time, update_by, update_time, remark, tenant_id)
VALUES (1, 100, 'admin', '系统管理员', '', '', '0', '', '$2a$10$W0oZaiVL8yYLG6PQsM2f4uYFI9kkS424BVArwpSHozx7FxdCijOfq', '0', '0', '', NULL,
        'admin', TO_TIMESTAMP('2022-03-23 22:12:32', 'SYYYY-MM-DD HH24:MI:SS:FF9'), '', NULL, '系统管理员', 1);
SET IDENTITY_INSERT sys_userdef OFF;
