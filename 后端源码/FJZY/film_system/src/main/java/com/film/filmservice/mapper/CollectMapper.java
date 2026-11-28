package com.film.filmservice.mapper;

import com.film.filmservice.entity.Collect;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.film.filmservice.vo.CollectStatVO;
import org.apache.ibatis.annotations.Select;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.film.filmservice.entity.Collect;
import com.film.filmservice.entity.MovieClassf;
import com.film.filmservice.vo.CollectStatVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author 风间
 * @since 2023-08-26
 */
@Mapper
public interface CollectMapper extends BaseMapper<Collect> {

    /**
     * 统计每个电影类型的收藏数量
     * 假设collect表没有deleted字段
     */
    @Select("SELECT " +
            "  mc.class_name AS typeName, " +
            "  COUNT(c.id) AS count " +
            "FROM collect c " +
            "JOIN movie_info mi ON c.mid = mi.id " +
            "JOIN movie_classf mc ON mi.movie_type = mc.id " +
            "WHERE mi.deleted = 0 " +
            "GROUP BY mc.id, mc.class_name " +
            "ORDER BY count DESC")
    List<CollectStatVO> countCollectByMovieType();
}
