package com.film.filmservice.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.film.filmservice.entity.MovieInfo;
import com.baomidou.mybatisplus.extension.service.IService;
import com.film.filmservice.entity.front.FrontMovieInfo;
import com.film.filmservice.entity.query.QueryMovie;

import java.util.List;
import java.util.Map;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author 风间
 * @since 2023-08-04
 */
public interface MovieInfoService extends IService<MovieInfo> {
    void pageListCondtion(Page<MovieInfo> page1, QueryMovie queryMovie);

    //前端多条件组合分页查询
    Map<String, Object> getMovieFrontList(Page<MovieInfo> pageMovie, FrontMovieInfo frontMovieInfo);

    List<MovieInfo> recommendMovies(List<Long> movieIds);


    /**
     * 根据电影ID获取电影详情，并更新对应分类的点击量
     * @param movieId 电影ID
     * @return 电影信息
     */
    MovieInfo getMovieDetailWithFidIncrement(Integer movieId);

    /**
     * 增加电影点击量
     * @param movieId 电影ID
     * @return 是否成功
     */
    boolean incrementClickNum(Integer movieId);


// ========== 新增：视频集数相关方法 ==========

    /**
     * 获取电影详情（包含视频集数列表）
     */
    MovieInfo getMovieDetailWithVideos(Integer movieId);

    /**
     * 获取电影的视频集数列表
     */
    List<MovieInfo.VideoEpisode> getVideoEpisodes(Integer movieId);

    /**
     * 添加视频集数
     */
    boolean addVideoEpisode(Integer movieId, String title, String url, String duration);

    /**
     * 删除视频集数
     */
    boolean deleteVideoEpisode(Integer movieId, Integer episodeIndex);

    /**
     * 批量更新视频集数
     */
    boolean saveVideoEpisodes(Integer movieId, List<MovieInfo.VideoEpisode> episodes);
//
//    MovieInfo getIdMovie(String id);
}
