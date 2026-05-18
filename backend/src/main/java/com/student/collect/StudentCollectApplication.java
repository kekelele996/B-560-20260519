package com.student.collect;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 学生信息采集系统启动类
 */
@SpringBootApplication
@MapperScan("com.student.collect.mapper")
public class StudentCollectApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(StudentCollectApplication.class, args);
    }
}
