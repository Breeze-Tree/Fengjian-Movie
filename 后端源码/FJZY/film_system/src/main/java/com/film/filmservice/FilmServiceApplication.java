package com.film.filmservice;

import com.film.common.ai.QwenProperties;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Profile;

@SpringBootApplication
@ComponentScan(basePackages = {"com.film"})     //启动类上添加扫描注解，进行测试
@MapperScan("com.film.filmservice.mapper")
public class FilmServiceApplication {
    public static void main(String[] args){

        SpringApplication.run(FilmServiceApplication.class, args);
    }
    @Bean
    @Profile("dev")
    public CommandLineRunner checkConfig(QwenProperties qwenProperties) {
        return args -> {
            System.out.println("======= AI配置检查 =======");
            System.out.println("API Key: " + qwenProperties.getApiKey());
            System.out.println("模型: " + qwenProperties.getModel());
            System.out.println("是否启用: " + qwenProperties.isEnabled());
            System.out.println("========================");
        };
    }
}
