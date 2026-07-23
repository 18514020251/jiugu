package com.zk.jiugu.common.exception;

import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;

/**
 * 业务异常
 *
 * @author 昭兮
 * @version 1.0
 * @date 2026-07-23 16:07
 */
@Getter
@Slf4j
public class BusinessException extends RuntimeException {

    private final int code;
    private final HttpStatus httpStatus;

    /* 只传错误类型枚举调用 */
    public BusinessException(IErrorCode errorCode) {
        super(errorCode.getMsg());
        this.code = errorCode.getCode();
    }

    /* 传错误类型枚举及自定义错误信息调用 */
    public BusinessException(IErrorCode errorCode, String message) {
        super(message);
        this.code = errorCode.getCode();
    }

    /**
     * 根据错误码获取对应的 HttpStatus
     * 适配全局异常处理器中调用 exception.getHttpStatus()
     */
    public HttpStatus getHttpStatus() {
        try {
            HttpStatus status = HttpStatus.valueOf(code);
            if (status.is4xxClientError() || status.is5xxServerError()) {
                return status;
            }
        } catch (IllegalArgumentException e) {
            // 记录警告日志，方便追踪非标准状态码
            log.warn("非标准HTTP状态码: {}, 将使用500兜底", code, e);
        }
        return HttpStatus.INTERNAL_SERVER_ERROR;
    }

}
