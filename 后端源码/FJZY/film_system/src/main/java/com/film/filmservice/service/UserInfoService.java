package com.film.filmservice.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.film.filmservice.entity.query.QueryUser;
import com.film.filmservice.entity.UserInfo;
import com.baomidou.mybatisplus.extension.service.IService;
import com.film.filmservice.vo.RegisterTrendVO;

import java.util.List;
import java.util.Map;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author 风间
 * @since 2023-07-28
 */
public interface UserInfoService extends IService<UserInfo> {




    //条件查询带分页
    void pageListCondtion(Page<UserInfo> page1, QueryUser queryUser);

    //前端登录方法
    String frontLogin(UserInfo userInfo);

    //前端注册方法
    void register(UserInfo userInfo);

    //查询某一天的注册人数
    Integer countRegisterDay(String day);

    /**
     * 获取近三个月用户注册趋势
     * @return 注册趋势数据列表
     */
    List<RegisterTrendVO> getRegisterTrend();
}
