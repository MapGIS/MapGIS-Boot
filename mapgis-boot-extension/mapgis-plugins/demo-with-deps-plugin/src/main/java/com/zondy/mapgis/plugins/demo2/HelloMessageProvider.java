package com.zondy.mapgis.plugins.demo2;

/**
 * @author Chelsea
 * @date 2020/12/1
 */
public class HelloMessageProvider implements MessageProvider {
    @Override
    public String getMessage() {
        return "Hello";
    }
}
