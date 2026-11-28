package com.film.filmservice.entity.query;

import lombok.Data;

//用于封装条件值
@Data
public class QueryUser {
    private String username;
    private String nickname;
    private String role;
    private String image;
    private String poem;
    private String avatar;
    private String begin_registerDate;  //开始注册时间
    private String end_registerDate;    //结束注册时间
}
