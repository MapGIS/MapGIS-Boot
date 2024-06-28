package com.zondy.mapgis.common.plugin.manager;

import org.pf4j.ExtensionFactory;
import org.pf4j.spring.SingletonSpringExtensionFactory;
import org.pf4j.spring.SpringPluginManager;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.stereotype.Component;

/**
 * @author Chelsea
 * @date 2020/8/13
 */
@Component("pluginManager")
public class Pf4jPluginManager extends SpringPluginManager implements DisposableBean {
    public Pf4jPluginManager() {
    }

    @Override
    protected ExtensionFactory createExtensionFactory() {
        return new SingletonSpringExtensionFactory(this);
    }

    @Override
    public void destroy() throws Exception {
        stopPlugins();
    }
}
