package com.company.travelbackend;

import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Mapper;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.ComponentScans;

@Slf4j
@ComponentScan("com.company")
@MapperScan("com.**.mapper")
@SpringBootApplication(scanBasePackages = "com.company")
public class SpringbootTravelBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringbootTravelBackendApplication.class, args);
    }

}
