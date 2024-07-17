package com.zondy.mapgis.common.core.exception.web;

import com.zondy.mapgis.common.core.constant.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

/**
 * 错误请求异常
 * 推荐使用ServerWebInputException
 *
 * @author Chelsea
 * @since 2023/1/10 15:24
 */
public class BadRequestException extends ResponseStatusException {
    public BadRequestException() {
        this(null);
    }

    public BadRequestException(final String message) {
        this(message, null);
    }

    public BadRequestException(final String message, final Throwable cause) {
        super(HttpStatus.BAD_REQUEST, message, cause);
    }
}

