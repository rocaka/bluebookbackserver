package com.neon.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;
/**
 * 统一响应类
 * 使用泛型 T 支持不同类型的数据
 */
@Data
@AllArgsConstructor
public class Result<T> {
    public int code;      // 状态码
    public String msg;    // 消息
    public Object data;   // 数据


    // 成功
    public static Result success(Object data) {
        return new Result(200, "ok", data);
    }

    public static Result success(String msg, Object data) {
        return new Result(200, msg, data);
    }

    // 失败
    public static Result error(int code, String msg) {
        return new Result(code, msg, null);
    }

    public static Result error(String msg) {
        return new Result(500, msg, null);
    }

}
