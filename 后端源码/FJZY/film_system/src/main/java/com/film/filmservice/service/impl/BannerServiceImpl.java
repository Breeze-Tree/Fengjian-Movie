package com.film.filmservice.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.film.filmservice.entity.Banner;
import com.film.filmservice.mapper.BannerMapper;
import com.film.filmservice.service.BannerService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author 风间
 * @since 2023-08-14
 */
@Service
public class BannerServiceImpl extends ServiceImpl<BannerMapper, Banner> implements BannerService {

    @Cacheable( key = "'selectIndexList'", value = "banner")
    @Override
    public List<Banner> selectAllBanner() {
        QueryWrapper<Banner> wrapper = new QueryWrapper<>();
        wrapper.orderByDesc("id");
        //last方法,拼接SQL语句
        wrapper.last("limit 5");

        List<Banner> list = baseMapper.selectList(null);
        return list;
    }
}
