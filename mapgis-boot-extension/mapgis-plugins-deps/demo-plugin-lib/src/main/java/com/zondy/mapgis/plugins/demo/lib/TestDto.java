package com.zondy.mapgis.plugins.demo.lib;

import lombok.Data;
import lombok.extern.slf4j.Slf4j;

/**
 * Created on 2023/3/11.
 *
 * @author Chelsea
 */
@Data
@Slf4j
public class TestDto {
    private int a;
    private int b;

    public void test() {
        log.info("test");
    }
}
