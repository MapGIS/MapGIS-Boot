package com.zondy.mapgis.plugins.demo2;

import com.zondy.mapgis.api.plugin.ControllerExtension;
import com.zondy.mapgis.api.plugin.FrameworkContextCapable;
import com.zondy.mapgis.plugins.demo.lib.TestDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.pf4j.Extension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author Chelsea
 * @date 2020/8/12
 */
@Tag(name = "单插件扩展服务-demo")
@RestController
@Extension
@RequestMapping("")
public class TestController implements ControllerExtension, FrameworkContextCapable {

    private ApplicationContext applicationContext;
    @Autowired
    private MessageProvider messageProvider;

    @Override
    public void setFrameworkApplicationContext(ApplicationContext applicationContext) {
        this.applicationContext = applicationContext;
    }

    @Override
    @Operation(summary = "服务信息")
    public ResponseEntity<?> getServiceInfo() {
        return ResponseEntity.ok("这是插件plugin-demo提供的REST扩展服务");
    }

    @Operation(summary = "获取结果信息")
    @RequestMapping(value = "/test", method = {RequestMethod.GET})
    public ResObj getRes() {
        String msg = messageProvider.getMessage();
        ResObj resObj = new ResObj();
        resObj.setMessage(msg);
        TestDto testDto = new TestDto();
        testDto.test();
        return resObj;
    }
}
