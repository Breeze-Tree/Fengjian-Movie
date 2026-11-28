package com.film.filmcms.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.film.common.R;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.film.filmcms.entity.Banner;
import com.film.filmcms.service.BannerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author 风间
 * @since 2023-08-13
 */
@RestController
@RequestMapping("/filmcms/banner")
@CrossOrigin
public class BannerController {
    @Autowired
    private BannerService bannerService;

    //后台
    //分页查找banner
    @PostMapping("pageBanner/{page}/{limit}")
    public R pageBanner(@PathVariable long page ,@PathVariable long limit){
        Page<Banner> pageBanner = new Page<>(page,limit);
        bannerService.page(pageBanner,null);
        return R.ok().data("items",pageBanner.getRecords()).data("total",pageBanner.getTotal());
    }

    //添加banner
    @PostMapping("addBanner")
    public R addBanner (@RequestBody Banner banner){
        bannerService.save(banner);
        return R.ok();
    }

    //修改banner
    @PutMapping("update")
    public R updateById(@RequestBody Banner banner) {
        bannerService.updateById(banner);
        return R.ok();
    }

    //删除banner
    @DeleteMapping("remove/{id}")
    public R remove(@PathVariable String id) {
    bannerService.removeById(id);
    return R.ok();
    }


    //前台

    //查询所有banner
    @GetMapping("getAllBanner")
    public R getAllBanner(){
        QueryWrapper<Banner> wrapper = new QueryWrapper<>();
        wrapper.orderByDesc("id");
        //last方法,拼接SQL语句
        wrapper.last("limit 5");

        List<Banner> list =  bannerService.selectAllBanner();
        return R.ok().data("list",list);
    }

}

