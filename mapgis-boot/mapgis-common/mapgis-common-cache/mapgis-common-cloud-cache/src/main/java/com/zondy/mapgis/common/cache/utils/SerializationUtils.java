package com.zondy.mapgis.common.cache.utils;

import cn.hutool.core.util.ReflectUtil;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.data.redis.serializer.GenericJackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.RedisSerializationContext;
import org.springframework.data.redis.serializer.StringRedisSerializer;

/**
 * Created on 2019/7/25.
 *
 * @author Chelsea
 */
public class SerializationUtils {

    /**
     * redis对象序列化，在内置的基础上添加了一些正反序列化的配置
     */
    public static GenericJackson2JsonRedisSerializer createJacksonRedisSerializer() {
        GenericJackson2JsonRedisSerializer jacksonRedisSerializer = new GenericJackson2JsonRedisSerializer();
        ObjectMapper objectMapper = (ObjectMapper) ReflectUtil.getFieldValue(jacksonRedisSerializer, "mapper");
        //对象为null，不参与序列化，节省空间
        objectMapper.setSerializationInclusion(JsonInclude.Include.NON_NULL);
        objectMapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
        return jacksonRedisSerializer;
    }

    public static RedisSerializationContext<String, Object> createRedisSerializationContext() {
        GenericJackson2JsonRedisSerializer jackson2JsonRedisSerializer = createJacksonRedisSerializer();
        StringRedisSerializer stringRedisSerializer = new StringRedisSerializer();
        RedisSerializationContext.RedisSerializationContextBuilder<String, Object> builder = RedisSerializationContext.newSerializationContext();
        return builder.key(stringRedisSerializer).value(jackson2JsonRedisSerializer).hashKey(stringRedisSerializer).hashValue(jackson2JsonRedisSerializer).build();
    }
}
