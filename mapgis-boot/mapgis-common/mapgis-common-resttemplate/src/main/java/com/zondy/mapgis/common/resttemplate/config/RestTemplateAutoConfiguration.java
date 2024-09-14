package com.zondy.mapgis.common.resttemplate.config;

import cn.hutool.core.collection.ListUtil;
import com.zondy.mapgis.common.core.constant.SecurityConstants;
import com.zondy.mapgis.common.resttemplate.config.properties.HttpClientProperties;
import com.zondy.mapgis.common.resttemplate.http.HttpClientFactory;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.http.HttpMessageConverters;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.http.HttpRequest;
import org.springframework.http.client.ClientHttpRequestExecution;
import org.springframework.http.client.ClientHttpRequestInterceptor;
import org.springframework.http.client.ClientHttpResponse;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

import java.io.IOException;
import java.util.List;

/**
 * RestTemplate 自动配置
 *
 * @author xiongbo
 * @since 2023/1/11 11:56
 */
@Configuration
@Import({HttpClientConfig.class})
public class RestTemplateAutoConfiguration {
    /**
     * RestTemplate HttpClient自动配置
     */
    @Configuration
    static class HttpClientAutoConfiguration {
        @Bean
        public RestTemplate restTemplate(HttpMessageConverters httpMessageConverters, HttpClientProperties httpClientProperties) {
            return createRestTemplate(httpMessageConverters, httpClientProperties, null);
        }

        @Bean
        @LoadBalanced
        @ConditionalOnClass(name = "org.springframework.cloud.client.loadbalancer.LoadBalancerClient")
        public RestTemplate loadBalancedRestTemplate(HttpMessageConverters httpMessageConverters,
                                                     HttpClientProperties httpClientProperties) {
            //内部负载均衡请求，携带内部来源标识
            return createRestTemplate(httpMessageConverters, httpClientProperties, ListUtil.toList(new InnerClientHttpRequestInterceptor()));
        }

        private RestTemplate createRestTemplate(HttpMessageConverters httpMessageConverters, HttpClientProperties httpClientProperties,
                                                List<ClientHttpRequestInterceptor> interceptors) {
            HttpClientFactory factory = new HttpClientFactory(httpClientProperties);
            HttpComponentsClientHttpRequestFactory clientHttpRequestFactory = new HttpComponentsClientHttpRequestFactory(factory.createHttpClient());
            clientHttpRequestFactory.setBufferRequestBody(false);
            RestTemplate restTemplate = new RestTemplate(clientHttpRequestFactory);
            restTemplate.setMessageConverters(httpMessageConverters.getConverters());
            if (interceptors != null) {
                restTemplate.setInterceptors(interceptors);
            }
            return restTemplate;
        }

        static class InnerClientHttpRequestInterceptor implements ClientHttpRequestInterceptor {
            @Override
            public ClientHttpResponse intercept(HttpRequest request, byte[] body, ClientHttpRequestExecution execution) throws IOException {
                if (!request.getHeaders().containsKey(SecurityConstants.FROM_SOURCE)) {
                    request.getHeaders().set(SecurityConstants.FROM_SOURCE, SecurityConstants.INNER);
                }
                return execution.execute(request, body);
            }
        }
    }
}
