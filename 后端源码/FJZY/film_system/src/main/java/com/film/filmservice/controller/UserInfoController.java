package com.film.filmservice.controller;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.film.common.JwtUtils;
import com.film.common.R;
import com.film.filmservice.common.Result;
import com.film.filmservice.entity.MovieInfo;
import com.film.filmservice.entity.query.QueryUser;
import com.film.filmservice.entity.UserInfo;
import com.film.filmservice.service.UserInfoService;
import com.film.filmservice.vo.RegisterTrendVO;
import io.jsonwebtoken.Jwt;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.List;
import java.util.Map;


/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author 风间
 * @since 2023-07-28
 */
@RestController
@RequestMapping("/filmservice/user-info")
@CrossOrigin  //解决跨域问题
public class UserInfoController {
    //注入service
    @Autowired
    private UserInfoService userInfoService;

    //前端登录
    @PostMapping("front-login")
    public R frontLogin(@RequestBody UserInfo userInfo){
        //调用方法
        //返回token值，使用jwt生成
        String token = userInfoService.frontLogin(userInfo);
        return R.ok().data("token",token);
    }

    //前端注册
    @PostMapping("register")
    public R registerUser(@RequestBody UserInfo userInfo){
        userInfoService.register(userInfo);
        return R.ok();
    }
    //根据token获取用户信息
    @GetMapping("getTokenUser")
    public R getTokenUser(HttpServletRequest request){
        //调用jwt工具类的方法，根据request对象获取头信息，返回用户id
        String userId = JwtUtils.getMemberIdByJwtToken(request);
        //查询数据库根据用户id获取用户信息
        UserInfo byId = userInfoService.getById(userId);
        return R.ok().data("byId",byId);
    }


    //    response.addHeader("Access-Control-Allow-Origin","*")
    //后台管理模拟登录
    @PostMapping("login")
    public R login(){
        return R.ok().data("token","admin");
    }
    //获取用户信息
    @GetMapping("info")
    public R info() {
        return R.ok().data("roles","[admin]").data("name","admin")
                .data("avatar","https://wpimg.wallstcn.com/f778738c-e4f8-4870-b634-56703b4acafe.gif");
    }


    //添加用户方法
    @PostMapping("addUser")
    public R addUser(@RequestBody UserInfo userInfo){
        boolean save = userInfoService.save(userInfo);
        if(save){
            return R.ok();
        }else{
            return R.error();
        }
    }

    //根据id查询用户信息
    @GetMapping("getUserInfo/{id}")
    public R getUserInfo(@PathVariable String id){
        UserInfo byId = userInfoService.getById(id);
        return R.ok().data("byId",byId);
    }

    //根据id修改用户信息
    @PostMapping("updateUser/{id}")
    public R updateUser(@RequestBody UserInfo userInfo){
        boolean b = userInfoService.updateById(userInfo);
        if(b){
            return R.ok();
        }else {
            return R.error();
        }
    }

    //分页查询网站用户列表方法
    @GetMapping("pageList/{page}/{limit}")
    public R getPageUserList(@PathVariable long page,@PathVariable long limit){
        //创建page对象，传递两个参数
        Page<UserInfo> page1 = new Page<>(page,limit);
        //调用方法分页查询
        userInfoService.page(page1,null);
        //从page1对象里面获取分页数据
        long total = page1.getTotal();
        List<UserInfo> records = page1.getRecords();
        return R.ok().data("total",total).data("items",records);
    }

    //多条件组合分页查询
    @PostMapping("moreCondtionPageList/{page}/{limit}")
    public R getMoreCondtionPageList(@PathVariable long page,
                                     @PathVariable long limit,
                                     @RequestBody(required = false) QueryUser queryUser){
        Page<UserInfo> page1 = new Page<>(page,limit);
        //调用service的方法实现条件查询带分页功能
        userInfoService.pageListCondtion(page1,queryUser);
        //从page1对象里面获取分页数据
        long total = page1.getTotal();
        List<UserInfo> records = page1.getRecords();
        return R.ok().data("total",total).data("items",records);
    }

    //查询所有用户
    @GetMapping
    public R getAllUserList(){
        //调用Service的方法
        List<UserInfo> list = userInfoService.list(null);
        return R.ok().data("items",list);

    }

    @Resource
    private UserInfoService userService;

    /**
     * 获取近三个月用户注册趋势
     */
    @GetMapping("/registerTrend")
    public Result<List<RegisterTrendVO>> getRegisterTrend() {
        try {
            List<RegisterTrendVO> trendList = userInfoService.getRegisterTrend();
            return Result.success(trendList);
        } catch (Exception e) {
            return Result.fail("获取注册趋势失败：" + e.getMessage());
        }
    }

    //查询所有用户总数
    @GetMapping("/userCount")
    public R getAllMovieCount() {
        List<UserInfo> list = userInfoService.list(null);
        int userCount = list.size();
        return R.ok().data("userCount", userCount).data("users", list);
    }

    //逻辑删除用户
    @DeleteMapping("{id}")
    public R deleteUserById(@PathVariable String id){

        boolean b = userInfoService.removeById(id);
        if(b) {
            return R.ok();
        } else {
            return R.error();
        }

    }






}

