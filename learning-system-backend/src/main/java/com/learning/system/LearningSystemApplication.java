package com.learning.system;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 在线学习系统主启动类
 *
 * @author AlginQ
 * @since 2026-02-15
 */
@SpringBootApplication
@MapperScan("com.learning.system.mapper")
public class LearningSystemApplication {

    public static void main(String[] args) {
        SpringApplication.run(LearningSystemApplication.class, args);
        System.out.println("===========================================");
        System.out.println("在线学习系统启动成功！");
        System.out.println("访问地址: http://localhost:8080");
        System.out.println("===========================================");
    }
}