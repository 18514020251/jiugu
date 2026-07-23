package com.zk.jiugu.common.response;

import com.zk.jiugu.common.exception.ErrorCodeEnum;
import com.zk.jiugu.common.exception.IErrorCode;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 统一返回类型
 *
 * @author 昭兮
 * @version 1.0
 * @date 2026-07-23 15:41
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Result<T> {
    /* 状态码 */
    private Integer code;
    /* 描述信息 */
    private String msg;
    /* 返回对象 */
    @SuppressWarnings("java:S1948")
    private T data;


    /* 带对象的成功情况 */
    public static <T> Result<T> success(T data) {
        return new Result<>(ErrorCodeEnum.SUCCESS.getCode(), ErrorCodeEnum.SUCCESS.getMsg(), data);
    }

    /* 返回null的成功情况 */
    public static <T> Result<T> success(){
        return success(null);
    }

    /* 返回失败情况 */
    public static <T> Result<T> fail(ErrorCodeEnum error){
        return new Result<>(error.getCode(),error.getMsg(),null);
    }

    /* 返回失败情况，支持自定义错误信息 */
    public static <T> Result<T> fail(ErrorCodeEnum error, String errmsg){
        return new Result<>(error.getCode(),errmsg,null);
    }

    public static <T> Result<T> fail(Integer errorCode, String errmsg){
        return new Result<>(errorCode,errmsg,null);
    }

    /* 返回失败情况(适配全局异常处理器) */
    public static <T> Result<T> fail(IErrorCode error){
        return new Result<>(error.getCode(),error.getMsg(),null);
    }

    /* 返回失败情况,支持自定义错误信息(适配全局异常处理器) */
    public static <T> Result<T> fail(IErrorCode error, String errmsg){
        return new Result<>(error.getCode(),errmsg,null);
    }
}
