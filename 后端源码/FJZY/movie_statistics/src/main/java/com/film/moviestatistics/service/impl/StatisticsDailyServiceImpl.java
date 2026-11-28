package com.film.moviestatistics.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.film.common.R;
import com.film.moviestatistics.client.UcenterClient;
import com.film.moviestatistics.entity.StatisticsDaily;
import com.film.moviestatistics.mapper.StatisticsDailyMapper;
import com.film.moviestatistics.service.StatisticsDailyService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.apache.commons.lang3.RandomUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 网站统计日数据 服务实现类
 * </p>
 *
 * @author 风间
 * @since 2025-10-27
 */
@Service
public class StatisticsDailyServiceImpl extends ServiceImpl<StatisticsDailyMapper, StatisticsDaily> implements StatisticsDailyService {
    @Autowired
    private UcenterClient ucenterClient;

    //统计某一天的注册人数,生成统计数据
    @Override
    public void registerCount(String day) {
        //添加数据之前先删除同日期数据
        QueryWrapper<StatisticsDaily> wrapper = new QueryWrapper<>();
        wrapper.eq("date_calculated",day);
        baseMapper.delete(wrapper);

        //远程调用得到某一天的注册人数
        R registerR = ucenterClient.countRegister(day);
        Integer countRegister = (Integer) registerR.getData().get("countRegister");
        //把获取到数据添加到数据库中

        StatisticsDaily sta = new StatisticsDaily();
        sta.setRegisterNum(countRegister);      //注册人数
        sta.setLoginNum(RandomUtils.nextInt(100,200));
        sta.setVideoViewNum(RandomUtils.nextInt(100,200));
        sta.setMovieNum(RandomUtils.nextInt(100,200));
        sta.setDateCalculated(day);     //统计日期
        baseMapper.insert(sta);
    }
    //图表显示，返回日期数组和注册人数数组
    public Map<String, Object> getShowData(String type, String begin, String end) {
        //根据条件查询对应的数据
        QueryWrapper<StatisticsDaily> wrapper = new QueryWrapper<>();
        wrapper.between("date_calculated",begin,end);
        wrapper.select("date_calculated",type);

        List<StatisticsDaily> staList = baseMapper.selectList(wrapper);

        //前端要求json结构，后端也要返回List集合
        List<Integer> numDataList = new ArrayList<Integer>();
        List<String> date_calculatedList = new ArrayList<String>();
//        map.put("dataList", dataList);
//        map.put("dateList", dateList);

        for(int i = 0;i<staList.size();i++){
            StatisticsDaily daily = staList.get(i);
            //封装日期List集合
            date_calculatedList.add(daily.getDateCalculated());
            //封装数量List集合
            switch (type) {
                case "register_num":    //注册数
                    numDataList.add(daily.getRegisterNum());
                    break;
                case "login_num":       //登录数
                    numDataList.add(daily.getLoginNum());
                    break;
                case "video_view_num":     //每日电影观看数
                    numDataList.add(daily.getVideoViewNum());
                    break;
                case "movie_num":      //每日新增电影数
                    numDataList.add(daily.getMovieNum());
                    break;
                default:
                    break;
            }
        }
        Map<String, Object> map = new HashMap<>();
        map.put("date_calculatedList", date_calculatedList);
        map.put("numDataList", numDataList);
        return map;
    }
}