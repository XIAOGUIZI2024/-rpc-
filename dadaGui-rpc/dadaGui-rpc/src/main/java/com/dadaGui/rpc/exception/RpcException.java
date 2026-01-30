package com.dadaGui.rpc.exception;

/**
 * RPC自定义异常类
 */
public class RpcException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    /**
     * 错误码
     */
    private final RpcErrorCode errorCode;

    /**
     * 构造方法 - 仅错误码
     */
    public RpcException(RpcErrorCode errorCode) {
        super(errorCode.getMessage());
        this.errorCode = errorCode;
    }

    /**
     * 构造方法 - 错误码和详细消息
     */
    public RpcException(RpcErrorCode errorCode, String detailMessage) {
        super(errorCode.getMessage() + ": " + detailMessage);
        this.errorCode = errorCode;
    }

    /**
     * 构造方法 - 错误码和原因
     */
    public RpcException(RpcErrorCode errorCode, Throwable cause) {
        super(errorCode.getMessage(), cause);
        this.errorCode = errorCode;
    }

    /**
     * 构造方法 - 错误码、详细消息和原因
     */
    public RpcException(RpcErrorCode errorCode, String detailMessage, Throwable cause) {
        super(errorCode.getMessage() + ": " + detailMessage, cause);
        this.errorCode = errorCode;
    }

    /**
     * 获取错误码
     */
    public RpcErrorCode getErrorCode() {
        return errorCode;
    }

    /**
     * 获取错误码数值
     */
    public int getErrorCodeValue() {
        return errorCode.getCode();
    }

    @Override
    public String toString() {
        return errorCode.toString();
    }
}