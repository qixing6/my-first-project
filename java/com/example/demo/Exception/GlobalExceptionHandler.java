package com.example.demo.Exception;


import com.example.demo.Result.Result;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.sql.SQLSyntaxErrorException;

// 核心注解：拦截所有 RestController 的异常，且返回 JSON
@RestControllerAdvice
public class GlobalExceptionHandler {

    // 1. 处理 SQL 语法错误（你之前踩过的坑）
    @ExceptionHandler(SQLSyntaxErrorException.class)
    public Result<Void> handleSQLSyntaxError(SQLSyntaxErrorException e) {
        // 只返回关键错误信息，避免暴露敏感内容
        String msg = "数据库操作失败：" + e.getMessage().split(";")[0];
        return Result.fail(msg);
    }

    // 2. 处理空指针异常（最常见的运行时异常）
    @ExceptionHandler(NullPointerException.class)
    public Result<Void> handleNullPointer(NullPointerException e) {
        return Result.fail("服务器错误：数据为空 -> " + e.getMessage());
    }

    // 3. 处理参数非法异常（比如传了负数 ID）
    @ExceptionHandler(IllegalArgumentException.class)
    public Result<Void> handleIllegalArgument(IllegalArgumentException e) {
        return Result.fail("参数错误：" + e.getMessage());
    }

    // 4. 兜底：处理所有未捕获的异常（最后一道防线）
    @ExceptionHandler(Exception.class)
    public Result<Void> handleAllException(Exception e) {
        // 生产环境建议只返回“服务器内部错误”，具体日志打在后端
        return Result.fail("服务器内部错误，请联系管理员");
    }
}