package com.zondy.mapgis.common.core.utils;

import cn.hutool.core.io.IORuntimeException;
import lombok.extern.slf4j.Slf4j;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.Properties;

/**
 * @author Chelsea
 * @date 2020/9/23
 */
@Slf4j
public class PropsUtil {
    public static Properties loadFromFile(File file) throws IORuntimeException {
        if (file == null) {
            throw new IORuntimeException("文件路径不能为空");
        }
        Properties properties = new Properties();
        try {
            if (!file.exists() && !file.createNewFile()) {
                throw new IORuntimeException("创建文件失败" + file.toPath().toAbsolutePath());
            }
            try (InputStream is = Files.newInputStream(file.toPath())) {
                properties.load(new InputStreamReader(is, StandardCharsets.UTF_8));
            }
        } catch (IOException e) {
            throw new IORuntimeException("读取配置文件出现异常", e);
        }
        return properties;
    }

    public static void storeToFile(Properties props, File path) throws IORuntimeException {
        if (path == null) {
            throw new RuntimeException("文件路径不能为空");
        }
        try {
            if (!path.exists() && !path.createNewFile()) {
                throw new IORuntimeException("创建文件失败" + path.toPath().toAbsolutePath());
            }
            try (FileOutputStream file = new FileOutputStream(path, false)) {
                props.store(new OutputStreamWriter(file, StandardCharsets.UTF_8), "store by code");
            }
        } catch (IOException e) {
            throw new IORuntimeException("保存配置文件出现异常", e);
        }
    }

}
