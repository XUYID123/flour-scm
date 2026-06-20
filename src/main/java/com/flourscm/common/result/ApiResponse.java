package com.flourscm.common.result;

import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * 统一接口返回结构。
 * <p>
 * 这样设计的目的，是让管理端、用户端、后续小程序端都按同一响应契约解析结果，
 * 避免每个接口各自返回不同字段，导致前后端联调和异常处理变得混乱。
 *
 * @param <T> 响应数据类型
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public final class ApiResponse<T> {

    private static final String SUCCESS_CODE = "SUCCESS";
    private static final String DEFAULT_SUCCESS_MESSAGE = "操作成功";
    private static final String DEFAULT_ERROR_CODE = "BIZ_ERROR";
    private static final String DEFAULT_ERROR_MESSAGE = "操作失败";

    private final boolean success;
    private final String code;
    private final String message;
    private final T data;

    private ApiResponse(boolean success, String code, String message, T data) {
        this.success = success;
        this.code = code;
        this.message = message;
        this.data = data;
    }

    public boolean isSuccess() {
        return success;
    }

    public String getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }

    public T getData() {
        return data;
    }

    /**
     * 返回一个带数据的成功结果。
     */
    public static <T> ApiResponse<T> success(T data) {
        return new ApiResponse<>(true, SUCCESS_CODE, DEFAULT_SUCCESS_MESSAGE, data);
    }

    /**
     * 返回一个不带数据的成功结果。
     */
    public static <T> ApiResponse<T> success() {
        return new ApiResponse<>(true, SUCCESS_CODE, DEFAULT_SUCCESS_MESSAGE, null);
    }

    /**
     * 返回一个自定义提示语的成功结果。
     */
    public static <T> ApiResponse<T> success(String message, T data) {
        return new ApiResponse<>(true, SUCCESS_CODE, message, data);
    }

    /**
     * 返回一个默认错误结果。
     */
    public static <T> ApiResponse<T> fail() {
        return new ApiResponse<>(false, DEFAULT_ERROR_CODE, DEFAULT_ERROR_MESSAGE, null);
    }

    /**
     * 返回一个自定义错误码与提示语的错误结果。
     */
    public static <T> ApiResponse<T> fail(String code, String message) {
        return new ApiResponse<>(false, code, message, null);
    }

    /**
     * 返回一个带数据的错误结果，适合字段级校验或业务补充说明场景。
     */
    public static <T> ApiResponse<T> fail(String code, String message, T data) {
        return new ApiResponse<>(false, code, message, data);
    }
}
