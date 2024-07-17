package com.zondy.mapgis.common.core.exception.web;

import com.zondy.mapgis.common.core.constant.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

/**
 * 服务器内部错误异常
 * 推荐使用 ServerErrorException
 *
 * @author Chelsea
 * @since 2023/1/10 15:21
 */
public class InternalServerErrorException extends ResponseStatusException {
    public InternalServerErrorException() {
        this(null);
    }

    public InternalServerErrorException(final String message) {
        this(message, null);
    }

    public InternalServerErrorException(final String message, final Throwable cause) {
        super(HttpStatus.ERROR, message, cause);
    }
}
