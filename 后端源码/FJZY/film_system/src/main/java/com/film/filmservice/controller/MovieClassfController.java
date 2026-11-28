package com.film.filmservice.controller;


import com.film.common.R;
import com.film.filmservice.entity.MovieClassf;
import com.film.filmservice.entity.classf.OneClassf;
import com.film.filmservice.service.MovieClassfService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author 风间
 * @since 2023-08-03
 */
@CrossOrigin
@RestController
@RequestMapping("/filmservice/movie-classf")
public class MovieClassfController {
    @Autowired
    private MovieClassfService movieClassfService;

//    //电影类型分类列表（树形）
//    @GetMapping("getAllClassf")
//    public R getAllClassf(){
//        List<OneClassf> list = movieClassfService.getAllOneTwoClassf();
//        return R.ok().data("list",list);
//    }

    //查询所有电影分类
    @GetMapping
    public R getAllClassf() {
        List<MovieClassf> list = movieClassfService.list(null);
        return R.ok().data("items",list);
    }
}

