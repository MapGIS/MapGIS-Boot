package com.zondy.mapgis.common.mybatis.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 忽略租户插件
 * 注意框架上自带的@InterceptorIgnore仅可用于MapperClass上
 * 该注解可用于任意spring bean代理类或方法上
 * Created on 2024/8/27
 *
 * @author Chelsea
 */
@Target({ElementType.METHOD, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface IgnoreTenantLine {
}
