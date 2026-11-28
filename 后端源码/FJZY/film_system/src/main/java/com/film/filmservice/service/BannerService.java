package com.film.filmservice.service;

import com.film.filmservice.entity.Banner;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author 风间
 * @since 2023-08-14
 */
public interface BannerService extends IService<Banner> {

    List<Banner> selectAllBanner();
}
