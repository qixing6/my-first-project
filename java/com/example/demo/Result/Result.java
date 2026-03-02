package com.example.demo.Result;

public class Result<T> {
    private Integer code;
    private String message;
    private T data;
    public Result(){}

    public Result(Integer code, String message, T data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }

    //快速成功返回
    public static <T> Result<T> success(T data){
        return new Result<>(200, "操作成功", data);
    }
    // 快速成功返回（自定义消息 + 数据）
    public static <T> Result<T> success(String message, T data) {
        return new Result<>(200, message, data);
    }

    // 快速失败返回
    public static <T> Result<T> fail(String message) {
        return new Result<>(500, message, null);
    }

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }
}
