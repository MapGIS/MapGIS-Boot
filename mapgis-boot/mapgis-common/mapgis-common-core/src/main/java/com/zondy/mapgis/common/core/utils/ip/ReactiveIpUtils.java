package com.zondy.mapgis.common.core.utils.ip;

import cn.hutool.core.net.NetUtil;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.StrUtil;
import org.springframework.http.server.reactive.ServerHttpRequest;

/**
 * Created on 2024/7/16
 *
 * @author Chelsea
 */
public class ReactiveIpUtils {
    public static String getClientIp(ServerHttpRequest request, String... otherHeaderNames) {
        String[] headers = new String[]{"X-Forwarded-For", "X-Real-IP", "Proxy-Client-IP", "WL-Proxy-Client-IP", "HTTP_CLIENT_IP", "HTTP_X_FORWARDED_FOR"};
        if (ArrayUtil.isNotEmpty(otherHeaderNames)) {
            headers = ArrayUtil.addAll(headers, otherHeaderNames);
        }

        return getClientIpByHeader(request, headers);
    }

    public static String getClientIpByHeader(ServerHttpRequest request, String... headerNames) {
        String[] var3 = headerNames;
        int var4 = headerNames.length;

        String ip;
        for (int var5 = 0; var5 < var4; ++var5) {
            String header = var3[var5];
            ip = request.getHeaders().getFirst(header);
            if (!NetUtil.isUnknown(ip)) {
                return normalize(NetUtil.getMultistageReverseProxyIp(ip));
            }
        }
        if (request.getRemoteAddress() != null && request.getRemoteAddress().getAddress() != null) {
            ip = request.getRemoteAddress().getAddress().getHostAddress();
            return normalize(NetUtil.getMultistageReverseProxyIp(ip));
        }
        return "";
    }

    /**
     * ip写法标准化，比如127.0.0.1的ip有多种表达方法
     */
    @SuppressWarnings("JavaExistingMethodCanBeUsed")
    public static String normalize(String ip) {
        if (StrUtil.isNotBlank(ip) && ("0:0:0:0:0:0:0:1".equals(ip) || "localhost".equals(ip))) {
            return "127.0.0.1";
        }
        return ip;
    }
}
