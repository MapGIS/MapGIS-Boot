package com.zondy.mapgis.common.core.utils;

import cn.hutool.core.util.StrUtil;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.zondy.mapgis.common.core.constant.Constants;
import com.zondy.mapgis.common.core.text.Convert;
import com.zondy.mapgis.common.core.utils.spring.SpringUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.lang.Nullable;
import org.springframework.util.LinkedCaseInsensitiveMap;
import org.springframework.web.context.request.RequestAttributes;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.ServletRequest;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.*;

/**
 * 客户端工具类
 *
 * @author xiongbo
 * @since 2022/3/15 18:00
 */
@Slf4j
public class ServletUtils {
    /**
     * 获取String参数
     */
    public static String getParameter(String name) {
        return getRequest().getParameter(name);
    }

    /**
     * 获取String参数
     */
    public static String getParameter(String name, String defaultValue) {
        return Convert.toStr(getRequest().getParameter(name), defaultValue);
    }

    /**
     * 获取Integer参数
     */
    public static Integer getParameterToInt(String name) {
        return Convert.toInt(getRequest().getParameter(name));
    }

    /**
     * 获取Integer参数
     */
    public static Integer getParameterToInt(String name, Integer defaultValue) {
        return Convert.toInt(getRequest().getParameter(name), defaultValue);
    }

    /**
     * 获取Boolean参数
     */
    public static Boolean getParameterToBool(String name) {
        return Convert.toBool(getRequest().getParameter(name));
    }

    /**
     * 获取Boolean参数
     */
    public static Boolean getParameterToBool(String name, Boolean defaultValue) {
        return Convert.toBool(getRequest().getParameter(name), defaultValue);
    }

    /**
     * 获得所有请求参数
     *
     * @param request 请求对象{@link ServletRequest}
     * @return Map
     */
    public static Map<String, String[]> getParams(ServletRequest request) {
        final Map<String, String[]> map = request.getParameterMap();
        return Collections.unmodifiableMap(map);
    }

    /**
     * 获得所有请求参数
     *
     * @param request 请求对象{@link ServletRequest}
     * @return Map
     */
    public static Map<String, String> getParamMap(ServletRequest request) {
        Map<String, String> params = new HashMap<>();
        for (Map.Entry<String, String[]> entry : getParams(request).entrySet()) {
            params.put(entry.getKey(), StringUtils.join(entry.getValue(), ","));
        }
        return params;
    }

