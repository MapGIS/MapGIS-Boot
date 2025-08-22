package com.zondy.mapgis.common.mybatis.config;

import com.baomidou.mybatisplus.annotation.DbType;
import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import com.baomidou.mybatisplus.extension.plugins.MybatisPlusInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.OptimisticLockerInnerInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.PaginationInnerInterceptor;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.zondy.mapgis.common.core.mybatis.JsonbTypeHandler;
import com.zondy.mapgis.common.core.mybatis.SmartDateTypeHandler;
import com.zondy.mapgis.common.core.utils.StringUtils;
import com.zondy.mapgis.common.mybatis.aspect.TenantLineAspect;
import com.zondy.mapgis.common.mybatis.config.properties.TenantProperties;
import com.zondy.mapgis.common.mybatis.handler.AppTenantLineHandler;
import com.zondy.mapgis.common.mybatis.handler.AppTenantLineInnerInterceptor;
import com.zondy.mapgis.common.mybatis.handler.DataPermissionInterceptor;
import com.zondy.mapgis.common.mybatis.handler.DefaultDBFieldHandler;
import org.apache.ibatis.mapping.DatabaseIdProvider;
import org.apache.ibatis.mapping.VendorDatabaseIdProvider;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationListener;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import java.util.Properties;

/**
 * MyBatis Plus 配置
 *
 * @author xiongbo
 * @since 2023/1/9 10:10
 */
@EnableTransactionManagement(proxyTargetClass = true)
@Configuration
// 指定要扫描的Mapper类的包的路径
@MapperScan("com.zondy.mapgis.**.mapper")
@EnableConfigurationProperties({TenantProperties.class})
@Import({TenantLineAspect.class, MybatisInterceptorConfig.class})
public class MybatisPlusAutoConfig {
    @Bean
    public MybatisPlusInterceptor mybatisPlusInterceptor(TenantProperties properties) {
        MybatisPlusInterceptor interceptor = new MybatisPlusInterceptor();
        // 数据权限插件
        interceptor.addInnerInterceptor(new DataPermissionInterceptor());
        // 租户插件，必须在分页插件之前
        interceptor.addInnerInterceptor(new AppTenantLineInnerInterceptor(new AppTenantLineHandler(properties)));
        // 分页插件
        interceptor.addInnerInterceptor(paginationInnerInterceptor());
        // 乐观锁插件
        interceptor.addInnerInterceptor(optimisticLockerInnerInterceptor());
        return interceptor;
    }

    /**
     * 分页插件，自动识别数据库类型 https://baomidou.com/guide/interceptor-pagination.html
     */
    public PaginationInnerInterceptor paginationInnerInterceptor() {
        PaginationInnerInterceptor paginationInnerInterceptor = new PaginationInnerInterceptor();
        // 设置最大单页限制数量，默认 500 条，-1 不受限制
        paginationInnerInterceptor.setMaxLimit(-1L);
        return paginationInnerInterceptor;
    }

    /**
     * 乐观锁插件 https://baomidou.com/guide/interceptor-optimistic-locker.html
     */
    public OptimisticLockerInnerInterceptor optimisticLockerInnerInterceptor() {
        return new OptimisticLockerInnerInterceptor();
    }

    @Bean
    public DatabaseIdProvider getDatabaseIdProvider() {
        DatabaseIdProvider databaseIdProvider = new VendorDatabaseIdProvider();
        Properties properties = new Properties();
        properties.setProperty("MySQL", "mysql");
        properties.setProperty("SQLite", "sqlite");
        properties.setProperty("PostgreSQL", "postgresql");
        properties.setProperty("DM", "dm");
        properties.setProperty("DM DBMS", "dm");
        databaseIdProvider.setProperties(properties);
        return databaseIdProvider;
    }

    @Bean
    public ApplicationListener<ApplicationReadyEvent> mybatisPlusApplicationReadyEventListener() {
        return event -> {
            //为JsonTypeHandle设置数据库类型和ObjectMapper
            ApplicationContext applicationContext = event.getApplicationContext();
            String dbType = applicationContext.getEnvironment().getProperty("xxx.storeType");
            if (StringUtils.isEmpty(dbType)) {
                dbType = applicationContext.getEnvironment().getProperty("xxx.datasource.type", "sqlite");
            }
            DbType dbTypeEnum = DbType.getDbType(dbType);
            SmartDateTypeHandler.setDbType(dbTypeEnum);
            JsonbTypeHandler.setDbType(dbTypeEnum);
            ObjectMapper objectMapper = applicationContext.getBeanProvider(ObjectMapper.class).getIfAvailable();
            if (objectMapper != null) {
                JsonbTypeHandler.setObjectMapper(objectMapper);
            }
        };
    }

    /**
     * 元对象字段填充控制器
     */
    @Bean
    public MetaObjectHandler metaObjectHandler() {
        return new DefaultDBFieldHandler();
    }
}
