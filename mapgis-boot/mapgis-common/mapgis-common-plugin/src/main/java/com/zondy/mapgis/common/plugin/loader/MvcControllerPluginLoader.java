package com.zondy.mapgis.common.plugin.loader;

import com.zondy.mapgis.api.plugin.FrameworkContextCapable;
import lombok.extern.slf4j.Slf4j;
import org.pf4j.PluginManager;
import org.pf4j.PluginWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationListener;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * 用于动态加载插件中的mvc控制器
 *
 * @author Chelsea
 * @date 2020/8/12
 */
@Slf4j
@Component
public class MvcControllerPluginLoader implements ApplicationListener<ContextRefreshedEvent> {
    @Autowired
    private PluginManager pluginManager;

    @Override
    public void onApplicationEvent(ContextRefreshedEvent event) {
        ApplicationContext context = event.getApplicationContext();
        //通过SpringPlugin会自动注册extension到框架IOC中，这里不需要额外单独注册controller
        List<PluginWrapper> startedPlugins = pluginManager.getStartedPlugins();
        for (PluginWrapper plugin : startedPlugins) {
            String pluginId = plugin.getDescriptor().getPluginId();
            List<?> allExtensions = pluginManager.getExtensions(pluginId);

            //插件类支持获取框架的IOC
            if (plugin.getPlugin() instanceof FrameworkContextCapable) {
                ((FrameworkContextCapable) plugin.getPlugin()).setFrameworkApplicationContext(context);
            }

            List<String> classNameList = new ArrayList<>();
            for (Object extension : allExtensions) {
                classNameList.add(extension.getClass().getSimpleName());
                //扩展类支持获取框架的IOC
                if (extension instanceof FrameworkContextCapable) {
                    ((FrameworkContextCapable) extension).setFrameworkApplicationContext(context);
                }
            }
            log.info("加载插件，id:'{}'，路径：'{}'，添加{}个扩展类：{}", pluginId, plugin.getPluginPath().toString(), allExtensions.size(), String.join(",", classNameList));
        }
    }
}
