package com.zondy.mapgis.common.mybatis.config;

import com.baomidou.mybatisplus.extension.plugins.MybatisPlusInterceptor;
import com.github.pagehelper.PageInterceptor;
import org.apache.ibatis.plugin.Interceptor;
import org.apache.ibatis.plugin.InterceptorChain;
import org.apache.ibatis.session.SqlSessionFactory;
import org.springframework.context.ApplicationListener;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.util.ReflectionUtils;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author xiongbo
 * @since 2024/11/13 14:47
 */
@Configuration
public class MybatisInterceptorConfig implements ApplicationListener<ContextRefreshedEvent> {
    private final List<SqlSessionFactory> sqlSessionFactoryList;

    // 这里设置拦截器顺序,要把PageInterceptor拦截器放在MybatisPlusInterceptor之前
    // mybatis拦截器执行链路是通过(Plugin.wrap)动态代理方式创建的执行链路
    // 靠前创建的代理对象执行时会越靠后,看懂Plugin.wrap中的代码就能理解
    private final Map<Class<?>, Integer> sortNum = new HashMap<>();

    public MybatisInterceptorConfig(List<SqlSessionFactory> sqlSessionFactoryList) {
        this.sqlSessionFactoryList = sqlSessionFactoryList;
        sortNum.put(PageInterceptor.class, 1);
        sortNum.put(MybatisPlusInterceptor.class, 2);
    }

    @Override
    public void onApplicationEvent(ContextRefreshedEvent event) {
        if (sqlSessionFactoryList != null && !sqlSessionFactoryList.isEmpty()) {
            for (SqlSessionFactory sqlSessionFactory : sqlSessionFactoryList) {
                org.apache.ibatis.session.Configuration configuration = sqlSessionFactory.getConfiguration();
                InterceptorChain interceptorChain = (InterceptorChain) geFieldValue(configuration, "interceptorChain");
                List<Interceptor> interceptors = (List<Interceptor>) geFieldValue(interceptorChain, "interceptors");
                interceptors.sort((o1, o2) -> {
                    Integer num1 = sortNum.get(o1.getClass());
                    Integer num2 = sortNum.get(o2.getClass());
                    if (num1 != null && num2 != null) {
                        return num1.compareTo(num2);
                    }
                    return 0;
                });
            }
        }
    }

    private Object geFieldValue(Object obj, String fieldName) {
        Field field = ReflectionUtils.findField(obj.getClass(), fieldName);
        field.setAccessible(true);
        return ReflectionUtils.getField(field, obj);
    }
}
