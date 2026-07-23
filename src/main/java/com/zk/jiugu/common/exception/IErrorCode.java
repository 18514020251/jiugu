package com.zk.jiugu.common.exception;

import org.springframework.http.HttpStatus;

/**
 * 操作错误码接口
 *
 * @author 昭兮
 * @version 1.0
 * @date 2026-07-23 15:55
 */
public interface IErrorCode {

    Integer getCode();

    String getMsg();

    HttpStatus getHttpStatus();
}
