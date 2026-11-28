package com.film.filmservice.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.film.filmservice.entity.MovieInfo;
import com.film.filmservice.entity.front.FrontMovieInfo;
import com.film.filmservice.entity.query.QueryMovie;
import com.film.filmservice.mapper.MovieInfoMapper;
import com.film.filmservice.service.MovieClassfService;
import com.film.filmservice.service.MovieInfoService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.type.TypeReference;
import org.springframework.util.StringUtils;
import java.util.ArrayList;
import java.util.List;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author 风间
 * @since 2023-08-04
 */
@Service
@Slf4j
public class MovieInfoServiceImpl extends ServiceImpl<MovieInfoMapper, MovieInfo> implements MovieInfoService {
    @Autowired
    private MovieInfoService movieInfoService;
    @Autowired
    private MovieClassfService movieClassfService;
    @Override
    public void pageListCondtion(Page<MovieInfo> page2, QueryMovie queryMovie) {
        if(queryMovie == null){
            //直接查询分页，不进行条件查询
            baseMapper.selectPage(page2,null);
            return;
        }
        //如果queryMovie不为空
        //从queryMovie对象里面取出条件值
        String movie_name = queryMovie.getMovieName();
        Integer movie_type = queryMovie.getMovieType();
        Integer movie_year = queryMovie.getMovieYear();
        String movie_author = queryMovie.getMovieAuthor();
        //判断条件值是否有值,如果有则拼接条件值
        QueryWrapper<MovieInfo> wrapper = new QueryWrapper<>();
        if(movie_name != null && !"".equals(movie_name)){
            //拼接条件
            wrapper.like("movie_name",movie_name);

        }
        if(movie_author != null && !"".equals(movie_author)){
            //拼接条件
            wrapper.like("movie_author",movie_author);

        }
        if(movie_type != null && !"".equals(movie_type)){
            //拼接条件
            wrapper.like("movie_type",movie_type);

        }
        if(movie_year != null && !"".equals(movie_year)){
            //拼接条件
            wrapper.like("movie_year",movie_year);

        }
//        if(begin_registerDate != null && !"".equals(begin_registerDate)){
//            //拼接条件
//            wrapper.ge("register_date",begin_registerDate);
//
//        }
//        if(end_registerDate != null && !"".equals(end_registerDate)){
//            //拼接条件
//            wrapper.le("register_date",end_registerDate);
//
//        }
        //条件查询带分页
        baseMapper.selectPage(page2,wrapper);

    }

    //前端电影列表多条件组合分页查询
    @Override
    public Map<String, Object> getMovieFrontList(Page<MovieInfo> pageMovie, FrontMovieInfo frontMovieInfo) {
        //根据电影
        QueryWrapper<MovieInfo> wrapper = new QueryWrapper<>();
        //从queryMovie对象里面取出条件值
        Integer id = frontMovieInfo.getId();
        Integer movie_time = frontMovieInfo.getMovieTime();
        Integer movie_type = frontMovieInfo.getMovieType();
        Integer movie_year = frontMovieInfo.getMovieYear();
        String movie_region = frontMovieInfo.getMovieRegion();

        BigDecimal movie_score = frontMovieInfo.getMovieScore();
        //判断条件值是否有值,如果有则拼接条件值
        if(id != null && !"".equals(id)){
            //拼接条件
            wrapper.orderByDesc("id");  //最新

        }
        if(movie_region != null && !"".equals(movie_region)){
            //拼接条件
            wrapper.eq("movie_Region",movie_region);

        }
        if(movie_type != null && !"".equals(movie_type)){

                //拼接条件
                wrapper.eq("movie_type", movie_type);

        }
            if (movie_year != null && !"".equals(movie_year)) {
                //拼接条件
                wrapper.eq("movie_year", movie_year);

            }
        if(movie_time != null && !"".equals(movie_time)){
            //拼接条件
            wrapper.orderByDesc("movie_time");

        }
        if(movie_score != null && !"".equals(movie_score)){
            //拼接条件
            wrapper.orderByDesc("movie_score"); //评分

        }
        baseMapper.selectPage(pageMovie,wrapper);
        List<MovieInfo> records = pageMovie.getRecords();
        long current = pageMovie.getCurrent();
        long pages = pageMovie.getPages();
        long size = pageMovie.getSize();
        long total = pageMovie.getTotal();
        boolean hasNext = pageMovie.hasNext();
        boolean hasPrevious = pageMovie.hasPrevious();
        Map<String, Object> map = new HashMap<>();
        map.put("items", records);
        map.put("current", current);
        map.put("pages", pages);
        map.put("size", size);
        map.put("total", total);
        map.put("hasNext", hasNext);
        map.put("hasPrevious", hasPrevious);

        return map;
    }