    /**
     * 获取request
     */
    public static HttpServletRequest getRequest() {
        try {
            return getRequestAttributes().getRequest();
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * 获取response
     */
    public static HttpServletResponse getResponse() {
        try {
            return getRequestAttributes().getResponse();
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * 获取session
     */
    public static HttpSession getSession() {
        return getRequest().getSession();
    }

    public static ServletRequestAttributes getRequestAttributes() {
        try {
            RequestAttributes attributes = RequestContextHolder.getRequestAttributes();
            return (ServletRequestAttributes) attributes;
        } catch (Exception e) {
            return null;
        }
    }

    public static String getHeader(HttpServletRequest request, String name) {
        String value = request.getHeader(name);
        if (StringUtils.isEmpty(value)) {
            return StringUtils.EMPTY;
        }
        return urlDecode(value);
    }

    public static Map<String, String> getHeaders(HttpServletRequest request) {
        Map<String, String> map = new LinkedCaseInsensitiveMap<>();
        Enumeration<String> enumeration = request.getHeaderNames();
        if (enumeration != null) {
            while (enumeration.hasMoreElements()) {
                String key = enumeration.nextElement();
                String value = request.getHeader(key);
                map.put(key, value);
            }
        }
        return map;
    }

    /**
     * 将Json字符串渲染到客户端
     *
     * @param response 渲染对象
     * @param string   待渲染的字符串
     * @return null
     */
    public static void renderString(HttpServletResponse response, String string) {
        try {
            response.setStatus(200);
            response.setContentType("application/json");
            response.setCharacterEncoding("utf-8");
            response.getWriter().print(string);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * 将Json字符串渲染到客户端
     *
     * @param response 渲染对象
     * @param status   状态码
     * @param string   待渲染的字符串
     * @return null
     */
    public static void renderString(HttpServletResponse response, int status, String string) {
        try {
            response.setStatus(status);
            response.setContentType("application/json");
            response.setCharacterEncoding("utf-8");
            response.getWriter().print(string);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * 将Json对象渲染到客户端
     *
     * @param response 渲染对象
     * @param jsonObj  待渲染的Json对象
     * @return null
     */
    public static void renderJson(HttpServletResponse response, @Nullable Object jsonObj) throws JsonProcessingException {
        ObjectMapper o = SpringUtils.getBean(ObjectMapper.class);
        String jsonText = o.writeValueAsString(jsonObj);
        if (jsonText != null) {
            renderText(response, jsonText, "application/json");
        }
    }

    /**
     * 将Json文本渲染到客户端
     *
     * @param response 渲染对象
     * @param jsonText 待渲染的Json文本
     * @return null
     */
    public static void renderJson(HttpServletResponse response, @Nullable String jsonText) {
        if (jsonText != null) {
            renderText(response, jsonText, "application/json");
        }
    }

    /**
     * 将文本渲染到客户端
     *
     * @param response    渲染对象
     * @param text        待渲染的文本
     * @param contentType 内容类型
     * @return null
     */
    public static void renderText(HttpServletResponse response, String text, String contentType) {
        response.setCharacterEncoding("UTF-8");
        response.setContentType(contentType);

        try (PrintWriter out = response.getWriter()) {
            out.append(text);
        } catch (IOException e) {
            log.error(e.getMessage(), e);
        }
    }

    /**
     * 是否是Ajax异步请求
     *
     * @param request
     */
    public static boolean isAjaxRequest(HttpServletRequest request) {
        String accept = request.getHeader("accept");
        if (accept != null && accept.contains("application/json")) {
            return true;
        }

        String xRequestedWith = request.getHeader("X-Requested-With");
        if (xRequestedWith != null && xRequestedWith.contains("XMLHttpRequest")) {
            return true;
        }

        String uri = request.getRequestURI();
        if (StringUtils.inStringIgnoreCase(uri, ".json", ".xml")) {
            return true;
        }

        String ajax = request.getParameter("__ajax");
        return StringUtils.inStringIgnoreCase(ajax, "json", "xml");
    }

    /**
     * 内容编码
     *
     * @param str 内容
     * @return 编码后的内容
     */
    public static String urlEncode(String str) {
        try {
            return URLEncoder.encode(str, Constants.UTF8);
        } catch (UnsupportedEncodingException e) {
            return StringUtils.EMPTY;
        }
    }

    /**
     * 内容解码
     *
     * @param str 内容
     * @return 解码后的内容
     */
    public static String urlDecode(String str) {
        try {
            return URLDecoder.decode(str, Constants.UTF8);
        } catch (UnsupportedEncodingException e) {
            return StringUtils.EMPTY;
        }
    }

    /**
     * 返回服务器的基地址，格式为 http[s]://ip:port
     *
     * @return 服务器的基地址
     */
    public static String getServerAddress() {
        return getServerAddress(null);
    }

    /**
     * 获取服务基地址
     * 支持代理服务器识别代理前的服务基地址
     * 老的代理头：X-Forwarded-Proto/X-Forwarded-Host，从X-Forwarded-Proto中获取代理前的协议，从X-Forwarded-Host中获取代理前的Host地址，
     * 需要在nginx中配置
     * <pre>{@code
     *   proxy_set_header X-Forwarded-Proto $scheme;
     *   proxy_set_header X-Forwarded-Host $host:$server_port;
     *   #或直接设置Host头
     *   proxy_set_header Host $host:$server_port;
     * }
     * </pre>
     * 新的代理头 Forwarded ，格式为 Forwarded: by=_HOST;for=_ADDR;host=_HOST;proto=_PROTO 多个用逗号分隔
     * 参考 {@code https://developer.mozilla.org/zh-CN/docs/Web/HTTP/Headers/Forwarded }
     *
     * @param request 请求对象
     * @return 服务器基地址
     */
    public static String getServerAddress(HttpServletRequest request) {
        if (request == null) {
            request = getRequest();
        }
        if (request != null) {
            String forwarded = request.getHeader("Forwarded");
            if (StrUtil.isNotBlank(forwarded)) {
                Map<String, String> pairs = new HashMap<>();
                Arrays.stream(forwarded.split(",")[0].split(";")).map(String::trim).forEach(t -> {
                    if (t.contains("=")) {
                        String[] kv = t.split("=");
                        pairs.put(kv[0], kv[1]);
                    }
                });
                String forwardHost = pairs.get("host");
                String forwardProto = pairs.get("proto");
                if (StrUtil.isNotBlank(forwardHost)) {
                    return StrUtil.emptyToDefault(forwardProto, "http") + "://" + forwardHost;
                }
            } else {
                String forwardHost = request.getHeader("X-Forwarded-Host");
                if (StrUtil.isNotBlank(forwardHost)) {
                    return StrUtil.emptyToDefault(request.getHeader("X-Forwarded-Proto"), "http") + "://" + forwardHost;
                }
            }
            //可能仅设置了X-Forwarded-Proto
            return StrUtil.emptyToDefault(request.getHeader("X-Forwarded-Proto"), request.getScheme()) + "://" + request.getServerName() + ":" + request.getServerPort();
        }
        return null;
    }

    /**
     * 获取请求全路径
     *
     * @return 请求全路径
     */
    public static String getRequestURL() {
        HttpServletRequest request = getRequest();
        if (request != null) {
            return request.getRequestURL().toString();
        }
        return null;
    }
}
