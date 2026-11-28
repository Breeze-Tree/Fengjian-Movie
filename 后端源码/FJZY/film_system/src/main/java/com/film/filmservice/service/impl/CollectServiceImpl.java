package com.film.filmservice.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.film.filmservice.entity.Collect;
import com.film.filmservice.entity.UserInfo;
import com.film.filmservice.entity.query.QueryUser;
import com.film.filmservice.mapper.CollectMapper;
import com.film.filmservice.service.CollectService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.film.filmservice.vo.CollectStatVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author 风间
 * @since 2023-08-26
 */
@Service
public class CollectServiceImpl extends ServiceImpl<CollectMapper, Collect> implements CollectService {
    @Autowired
    private CollectMapper collectMapper;

    @Override
    public List<CollectStatVO> getCollectStatByType() {
        return collectMapper.countCollectByMovieType();
    }


    //条件查询带分页
    @Override
    public void pageListCondtion(Page<Collect> page1, Collect collect) {


//
            //关键：quaryUser有传递过来的条件值，判断，如有条件值则拼接条件值
            if(collect == null){
                //直接查询分页，不进行条件查询
                baseMapper.selectPage(page1,null);
                return;
            }
            //如果collect不为空
            //从collect对象里面取出条件值
            Integer id = collect.getId();
            Integer mid = collect.getMid();
            Integer uid = collect.getUid();
            //判断条件值是否有值,如果有则拼接条件值
            QueryWrapper<Collect> wrapper = new QueryWrapper<>();
            if(id != null && !"".equals(id)){
                //拼接条件
                wrapper.eq("id",id);

            }
            if(mid != null && !"".equals(mid)){
                //拼接条件
                wrapper.like("mid",mid);

            }
            if(uid != null && !"".equals(uid)){
                //拼接条件
                wrapper.like("uid",uid);

            }

            //条件查询带分页
            baseMapper.selectPage(page1,wrapper);

        }

    }

