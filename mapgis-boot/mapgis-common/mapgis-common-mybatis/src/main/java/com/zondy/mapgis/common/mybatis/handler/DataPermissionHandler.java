package com.zondy.mapgis.common.mybatis.handler;

import cn.hutool.core.annotation.AnnotationUtil;
import cn.hutool.core.util.ClassUtil;
import cn.hutool.core.util.ObjectUtil;
import com.zondy.mapgis.common.core.annotation.DataScope;
import com.zondy.mapgis.common.core.context.SecurityContextHolder;
import com.zondy.mapgis.common.core.exception.ServiceException;
import com.zondy.mapgis.common.core.utils.StringUtils;
import lombok.extern.slf4j.Slf4j;
import net.sf.jsqlparser.JSQLParserException;
import net.sf.jsqlparser.expression.Expression;
import net.sf.jsqlparser.expression.operators.conditional.AndExpression;
import net.sf.jsqlparser.parser.CCJSqlParserUtil;
import org.springframework.expression.ExpressionParser;
import org.springframework.expression.ParserContext;
import org.springframework.expression.common.TemplateParserContext;
import org.springframework.expression.spel.standard.SpelExpressionParser;

import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

/**
 * 数据权限过滤
 *
 * @author xiongbo
 * @since 2024/11/13 10:36
 */
@Slf4j
public class DataPermissionHandler {
    /**
     * 方法或类(名称) 与 注解的映射关系缓存
     */
    private final Map<String, DataScope> dataPermissionCacheMap = new ConcurrentHashMap<>();

    /**
     * spel 解析器
     */
    private final ExpressionParser parser = new SpelExpressionParser();
    private final ParserContext parserContext = new TemplateParserContext();


    public Expression getSqlSegment(Expression where, String mappedStatementId, boolean isSelect) {
        try {
            String sql = SecurityContextHolder.get("dataScope");

            // 加入sql
            if (StringUtils.isNotEmpty(sql)) {
                Expression sqlSegmentExpression = CCJSqlParserUtil.parseCondExpression(sql);

                if (ObjectUtil.isNotNull(where)) {
                    return new AndExpression(where, sqlSegmentExpression);
                } else {
                    return sqlSegmentExpression;
                }
            }
            return where;
        } catch (JSQLParserException e) {
            log.error("数据权限解析异常！,{}", e.getMessage());
            throw new ServiceException("数据权限解析异常 => " + e.getMessage());
        }
    }

    public DataScope findAnnotation(String mappedStatementId) {
        StringBuilder sb = new StringBuilder(mappedStatementId);
        int index = sb.lastIndexOf(".");
        String clazzName = sb.substring(0, index);
        String methodName = sb.substring(index + 1, sb.length());
        Class<?> clazz = ClassUtil.loadClass(clazzName);
        List<Method> methods = Arrays.stream(ClassUtil.getDeclaredMethods(clazz))
                .filter(method -> method.getName().equals(methodName)).collect(Collectors.toList());
        DataScope dataScope;
        // 获取方法注解
        for (Method method : methods) {
            dataScope = dataPermissionCacheMap.get(mappedStatementId);
            if (ObjectUtil.isNotNull(dataScope)) {
                return dataScope;
            }
            if (AnnotationUtil.hasAnnotation(method, DataScope.class)) {
                dataScope = AnnotationUtil.getAnnotation(method, DataScope.class);
                dataPermissionCacheMap.put(mappedStatementId, dataScope);
                return dataScope;
            }
        }
        return null;
    }
}
