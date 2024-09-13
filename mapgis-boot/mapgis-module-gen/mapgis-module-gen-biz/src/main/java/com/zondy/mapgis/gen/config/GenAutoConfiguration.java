package com.zondy.mapgis.gen.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

/**
 * @author xiongbo
 * @since 2023/2/7 13:15
 */
@Configuration
@ComponentScan({"com.zondy.mapgis.gen.controller", "com.zondy.mapgis.gen.service.impl"})
public class GenAutoConfiguration {
    @Value("#{'${${mapgis.product.name}.storeType:}'.length == 0 " +
            "? ('${${mapgis.product.name}.datasource.type:}'.length == 0 " +
            "? 'sqlite' : '${${mapgis.product.name}.datasource.type:}') " +
            ": '${${mapgis.product.name}.storeType:}'}")
    public String dbType;

    @Import({GenConfig.class})
    static class GenConfigAutoConfiguration {
    }
}
