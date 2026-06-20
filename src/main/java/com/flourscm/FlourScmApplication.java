package com.flourscm;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@MapperScan("com.flourscm.mapper")
@SpringBootApplication
public class FlourScmApplication {

    public static void main(String[] args) {
        SpringApplication.run(FlourScmApplication.class, args);
    }
}
