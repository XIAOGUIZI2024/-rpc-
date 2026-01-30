package com.dadaGui.rpc.exception;

import lombok.Getter;

/**
 * RPC异常错误码枚举类
 */
@Getter
public enum RpcErrorCode {

    // 通用错误
    SUCCESS(200, "成功"),
    UNKNOWN_ERROR(500, "未知错误"),
    SERVICE_NOT_FOUND(404, "服务未找到"),
    SERVICE_UNAVAILABLE(503, "服务不可用"),

    // 网络相关错误
    NETWORK_ERROR(1001, "网络连接错误"),
    CONNECTION_TIMEOUT(1002, "连接超时"),
    READ_TIMEOUT(1003, "读取超时"),
    SEND_REQUEST_ERROR(1004, "发送请求失败"),
    RECEIVE_RESPONSE_ERROR(1005, "接收响应失败"),

    // 序列化相关错误
    SERIALIZE_ERROR(2001, "序列化失败"),
    DESERIALIZE_ERROR(2002, "反序列化失败"),
    SERIALIZE_TYPE_NOT_SUPPORT(2003, "序列化类型不支持"),

    // 协议相关错误
    PROTOCOL_ERROR(3001, "协议错误"),
    INVALID_REQUEST(3002, "无效请求"),
    INVALID_RESPONSE(3003, "无效响应"),
    VERSION_NOT_SUPPORT(3004, "协议版本不支持"),

    // 服务相关错误
    SERVICE_INVOCATION_ERROR(4001, "服务调用失败"),
    METHOD_NOT_FOUND(4002, "方法未找到"),
    PARAMETER_ERROR(4003, "参数错误"),
    PARAMETER_TYPE_MISMATCH(4004, "参数类型不匹配"),
    PARAMETER_COUNT_MISMATCH(4005, "参数数量不匹配"),

    // 配置相关错误
    CONFIG_ERROR(5001, "配置错误"),
    REGISTRY_ERROR(5002, "注册中心错误"),
    LOAD_BALANCER_ERROR(5003, "负载均衡错误"),

    // 权限相关错误
    AUTHENTICATION_FAILED(6001, "认证失败"),
    AUTHORIZATION_FAILED(6002, "授权失败"),
    RATE_LIMIT_EXCEEDED(6003, "超过限流阈值"),

    // 线程相关错误
    THREAD_POOL_EXHAUSTED(7001, "线程池已满"),
    THREAD_INTERRUPTED(7002, "线程被中断");

    private final int code;
    private final String message;

    RpcErrorCode(int code, String message) {
        this.code = code;
        this.message = message;
    }

    public int getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }

    /**
     * 根据错误码查找对应的枚举
     */
    public static RpcErrorCode fromCode(int code) {
        for (RpcErrorCode errorCode : RpcErrorCode.values()) {
            if (errorCode.getCode() == code) {
                return errorCode;
            }
        }
        return UNKNOWN_ERROR;
    }

    /**
     * 根据名称查找对应的枚举
     */
    public static RpcErrorCode fromName(String name) {
        try {
            return RpcErrorCode.valueOf(name);
        } catch (IllegalArgumentException e) {
            return UNKNOWN_ERROR;
        }
    }

    @Override
    public String toString() {
        return "RpcErrorCode{" +
                "code=" + code +
                ", message='" + message + '\'' +
                '}';
    }

    /**
     * 获取完整的错误信息
     */
    public String getFullMessage() {
        return "[" + code + "] " + message;
    }
}