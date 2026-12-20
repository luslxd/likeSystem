package com.mylikesystem.mylikesystem;

import org.mybatis.spring.annotation.MapperScan;
import org.mybatis.spring.annotation.MapperScans;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
// @EnableScheduling
@MapperScan("com.mylikesystem.mylikesystem.mapper")
public class MyLikeSystemApplication {

    public static void main(String[] args) {
        SpringApplication.run(MyLikeSystemApplication.class, args);
    }

}
