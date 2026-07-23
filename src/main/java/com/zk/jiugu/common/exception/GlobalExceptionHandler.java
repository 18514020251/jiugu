package com.zk.jiugu.common.exception;

import com.zk.jiugu.common.response.Result;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataAccessException;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.http.converter.HttpMessageNotWritableException;
import org.springframework.util.StringUtils;
import org.springframework.validation.BindException;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;
import org.springframework.web.HttpMediaTypeNotSupportedException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingRequestHeaderException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.HandlerMethodValidationException;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.NoHandlerFoundException;
import org.springframework.web.servlet.resource.NoResourceFoundException;
import cn.dev33.satoken.exception.NotLoginException;
import cn.dev33.satoken.exception.NotPermissionException;
import cn.dev33.satoken.exception.NotRoleException;

import java.util.Arrays;

/**
 * 全局异常处理器
 *
 * @author 昭兮
 * @version 1.0
 * @date 2026-07-23 16:09
 */
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * 处理业务异常
     * <p>捕获业务逻辑层抛出的BusinessException，返回业务错误码和提示信息</p>
     *
     * @param exception 业务异常对象，包含错误码、错误信息和HTTP状态码
     * @param request   HTTP请求对象，用于记录请求方法和URI
     * @return 包含错误码和错误信息的标准化响应实体
     */
    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<Result<Void>> handleBusinessException(
            BusinessException exception,
            HttpServletRequest request) {

        log.warn("业务异常，method={}, uri={}, code={}, message={}",
                request.getMethod(), request.getRequestURI(),
                exception.getCode(), exception.getMessage());

        return ResponseEntity.status(exception.getHttpStatus())
                .body(Result.fail(exception.getCode(), exception.getMessage()));
    }

    /**
     * 处理方法参数校验失败异常
     * <p>处理使用@Valid注解校验请求体对象时产生的校验失败异常</p>
     * <p>适用场景：@RequestBody标注的请求体参数校验失败</p>
     *
     * @param exception 方法参数校验异常对象
     * @param request   HTTP请求对象
     * @return 参数错误响应实体
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Result<Void>> handleMethodArgumentNotValidException(
            MethodArgumentNotValidException exception,
            HttpServletRequest request) {

        String message = getFirstValidationMessage(exception.getBindingResult());
        log.warn("请求对象校验失败，method={}, uri={}, message={}",
                request.getMethod(), request.getRequestURI(), message);
        return fail(ErrorCodeEnum.PARAM_INVALID, message);
    }

    /**
     * 处理参数绑定失败异常
     * <p>处理使用@ModelAttribute或表单提交时参数绑定到对象失败的情况</p>
     *
     * @param exception 参数绑定异常对象
     * @param request   HTTP请求对象
     * @return 参数错误响应实体
     */
    @ExceptionHandler(BindException.class)
    public ResponseEntity<Result<Void>> handleBindException(
            BindException exception,
            HttpServletRequest request) {

        String message = getFirstValidationMessage(exception.getBindingResult());
        log.warn("参数绑定失败，method={}, uri={}, message={}",
                request.getMethod(), request.getRequestURI(), message);
        return fail(ErrorCodeEnum.PARAM_INVALID, message);
    }

    /**
     * 处理方法级别参数校验失败异常
     * <p>处理Spring 6.0+版本中@Validated注解在方法参数上校验失败的异常</p>
     * <p>适用场景：Controller方法参数直接使用@Validated校验</p>
     *
     * @param exception 方法参数校验异常对象
     * @param request   HTTP请求对象
     * @return 参数错误响应实体
     */
    @ExceptionHandler(HandlerMethodValidationException.class)
    public ResponseEntity<Result<Void>> handleHandlerMethodValidationException(
            HandlerMethodValidationException exception,
            HttpServletRequest request) {

        log.warn("方法参数校验失败，method={}, uri={}, message={}",
                request.getMethod(), request.getRequestURI(), exception.getMessage());
        return fail(ErrorCodeEnum.PARAM_INVALID);
    }

    /**
     * 处理约束校验异常
     * <p>处理方法参数或字段上的校验注解（如@NotNull、@Size等）校验失败的异常</p>
     * <p>适用场景：Controller方法参数直接使用@Validated + 校验注解</p>
     *
     * @param exception 约束校验异常对象，包含所有校验失败的详细信息
     * @param request   HTTP请求对象
     * @return 参数错误响应实体
     */
    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<Result<Void>> handleConstraintViolationException(
            ConstraintViolationException exception,
            HttpServletRequest request) {

        String message = exception.getConstraintViolations().stream()
                .map(ConstraintViolation::getMessage)
                .filter(StringUtils::hasText)
                .findFirst()
                .orElse(ErrorCodeEnum.PARAM_INVALID.getMsg());

        log.warn("约束校验失败，method={}, uri={}, message={}",
                request.getMethod(), request.getRequestURI(), message);
        return fail(ErrorCodeEnum.PARAM_INVALID, message);
    }

    /**
     * 处理缺少请求参数异常
     * <p>处理使用@RequestParam标注的必填参数缺失时抛出的异常</p>
     *
     * @param exception 缺少请求参数异常对象
     * @param request   HTTP请求对象
     * @return 参数错误响应实体
     */
    @ExceptionHandler(MissingServletRequestParameterException.class)
    public ResponseEntity<Result<Void>> handleMissingServletRequestParameterException(
            MissingServletRequestParameterException exception,
            HttpServletRequest request) {

        String message = "缺少必填参数：" + exception.getParameterName();
        log.warn("缺少请求参数，method={}, uri={}, parameter={}",
                request.getMethod(), request.getRequestURI(), exception.getParameterName());
        return fail(ErrorCodeEnum.PARAM_INVALID, message);
    }

    /**
     * 处理缺少请求头异常
     * <p>处理使用@RequestHeader标注的必填请求头缺失时抛出的异常</p>
     *
     * @param exception 缺少请求头异常对象
     * @param request   HTTP请求对象
     * @return 参数错误响应实体
     */
    @ExceptionHandler(MissingRequestHeaderException.class)
    public ResponseEntity<Result<Void>> handleMissingRequestHeaderException(
            MissingRequestHeaderException exception,
            HttpServletRequest request) {

        String message = "缺少必填请求头：" + exception.getHeaderName();
        log.warn("缺少请求头，method={}, uri={}, header={}",
                request.getMethod(), request.getRequestURI(), exception.getHeaderName());
        return fail(ErrorCodeEnum.PARAM_INVALID, message);
    }

    /**
     * 处理方法参数类型不匹配异常
     * <p>处理请求参数类型与Controller方法参数类型不一致时抛出的异常</p>
     * <p>例如：请求参数为"abc"但方法参数类型为Integer</p>
     *
     * @param exception 参数类型不匹配异常对象
     * @param request   HTTP请求对象
     * @return 参数错误响应实体
     */
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<Result<Void>> handleMethodArgumentTypeMismatchException(
            MethodArgumentTypeMismatchException exception,
            HttpServletRequest request) {

        String requiredType = exception.getRequiredType() == null
                ? "正确类型"
                : exception.getRequiredType().getSimpleName();
        String message = String.format("参数 %s 类型错误，应为 %s", exception.getName(), requiredType);

        log.warn("参数类型转换失败，method={}, uri={}, parameter={}, value={}, requiredType={}",
                request.getMethod(), request.getRequestURI(), exception.getName(),
                exception.getValue(), requiredType);
        return fail(ErrorCodeEnum.PARAM_INVALID, message);
    }

    /**
     * 处理 Sa-Token 未登录异常。
     *
     * 包括：
     * 1. 未携带 Token
     * 2. Token 无效
     * 3. Token 已过期
     * 4. 账号被顶下线
     * 5. 账号被踢下线
     */
    @ExceptionHandler(NotLoginException.class)
    public ResponseEntity<Result<Void>> handleNotLoginException(
            NotLoginException exception,
            HttpServletRequest request) {

        log.warn(
                "登录认证失败，method={}, uri={}, type={}, message={}",
                request.getMethod(),
                request.getRequestURI(),
                exception.getType(),
                exception.getMessage()
        );

        return fail(ErrorCodeEnum.UNAUTHORIZED);
    }

    /**
     * 处理 Sa-Token 权限不足异常。
     */
    @ExceptionHandler(NotPermissionException.class)
    public ResponseEntity<Result<Void>> handleNotPermissionException(
            NotPermissionException exception,
            HttpServletRequest request) {

        log.warn(
                "权限认证失败，method={}, uri={}, permission={}, message={}",
                request.getMethod(),
                request.getRequestURI(),
                exception.getPermission(),
                exception.getMessage()
        );

        return fail(ErrorCodeEnum.FORBIDDEN);
    }

    /**
     * 处理 Sa-Token 角色不足异常。
     */
    @ExceptionHandler(NotRoleException.class)
    public ResponseEntity<Result<Void>> handleNotRoleException(
            NotRoleException exception,
            HttpServletRequest request) {

        log.warn(
                "角色认证失败，method={}, uri={}, role={}, message={}",
                request.getMethod(),
                request.getRequestURI(),
                exception.getRole(),
                exception.getMessage()
        );

        return fail(ErrorCodeEnum.FORBIDDEN);
    }

    /**
     * 处理请求体无法读取异常
     * <p>处理请求体格式错误、JSON解析失败或请求体为空时抛出的异常</p>
     * <p>常见场景：请求体JSON格式错误、字段类型不匹配等</p>
     *
     * @param exception 请求体读取异常对象
     * @param request   HTTP请求对象
     * @return 参数错误响应实体
     */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Result<Void>> handleHttpMessageNotReadableException(
            HttpMessageNotReadableException exception,
            HttpServletRequest request) {

        log.warn("请求体无法读取，method={}, uri={}, exceptionType={}",
                request.getMethod(), request.getRequestURI(), exception.getClass().getSimpleName());
        return fail(ErrorCodeEnum.PARAM_INVALID, "请求体缺失或数据格式错误");
    }

    /**
     * 处理请求方法不支持异常
     * <p>处理请求的HTTP方法（GET/POST/PUT等）与Controller支持的请求方法不匹配时抛出的异常</p>
     *
     * @param exception 请求方法不支持异常对象
     * @param request   HTTP请求对象
     * @return 方法不允许错误响应实体
     */
    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<Result<Void>> handleHttpRequestMethodNotSupportedException(
            HttpRequestMethodNotSupportedException exception,
            HttpServletRequest request) {

        String supportedMethods = exception.getSupportedHttpMethods() == null
                ? ""
                : Arrays.toString(exception.getSupportedHttpMethods().toArray());
        String message = StringUtils.hasText(supportedMethods)
                ? String.format("不支持 %s 请求，支持的请求方式为：%s", exception.getMethod(), supportedMethods)
                : ErrorCodeEnum.METHOD_NOT_ALLOWED.getMsg();

        log.warn("请求方式不支持，method={}, uri={}, supportedMethods={}",
                request.getMethod(), request.getRequestURI(), supportedMethods);
        return fail(ErrorCodeEnum.METHOD_NOT_ALLOWED, message);
    }

    /**
     * 处理不支持的媒体类型异常
     * <p>处理请求的Content-Type与Controller的consumes配置不匹配时抛出的异常</p>
     * <p>例如：接口要求application/json但请求使用application/xml</p>
     *
     * @param exception 媒体类型不支持异常对象
     * @param request   HTTP请求对象
     * @return 不支持的媒体类型错误响应实体
     */
    @ExceptionHandler(HttpMediaTypeNotSupportedException.class)
    public ResponseEntity<Result<Void>> handleHttpMediaTypeNotSupportedException(
            HttpMediaTypeNotSupportedException exception,
            HttpServletRequest request) {

        String message = exception.getContentType() == null
                ? ErrorCodeEnum.UNSUPPORTED_MEDIA_TYPE.getMsg()
                : "不支持请求数据类型：" + exception.getContentType();

        log.warn("请求数据类型不支持，method={}, uri={}, contentType={}",
                request.getMethod(), request.getRequestURI(), exception.getContentType());
        return fail(ErrorCodeEnum.UNSUPPORTED_MEDIA_TYPE, message);
    }

    /**
     * 处理资源不存在异常
     * <p>处理请求的接口地址或静态资源不存在时抛出的异常</p>
     * <p>包括：NoResourceFoundException（资源未找到）和NoHandlerFoundException（处理器未找到）</p>
     *
     * @param exception 资源不存在异常对象（两种异常的统一捕获）
     * @param request   HTTP请求对象
     * @return 资源未找到错误响应实体
     */
    @ExceptionHandler({NoResourceFoundException.class, NoHandlerFoundException.class})
    public ResponseEntity<Result<Void>> handleResourceNotFoundException(
            Exception exception,
            HttpServletRequest request) {

        log.warn("请求资源不存在，method={}, uri={}",
                request.getMethod(), request.getRequestURI());
        return fail(ErrorCodeEnum.NOT_FOUND, "请求的接口或资源不存在");
    }

    /**
     * 处理数据库访问异常
     * <p>处理数据库操作相关的异常，如连接失败、SQL执行错误等</p>
     * <p>记录详细错误日志以便排查数据层问题</p>
     *
     * @param exception 数据库访问异常对象
     * @param request   HTTP请求对象
     * @return 系统错误响应实体
     */
    @ExceptionHandler(DataAccessException.class)
    public ResponseEntity<Result<Void>> handleDataAccessException(
            DataAccessException exception,
            HttpServletRequest request) {

        log.error("数据库访问异常，method={}, uri={}",
                request.getMethod(), request.getRequestURI(), exception);
        return fail(ErrorCodeEnum.SYSTEM_ERROR);
    }

    /**
     * 处理响应数据序列化失败异常
     * <p>处理Controller返回对象序列化为JSON时发生的异常</p>
     * <p>常见场景：返回对象包含无法序列化的字段、循环引用等</p>
     *
     * @param exception 响应序列化异常对象
     * @param request   HTTP请求对象
     * @return 系统错误响应实体
     */
    @ExceptionHandler(HttpMessageNotWritableException.class)
    public ResponseEntity<Result<Void>> handleHttpMessageNotWritableException(
            HttpMessageNotWritableException exception,
            HttpServletRequest request) {

        log.error("响应数据序列化失败，method={}, uri={}",
                request.getMethod(), request.getRequestURI(), exception);
        return fail(ErrorCodeEnum.SYSTEM_ERROR);
    }

    /**
     * 处理未捕获的全局异常（兜底处理）
     * <p>处理所有未被上述特定异常处理器捕获的异常</p>
     * <p>记录完整异常堆栈以便排查未知问题，保证系统的健壮性</p>
     *
     * @param exception 未处理的异常对象
     * @param request   HTTP请求对象
     * @return 系统错误响应实体
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Result<Void>> handleException(
            Exception exception,
            HttpServletRequest request) {

        log.error("未处理的系统异常，method={}, uri={}, exceptionType={}",
                request.getMethod(), request.getRequestURI(), exception.getClass().getName(), exception);
        return fail(ErrorCodeEnum.SYSTEM_ERROR);
    }

    /**
     * 获取第一条校验失败信息
     * <p>从绑定结果中提取第一条有效的错误提示信息</p>
     *
     * @param bindingResult 绑定结果对象，包含所有校验错误信息
     * @return 第一条有效的错误信息，如果无有效信息则返回默认参数错误信息
     */
    private String getFirstValidationMessage(BindingResult bindingResult) {
        return bindingResult.getAllErrors().stream()
                .map(ObjectError::getDefaultMessage)
                .filter(StringUtils::hasText)
                .findFirst()
                .orElse(ErrorCodeEnum.PARAM_INVALID.getMsg());
    }

    /**
     * 构建失败响应实体（使用错误码对象）
     * <p>根据错误码对象构建标准化错误响应，自动使用错误码中的HTTP状态码和错误信息</p>
     *
     * @param errorCode 错误码枚举对象
     * @return 标准化错误响应实体
     */
    private ResponseEntity<Result<Void>> fail(IErrorCode errorCode) {
        return ResponseEntity.status(errorCode.getHttpStatus())
                .body(Result.fail(errorCode));
    }

    /**
     * 构建失败响应实体（使用错误码对象和自定义消息）
     * <p>根据错误码对象和自定义错误信息构建标准化错误响应</p>
     * <p>适用于需要自定义错误提示但错误类型明确的场景</p>
     *
     * @param errorCode 错误码枚举对象
     * @param message   自定义错误信息
     * @return 标准化错误响应实体
     */
    private ResponseEntity<Result<Void>> fail(IErrorCode errorCode, String message) {
        return ResponseEntity.status(errorCode.getHttpStatus())
                .body(Result.fail(errorCode, message));
    }
}