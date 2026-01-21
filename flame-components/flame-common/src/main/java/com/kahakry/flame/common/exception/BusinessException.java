package com.kahakry.flame.common.exception;

import lombok.Getter;

/**
 * 业务异常
 *
 * @author kahakry
 * @date 2026-01-21 23:21:32
 */
public class BusinessException extends RuntimeException {

    @Getter
    private final String errorCode;

    public BusinessException(String message) {
        super(message);
        this.errorCode = "600";
    }

    public BusinessException(String errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
    }

    public BusinessException(String errorCode, String message, Throwable cause) {
        super(message, cause);
        this.errorCode = errorCode;
    }

    public BusinessException(String message, Throwable cause) {
        super(message, cause);
        this.errorCode = "600";
    }

    public String getErrorMsg() {
        return getMessage();
    }
}
