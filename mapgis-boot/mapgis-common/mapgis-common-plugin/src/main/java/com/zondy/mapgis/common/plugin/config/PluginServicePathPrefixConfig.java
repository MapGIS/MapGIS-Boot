package com.zondy.mapgis.common.plugin.config;

import com.zondy.mapgis.api.plugin.ControllerExtension;
import com.zondy.mapgis.common.core.config.properties.ApiPathProperties;
import lombok.extern.slf4j.Slf4j;
import org.pf4j.PluginDescriptor;
import org.pf4j.PluginManager;
import org.pf4j.PluginWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.PathMatchConfigurer;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.util.List;

/**
 * Created on 2018/12/11.
 *
 * @author Chelsea
 */
@Slf4j
@Configuration
public class PluginServicePathPrefixConfig implements WebMvcConfigurer {
    @Autowired
    private PluginManager pluginManager;
    @Autowired
    private ApiPathProperties apiPathProperties;

    @Override
    public void configurePathMatch(PathMatchConfigurer configurer) {
        //setUseTrailingSlashMatch : 设置是否自动后缀路径模式匹配，如“/user”是否匹配“/user/”，默认真即匹配；
        configurer.setUseTrailingSlashMatch(true);
        //扩展服务支持controller，为了避免各个扩展服务不冲突，以id作为服务前缀
        List<PluginWrapper> startedPlugins = pluginManager.getStartedPlugins();
        for (PluginWrapper plugin : startedPlugins) {
            PluginDescriptor pluginDescriptor = plugin.getDescriptor();
            String pluginId = pluginDescriptor.getPluginId();
            log.debug("为插件'{}',添加扩展服务前缀:'{}'", plugin.getPluginPath().toString(), pluginId);
            configurer.addPathPrefix(apiPathProperties.getServicesPrefix() + "/" + pluginId + "/ExtensionServer", cls -> {
                return pluginManager.getExtensions(pluginId).stream().filter(t -> t instanceof ControllerExtension).anyMatch(t -> t.getClass().equals(cls));
            });
        }
    }
}
