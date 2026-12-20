package com.mylikesystem.mylikesystem.exception;

import com.mylikesystem.mylikesystem.common.BaseResponse;
import com.mylikesystem.mylikesystem.common.ErrorCode;
import com.mylikesystem.mylikesystem.common.ResultUtils;
import io.swagger.v3.oas.annotations.Hidden;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Slf4j  // 记录日志数据
@Hidden  // 在接口文档中隐藏
public class GlobalExceptionHandler extends RuntimeException{

    @ExceptionHandler(value = RuntimeException.class)
    public BaseResponse<?> RuntimeException(RuntimeException e){
        log.error(e.getMessage(),e);  // 记录错误日志
        return ResultUtils.error(ErrorCode.OPERATION_ERROR, e.getMessage());
    }
}
