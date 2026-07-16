package com.linxian.common;

import lombok.Getter;

/**
 * 业务错误码枚举。
 * 规范：4xx 客户端错误，5xx 服务端错误，10xx 业务逻辑错误。
 */
@Getter
public enum ErrorCode {

    // ---- 系统级 ----
    SUCCESS(200, "操作成功"),
    BAD_REQUEST(400, "请求参数错误"),
    UNAUTHORIZED(401, "未授权，请先登录"),
    FORBIDDEN(403, "无权限访问"),
    NOT_FOUND(404, "资源不存在"),
    METHOD_NOT_ALLOWED(405, "请求方法不支持"),
    INTERNAL_ERROR(500, "服务器内部错误"),

    // ---- 参数校验 ----
    PARAM_MISSING(1001, "缺少必填参数"),
    PARAM_INVALID(1002, "参数格式不正确"),
    PARAM_TYPE_ERROR(1003, "参数类型错误"),

    // ---- 数据操作 ----
    DATA_NOT_FOUND(2001, "数据不存在"),
    DATA_DUPLICATE(2002, "数据已存在，请勿重复操作"),
    DATA_UPDATE_FAIL(2003, "数据更新失败"),

    // ---- 限流/降级 ----
    RATE_LIMIT(3001, "请求过于频繁，请稍后再试"),
    SERVICE_DEGRADE(3002, "服务暂时不可用，请稍后再试");

    private final int code;
    private final String message;

    ErrorCode(int code, String message) {
        this.code = code;
        this.message = message;
    }
}
