package com.zondy.mapgis.common.core.mybatis;

import com.baomidou.mybatisplus.annotation.DbType;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import org.apache.ibatis.type.JdbcType;
import org.apache.ibatis.type.MappedTypes;
import org.postgresql.util.PGobject;

import java.lang.reflect.Field;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 * 支持pg的jsonb类型，兼容mysql
 * 支持String、Map<String,Object>
 * Created on 2024/4/16
 *
 * @author Chelsea
 */
@MappedTypes({Object.class})
public class JsonbTypeHandler extends JacksonTypeHandler {
    private static final PGobject jsonObject = new PGobject();

    public JsonbTypeHandler(Class<?> type) {
        super(type);
    }

    /**
     * 要支持泛型类型，必须添加该构造函数
     */
    public JsonbTypeHandler(Class<?> type, Field field) {
        super(type, field);
    }

    @Override
    public void setNonNullParameter(PreparedStatement ps, int i, Object parameter, JdbcType jdbcType) throws SQLException {
        if (ps != null) {
            if (dbType == DbType.POSTGRE_SQL) {
                jsonObject.setType("jsonb");
                jsonObject.setValue(toJson(parameter));
                ps.setObject(i, jsonObject);
            } else {
                super.setNonNullParameter(ps, i, parameter, jdbcType);
            }
        }
    }

    @Override
    public Object parse(String json) {
        if (this.getFieldType() != null && this.getFieldType().getTypeName().equals(String.class.getName())) {
            return json;
        }
        try {
            return super.parse(json);
        } catch (Exception e) {
            //这里忽略错误，如果失败，返回null
            return null;
        }
    }

    @Override
    public String toJson(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        return super.toJson(obj);
    }

    protected static DbType dbType = DbType.POSTGRE_SQL;

    public static void setDbType(DbType dbType) {
        JsonbTypeHandler.dbType = dbType;
    }

}
