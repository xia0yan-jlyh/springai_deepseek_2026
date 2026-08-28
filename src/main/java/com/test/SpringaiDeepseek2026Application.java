package com.test;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@MapperScan("com.test.mapper")
@SpringBootApplication
public class SpringaiDeepseek2026Application {

    public static void main(String[] args) {
        SpringApplication.run(SpringaiDeepseek2026Application.class, args);
    }

}
