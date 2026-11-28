package com.film.filmservice.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.film.filmservice.entity.Collect;
import com.baomidou.mybatisplus.extension.service.IService;
import com.film.filmservice.vo.CollectStatVO;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author 风间
 * @since 2023-08-26
 */
public interface CollectService extends IService<Collect> {

    void pageListCondtion(Page<Collect> page1, Collect collect);
    List<CollectStatVO> getCollectStatByType();
}
