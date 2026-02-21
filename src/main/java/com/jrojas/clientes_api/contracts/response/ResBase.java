package com.jrojas.clientes_api.contracts.response;

public class ResBase<T> {

    private boolean success;
    private String message;
    private T data;

    public ResBase() {}

    public ResBase(boolean success, String message, T data) {
        this.success = success;
        this.message = message;
        this.data = data;
    }

    public static <T> ResBase<T> ok(String message, T data) {
        return new ResBase<>(true, message, data);
    }

    public static <T> ResBase<T> error(String message) {
        return new ResBase<>(false, message, null);
    }

    public boolean isSuccess() { return success; }
    public String getMessage() { return message; }
    public T getData() { return data; }

    public void setSuccess(boolean success) { this.success = success; }
    public void setMessage(String message) { this.message = message; }
    public void setData(T data) { this.data = data; }
}
