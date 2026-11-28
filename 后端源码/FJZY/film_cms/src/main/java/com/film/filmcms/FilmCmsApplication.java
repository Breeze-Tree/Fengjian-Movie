package com.film.filmcms;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@MapperScan("com.film.filmcms.mapper")
@ComponentScan({"com.film"})
public class FilmCmsApplication {
    public static void main(String[] args) {
        SpringApplication.run(FilmCmsApplication.class, args);
    }
}
