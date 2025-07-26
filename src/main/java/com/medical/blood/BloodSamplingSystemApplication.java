package com.medical.blood;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.medical.blood.mapper")  // 扫描MyBatis Mapper
public class BloodSamplingSystemApplication {
    public static void main(String[] args) {
        SpringApplication.run(BloodSamplingSystemApplication.class, args);
    }
}
