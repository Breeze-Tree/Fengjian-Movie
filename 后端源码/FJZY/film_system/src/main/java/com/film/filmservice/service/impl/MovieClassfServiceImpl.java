package com.film.filmservice.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.film.filmservice.entity.MovieClassf;
import com.film.filmservice.entity.classf.OneClassf;
import com.film.filmservice.mapper.MovieClassfMapper;
import com.film.filmservice.service.MovieClassfService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author 风间
 * @since 2023-08-03
 */
@Service
public class MovieClassfServiceImpl extends ServiceImpl<MovieClassfMapper, MovieClassf> implements MovieClassfService {

    // 手动创建日志对象
    private static final Logger log = LoggerFactory.getLogger(MovieClassfServiceImpl.class);

    @Override
    public List<OneClassf> getAllOneTwoClassf() {
        //查询一级分类
        QueryWrapper<MovieClassf> wrapperOne = new QueryWrapper<>();
        wrapperOne.eq("parent_id",0);
        List<MovieClassf> oneMovieClassfs = baseMapper.selectList(wrapperOne);
        //查询二级分类
        QueryWrapper<MovieClassf> wrapperTwo = new QueryWrapper<>();
        wrapperTwo.eq("parent_id",0);
        List<MovieClassf> twoMovieClassfs = baseMapper.selectList(wrapperTwo);
        //创建集合list,用于存储最终封装数据
        ArrayList<OneClassf> finalList = new ArrayList<>();

        //封装一级分类
//        for (int i = 0; i < oneMovieClassfs.size(); i++) {
//            //得到其中的每个对象
//            MovieClassf movieClassf = oneMovieClassfs.get(i);
//            //把movieClassf 的值取出来，放到对象里
//            OneClassf oneClassf = new OneClassf();
//            oneClassf.setId(movieClassf.getId());


//        }
        //封装二级分类
        return null;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean incrementFid(Integer classId) {
        try {
            if (classId == null) {
                log.warn("分类ID为空，无法增加fid");
                return false;
            }

            // 1. 先查询当前分类是否存在
            MovieClassf movieClassf = this.getById(classId);
            if (movieClassf == null) {
                log.warn("电影分类不存在，ID: {}", classId);
                return false;
            }

            Integer oldFid = movieClassf.getFid();

            // 2. 创建要更新的对象
            MovieClassf updateEntity = new MovieClassf();
            updateEntity.setId(classId);
            updateEntity.setFid(oldFid + 1);

            // 3. 使用updateById方法（最安全，版本兼容）
            boolean result = this.updateById(updateEntity);

            // 4. 记录日志
            if (result) {
                log.info("电影分类fid自增成功，分类ID: {}，原fid: {}，新fid: {}",
                        classId, oldFid, oldFid + 1);
            } else {
                log.warn("电影分类fid自增失败，分类ID: {}", classId);
            }

            return result;
        } catch (Exception e) {
            log.error("电影分类fid自增异常，分类ID: {}", classId, e);
            return false;
        }
    }
}
