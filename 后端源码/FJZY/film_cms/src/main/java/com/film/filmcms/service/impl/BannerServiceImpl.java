package com.film.filmcms.service.impl;

import com.film.filmcms.entity.Banner;
import com.film.filmcms.mapper.BannerMapper;
import com.film.filmcms.service.BannerService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author 风间
 * @since 2023-08-13
 */
@Service
public class BannerServiceImpl extends ServiceImpl<BannerMapper, Banner> implements BannerService {

    @Override
    public List<Banner> selectAllBanner() {
        List<Banner> list = baseMapper.selectList(null);
        return list;
    }
}
