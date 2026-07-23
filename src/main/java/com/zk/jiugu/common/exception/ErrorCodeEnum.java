package com.zk.jiugu.common.exception;

import org.springframework.http.HttpStatus;

/**
 * 错误状态码枚举类
 *
 * @author 昭兮
 * @version 1.0
 * @date 2026-07-23 15:53
 */
public enum ErrorCodeEnum implements IErrorCode{
    SUCCESS(200, "success", HttpStatus.OK),
    PARAM_INVALID(400, "参数不合法", HttpStatus.BAD_REQUEST),
    UNAUTHORIZED(401, "未登录或登录失效", HttpStatus.UNAUTHORIZED),
    FORBIDDEN(403, "无权限访问", HttpStatus.FORBIDDEN),
    NOT_FOUND(404, "未找到该资源", HttpStatus.NOT_FOUND),
    METHOD_NOT_ALLOWED(405, "不支持当前请求方法", HttpStatus.METHOD_NOT_ALLOWED),
    UNSUPPORTED_MEDIA_TYPE(415,"请求的Content-Type头指定的媒体类型不被支持", HttpStatus.UNSUPPORTED_MEDIA_TYPE),
    REQUEST_TOO_FREQUENT(429, "请求过于频繁", HttpStatus.TOO_MANY_REQUESTS),
    BIZ_ERROR(400, "业务异常", HttpStatus.BAD_REQUEST),
    SYSTEM_ERROR(500,"系统异常",HttpStatus.INTERNAL_SERVER_ERROR);

    private final Integer code;
    private final String msg;
    private final HttpStatus httpStatus;

    ErrorCodeEnum(Integer code, String msg, HttpStatus httpStatus) {
        this.code = code;
        this.msg = msg;
        this.httpStatus = httpStatus;
    }

    @Override
    public Integer getCode() {
        return code;
    }

    @Override
    public String getMsg() {
        return msg;
    }

    @Override
    public HttpStatus getHttpStatus() {
        return httpStatus;
    }
}
