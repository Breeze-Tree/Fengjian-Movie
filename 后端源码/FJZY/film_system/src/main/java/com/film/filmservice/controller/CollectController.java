package com.film.filmservice.controller;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.film.common.R;
import com.film.filmservice.common.Result;
import com.film.filmservice.entity.Collect;
import com.film.filmservice.entity.UserInfo;
import com.film.filmservice.entity.query.QueryUser;
import com.film.filmservice.service.CollectService;
import com.film.filmservice.service.UserInfoService;
import com.film.filmservice.vo.CollectStatVO;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author 风间
 * @since 2025-08-26
 */
@RestController
@RequestMapping("/filmservice/collect")
@CrossOrigin  //解决跨域问题
public class CollectController {

    //注入service
    @Autowired
    private CollectService collectService;

    /**
     * 查询收藏表所有信息
     * @return 收藏列表
     */
    @ApiOperation(value = "查询收藏表所有信息")
    @GetMapping("listAll")
    public R listAllCollect() {
        List<Collect> list = collectService.list(null);
        return R.ok().data("items", list);
    }

    /**
     * 获取各电影类型的收藏统计
     */
    @GetMapping("/stat/type")
    public R getCollectStatByType() {
        try {
            System.out.println("=== 开始获取收藏统计 ===");

            // 执行统计查询
            List<CollectStatVO> statList = collectService.getCollectStatByType();
            System.out.println("统计结果数量: " + statList.size());

            for (CollectStatVO stat : statList) {
                System.out.println("分类: " + stat.getTypeName() + ", 数量: " + stat.getCount());
            }

            System.out.println("=== 结束获取收藏统计 ===");

            if (statList == null || statList.isEmpty()) {
                return R.error().message("暂无收藏数据");
            }

            return R.ok().data("items", statList);
        } catch (Exception e) {
            e.printStackTrace();
            return R.error().message("获取收藏统计失败: " + e.getMessage());
        }
    }

    //添加收藏方法
    @PostMapping("addCollect")
    public R addCollect(@RequestBody Collect collect) {
        boolean save = collectService.save(collect);
        if(save){
            return R.ok();
        }else{
            return R.error();
        }
    }

    //逻辑删除收藏
    @DeleteMapping("{id}")
    public R deleteCollectById(@PathVariable Integer id){

        boolean b = collectService.removeById(id);
        if(b) {
            return R.ok();
        } else {
            return R.error();
        }

    }

    //多条件组合分页查询
    @PostMapping("moreCondtionPageList/{page}/{limit}")
    public R getMoreCondtionPageList(@PathVariable long page,
                                     @PathVariable long limit,
                                     @RequestBody(required = false) Collect collect){
        Page<Collect> page1 = new Page<>(page,limit);
        //调用service的方法实现条件查询带分页功能
        collectService.pageListCondtion(page1,collect);
        //从page1对象里面获取分页数据
        long total = page1.getTotal();
        List<Collect> records = page1.getRecords();
        return R.ok().data("total",total).data("items",records);
    }
}

