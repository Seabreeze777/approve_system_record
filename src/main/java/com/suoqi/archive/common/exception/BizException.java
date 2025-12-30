package com.suoqi.archive.common.exception;

import lombok.Getter;

/**
 * 业务异常
 *
 * @author shf
 * @since 2025-12-26
 */
@Getter
public class BizException extends RuntimeException {

    private final Integer code;

    public BizException(String message) {
        super(message);
        this.code = 500;
    }

    public BizException(Integer code, String message) {
        super(message);
        this.code = code;
    }
}
