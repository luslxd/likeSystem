package com.mylikesystem.mylikesystem.common;

import lombok.Data;

import java.io.Serializable;

/**
 * 响应体设置
 * @param <T>
 */
@Data   // 保证返回格式为json
public class BaseResponse<T> implements Serializable {

    // 错误码
    private int code;
    // 错误信息
    private String message;

    private T data;

    public BaseResponse(int code, T data, String message){
        this.code = code;
        this.data = data;
        this.message = message;
    }
    public BaseResponse(int code, T data){
        this(code,data,"");
    }

    public BaseResponse(ErrorCode errorCode){
        this(errorCode.getCode(),null, errorCode.getMessage());
    }

}
