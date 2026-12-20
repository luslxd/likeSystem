package com.mylikesystem.mylikesystem.common;

import lombok.Getter;

/**
 * 错误码设置
 */
@Getter
public enum ErrorCode {

    SUCCESS(20000,"ok"),
    PARAMS_ERROR(40000,"    请求参数错误"),
    NOT_LOGIN_ERROR(40100,"未登录"),
    NOT_AUTH_ERROR(40101,"无权限"),
    NOT_FOUND_ERROR(40400,"访问数据不存在"),
    FORBIDDEN_ERROR(40300,"禁止访问"),
    OPERATION_ERROR(50001,"操作失败")
    ;


    // 状态码
    private final int code;
    // 信息
    private final String message;

     ErrorCode(int code, String message){
        this.code = code;
        this.message = message;
    }
}
