package com.zondy.mapgis.common.core.mybatis;

import cn.hutool.core.date.DateUtil;
import com.baomidou.mybatisplus.annotation.DbType;
import org.apache.ibatis.type.DateTypeHandler;
import org.apache.ibatis.type.JdbcType;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Date;

/**
 * 支持sqlite的text类型映射为java.util.Date
 * Created on 2024/8/27
 *
 * @author Chelsea
 */
public class SmartDateTypeHandler extends DateTypeHandler {
    @Override
    public void setNonNullParameter(PreparedStatement ps, int i, Date parameter, JdbcType jdbcType) throws SQLException {
        if (dbType == DbType.SQLITE) {
            ps.setString(i, DateUtil.formatDateTime(parameter));
        } else {
            ps.setTimestamp(i, new Timestamp(parameter.getTime()));
        }
    }

    protected static DbType dbType = DbType.POSTGRE_SQL;

    public static void setDbType(DbType dbType) {
        SmartDateTypeHandler.dbType = dbType;
    }
}