    @Override
    public List<MovieInfo> recommendMovies(List<Long> movieIds) {
        List<MovieInfo> recommendedMovies = new ArrayList<>();

        for (Long movieId : movieIds) {
            // 根据电影ID查询电影信息，并将查询结果添加到推荐电影列表中
            MovieInfo movie = movieInfoService.getById(movieId);
            if (movie != null) {
                recommendedMovies.add(movie);
            }
        }

        return recommendedMovies;
    }

    //根据id查询电影信息
//    @Override
//    public MovieInfo getIdMovie(String id) {
//        MovieInfo movieInfo = baseMapper.selectById(id);
//
//
//        return null;
//    }
    @Override
    @Transactional(rollbackFor = Exception.class)
    public MovieInfo getMovieDetailWithFidIncrement(Integer movieId) {
        try {
            log.info("开始获取电影详情并更新点击量，电影ID: {}", movieId);

//            // 1. 先增加电影本身的点击量
//            this.incrementClickNum(movieId);
            // 1. 根据电影ID查询电影信息
            MovieInfo movieInfo = this.getById(movieId);
            if (movieInfo == null) {
                log.warn("电影不存在，ID: {}", movieId);
                throw new RuntimeException("电影不存在");
            }

            // 2. 获取电影的分类ID（从movieType字段获取）
            Integer movieType = movieInfo.getMovieType();

            log.info("电影ID: {}, 电影名称: {}, 电影分类ID: {}",
                    movieId, movieInfo.getMovieName(), movieType);

            // 3. 如果有分类ID，则更新点击量
            if (movieType != null) {
                try {
                    boolean success = movieClassfService.incrementFid(movieType);
                    if (success) {
                        log.info("电影分类点击量更新成功，电影ID: {}, 电影名称: {}, 分类ID: {}",
                                movieId, movieInfo.getMovieName(), movieType);
                    } else {
                        log.warn("电影分类点击量更新失败，电影ID: {}, 分类ID: {}", movieId, movieType);
                    }
                } catch (Exception e) {
                    log.error("更新电影分类点击量异常，电影ID: {}, 分类ID: {}", movieId, movieType, e);
                    // 这里只是记录日志，不抛出异常，让用户能正常看到电影详情
                }
            } else {
                log.warn("电影没有分类ID，无法更新点击量，电影ID: {}, 电影名称: {}",
                        movieId, movieInfo.getMovieName());
            }

            // 4. 返回电影信息
            return movieInfo;

        } catch (Exception e) {
            log.error("获取电影详情并更新点击量失败，电影ID: {}", movieId, e);
            throw new RuntimeException("获取电影详情失败: " + e.getMessage());
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean incrementClickNum(Integer movieId) {
        try {
            if (movieId == null) {
                System.out.println("电影ID为空，无法增加点击量");
                return false;
            }

            // 1. 先查询当前电影是否存在
            MovieInfo movieInfo = this.getById(movieId);
            if (movieInfo == null) {
                System.out.println("电影不存在，ID: " + movieId);
                return false;
            }

            // 2. 获取当前点击量
            Integer oldClickNum = movieInfo.getClickNum() != null ? movieInfo.getClickNum() : 0;

            // 3. 创建更新对象
            MovieInfo updateEntity = new MovieInfo();
            updateEntity.setId(movieId);
            updateEntity.setClickNum(oldClickNum + 1);

            // 4. 更新数据库
            boolean result = this.updateById(updateEntity);

            // 5. 记录日志
            if (result) {
                System.out.println("电影点击量增加成功，电影ID: " + movieId +
                        "，电影名称: " + movieInfo.getMovieName() +
                        "，原点击量: " + oldClickNum +
                        "，新点击量: " + (oldClickNum + 1));
            } else {
                System.out.println("电影点击量增加失败，电影ID: " + movieId);
            }

            return result;
        } catch (Exception e) {
            System.out.println("电影点击量增加异常，电影ID: " + movieId + "，错误: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }



    // ========== 新增：视频集数相关方法实现 ==========

    @Override
    public MovieInfo getMovieDetailWithVideos(Integer movieId) {
        try {
            MovieInfo movieInfo = this.getById(movieId);
            if (movieInfo == null) {
                return null;
            }

            // 确保返回的videoEpisodes是解析好的
            List<MovieInfo.VideoEpisode> episodes = movieInfo.getVideoEpisodeList();
            if (episodes == null) {
                movieInfo.setVideoEpisodeList(new ArrayList<>());
            }

            return movieInfo;
        } catch (Exception e) {
            log.error("获取电影详情（含视频）失败，电影ID: {}", movieId, e);
            return null;
        }
    }

    @Override
    public List<MovieInfo.VideoEpisode> getVideoEpisodes(Integer movieId) {
        try {
            MovieInfo movieInfo = this.getById(movieId);
            if (movieInfo == null || !StringUtils.hasText(movieInfo.getVideoEpisodes())) {
                return new ArrayList<>();
            }

            return movieInfo.getVideoEpisodeList();
        } catch (Exception e) {
            log.error("获取视频集数列表失败，电影ID: {}", movieId, e);
            return new ArrayList<>();
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean addVideoEpisode(Integer movieId, String title, String url, String duration) {
        try {
            MovieInfo movieInfo = this.getById(movieId);
            if (movieInfo == null) {
                log.error("电影不存在，ID: {}", movieId);
                return false;
            }

            List<MovieInfo.VideoEpisode> episodes = movieInfo.getVideoEpisodeList();
            if (episodes == null) {
                episodes = new ArrayList<>();
            }

            // 创建新集数
            MovieInfo.VideoEpisode episode = new MovieInfo.VideoEpisode();
            episode.setTitle(title);
            episode.setUrl(url);
            episode.setDuration(duration);
            episode.setEpisodeNumber(episodes.size() + 1); // 自动编号

            episodes.add(episode);
            movieInfo.setVideoEpisodeList(episodes);

            boolean result = this.updateById(movieInfo);
            if (result) {
                log.info("添加视频集数成功，电影ID: {}, 集数标题: {}", movieId, title);
            }
            return result;

        } catch (Exception e) {
            log.error("添加视频集数失败，电影ID: {}", movieId, e);
            throw new RuntimeException("添加视频集数失败: " + e.getMessage());
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteVideoEpisode(Integer movieId, Integer episodeIndex) {
        try {
            MovieInfo movieInfo = this.getById(movieId);
            if (movieInfo == null) {
                log.error("电影不存在，ID: {}", movieId);
                return false;
            }

            List<MovieInfo.VideoEpisode> episodes = movieInfo.getVideoEpisodeList();
            if (episodes == null || episodes.isEmpty() || episodeIndex < 0 || episodeIndex >= episodes.size()) {
                log.error("视频集数不存在，电影ID: {}, 索引: {}", movieId, episodeIndex);
                return false;
            }

            // 删除指定集数
            episodes.remove(episodeIndex.intValue());

            // 重新编号
            for (int i = 0; i < episodes.size(); i++) {
                episodes.get(i).setEpisodeNumber(i + 1);
            }

            movieInfo.setVideoEpisodeList(episodes);
            boolean result = this.updateById(movieInfo);

            if (result) {
                log.info("删除视频集数成功，电影ID: {}, 索引: {}", movieId, episodeIndex);
            }
            return result;

        } catch (Exception e) {
            log.error("删除视频集数失败，电影ID: {}", movieId, e);
            throw new RuntimeException("删除视频集数失败: " + e.getMessage());
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean saveVideoEpisodes(Integer movieId, List<MovieInfo.VideoEpisode> episodes) {
        try {
            MovieInfo movieInfo = this.getById(movieId);
            if (movieInfo == null) {
                log.error("电影不存在，ID: {}", movieId);
                return false;
            }

            // 为每个集数设置编号
            if (episodes != null) {
                for (int i = 0; i < episodes.size(); i++) {
                    episodes.get(i).setEpisodeNumber(i + 1);
                }
            }

            movieInfo.setVideoEpisodeList(episodes);
            boolean result = this.updateById(movieInfo);

            if (result) {
                log.info("保存视频集数成功，电影ID: {}, 集数数量: {}", movieId,
                        episodes != null ? episodes.size() : 0);
            }
            return result;

        } catch (Exception e) {
            log.error("保存视频集数失败，电影ID: {}", movieId, e);
            throw new RuntimeException("保存视频集数失败: " + e.getMessage());
        }
    }


}