package com.film.moviestatistics;


import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@ComponentScan(basePackages = {"com.film"})     //启动类上添加扫描注解，进行测试
@EnableDiscoveryClient
@EnableScheduling           //开启定时任务注解
@EnableFeignClients
@MapperScan("com.film.moviestatistics.mapper")
public class movieStaApplication {
    public static void main(String[] args) {
        SpringApplication.run(movieStaApplication.class, args);
    }
}
