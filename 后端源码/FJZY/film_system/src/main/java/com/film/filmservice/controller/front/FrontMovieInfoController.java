package com.film.filmservice.controller.front;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.film.common.R;
import com.film.filmservice.entity.MovieInfo;
import com.film.filmservice.entity.front.FrontMovieInfo;
import com.film.filmservice.entity.query.QueryMovie;
import com.film.filmservice.service.MovieInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@CrossOrigin
@RestController
@RequestMapping("/filmservice/frontmovie")
public class FrontMovieInfoController {
    @Autowired
    private MovieInfoService movieInfoService;

    //多条件组合分页查询
    @PostMapping("getFrontMovieList/{page}/{limit}")
    public R getFrontMovieList(@PathVariable long page,
                                     @PathVariable long limit,
                                     @RequestBody(required = false) FrontMovieInfo frontMovieInfo){
        Page<MovieInfo> pageMovie = new Page<>(page,limit);
        //调用service的方法实现条件查询带分页功能
        Map<String,Object> map =  movieInfoService.getMovieFrontList(pageMovie,frontMovieInfo);
        //从page1对象里面获取分页数据
//        long total = page2.getTotal();
//        List<MovieInfo> records = page2.getRecords();

        return R.ok().data(map);
    }
    //电影详情
    //根据id查询电影信息
    @GetMapping("getFrontMovieInfo/{id}")
    public R getFrontMovieInfo(@PathVariable String id) {
//        MovieInfoService.getBaseMovieInfo(id);
        //根据电影id查询电影类型

        MovieInfo mInfo = movieInfoService.getById(id);
        return R.ok().data("mInfo",mInfo);
    }
}
