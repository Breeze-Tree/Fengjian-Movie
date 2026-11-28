package com.film.filmservice.service;

import com.film.filmservice.entity.MovieClassf;
import com.baomidou.mybatisplus.extension.service.IService;
import com.film.filmservice.entity.classf.OneClassf;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author 风间
 * @since 2023-08-03
 */
public interface MovieClassfService extends IService<MovieClassf> {

    List<OneClassf> getAllOneTwoClassf();
    /**
     * 增加分类的fid值（统计点击量）
     * @param classId 电影分类ID
     * @return 是否成功
     */
    boolean incrementFid(Integer classId);
}
