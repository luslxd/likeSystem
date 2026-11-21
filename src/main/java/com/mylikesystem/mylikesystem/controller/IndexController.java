package com.mylikesystem.mylikesystem.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController  // 声明这是个rest控制器
@RequestMapping("index")  // 声明处理什么请求
public class IndexController {

    @GetMapping() // 默认输出
    public String getIndex(){
        return "index";
    }

}
