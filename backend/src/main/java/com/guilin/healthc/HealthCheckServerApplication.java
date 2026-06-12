package com.guilin.healthc;

import org.apache.catalina.servlets.DataSourcePropertyStore;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import javax.sql.DataSource;
@MapperScan("com.guilin.healthc.mapper")
@SpringBootApplication
public class HealthCheckServerApplication {

    //DataSource d;

    public static void main(String[] args) {
        SpringApplication.run(HealthCheckServerApplication.class, args);
    }

}
