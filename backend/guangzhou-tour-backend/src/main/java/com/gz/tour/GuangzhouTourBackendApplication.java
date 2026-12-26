package com.gz.tour;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.gz.tour.mapper")
public class GuangzhouTourBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(GuangzhouTourBackendApplication.class, args);
    }

}
