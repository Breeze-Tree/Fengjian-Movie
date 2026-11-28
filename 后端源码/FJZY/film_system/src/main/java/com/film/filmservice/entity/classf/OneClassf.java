package com.film.filmservice.entity.classf;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

//一级分类
@Data
public class OneClassf {
    private String id;
    private String class_name;

    //一个一级分类中的二级分类
    private List<TwoClassf> children = new ArrayList<>();
}
