package com.film.moviestatistics.controller;


import com.film.common.R;
import com.film.moviestatistics.client.UcenterClient;
import com.film.moviestatistics.service.StatisticsDailyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * <p>
 * 网站统计日数据 前端控制器
 * </p>
 *
 * @author 风间
 * @since 2025-10-27
 */
@RestController
@RequestMapping("/moviestatistics/sta/")
@CrossOrigin  //跨域注解
public class StatisticsDailyController {



    @Autowired
    private StatisticsDailyService staService;
    //统计某一天的注册人数,生成统计数据
    @PostMapping("registerCount/{day}")
    public R registerCount(@PathVariable String day){
        staService.registerCount(day);
        return R.ok();
    }

    //图表显示，返回日期数组和注册人数数组
    @GetMapping("showData/{type}/{begin}/{end}")
    public R showData(@PathVariable String type,@PathVariable String begin,@PathVariable String end){
        Map<String, Object> map = staService.getShowData(type,begin, end);
        return R.ok().data(map);
    }
}

