package com.kahakry.flame.common.exception;

import lombok.Getter;

/**
 * 系统异常
 *
 * @author kahakry
 * @date 2026-01-21 23:21:32
 */
public class SystemException extends RuntimeException {

    @Getter
    private final String errorCode;

    public SystemException(String message) {
        super(message);
        this.errorCode = "500";
    }

    public SystemException(String errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
    }

    public SystemException(String errorCode, String message, Throwable cause) {
        super(message, cause);
        this.errorCode = errorCode;
    }

    public SystemException(String message, Throwable cause) {
        super(message, cause);
        this.errorCode = "500";
    }

    public String getErrorMsg() {
        return getMessage();
    }
}
