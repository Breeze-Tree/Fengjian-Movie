package com.film.filmservice.controller;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.film.common.R;
import com.film.filmservice.entity.MovieInfo;
import com.film.filmservice.entity.UserInfo;
import com.film.filmservice.entity.query.QueryMovie;
import com.film.filmservice.entity.query.QueryUser;
import com.film.filmservice.service.MovieInfoService;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.film.filmservice.entity.MovieInfo.VideoEpisode;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author 风间
 * @since 2023-08-04
 */
@Slf4j
@CrossOrigin(origins = "http://localhost:9528", maxAge = 3600)
@RestController
@RequestMapping("/filmservice/movie-info")
public class MovieInfoController {

    @Autowired
    private MovieInfoService movieInfoService;
//    List<Integer> idList = new ArrayList<>(Arrays.asList(37, 36, 35,34,33,32,31,23));
//    private int num =0;
    //前端
    //前端查询前8条热门电影
    @GetMapping("mIndex/{num}")
    public R index(@PathVariable int num){
        //查询后8条热门电影
        QueryWrapper<MovieInfo> wrapper = new QueryWrapper<>();
        wrapper.orderByDesc("id");
        wrapper.last("limit "+num);
        List<MovieInfo> list = movieInfoService.list(wrapper);
        return R.ok().data("list",list);
    }

    //查询任意多个不连续的id值的电影
    @PostMapping("tj")
    public R tjindex(@RequestParam(value = "ids") List<Integer> idList){
        QueryWrapper<MovieInfo> wrapper = new QueryWrapper<>();
        wrapper.in("id", idList);
        List<MovieInfo> list = movieInfoService.list(wrapper);
        return R.ok().data("list", list);
    }
    @PostMapping("tjs")
    public R tji(@RequestParam ArrayList<Integer> idArrays){
        QueryWrapper<MovieInfo> wrapper = new QueryWrapper<>();
        wrapper.in("id", idArrays);
        List<MovieInfo> list = movieInfoService.list(wrapper);
        return R.ok().data("list", list);
    }
    @GetMapping("/recommendation")
    public ResponseEntity<List<MovieInfo>> recommendMovies(@RequestParam List<Long> movieIds) {
        List<MovieInfo> movies = movieInfoService.recommendMovies(movieIds);
        return ResponseEntity.ok(movies);
    }

    //前端查询n条到m条之间的热门电影
    @GetMapping("mIndex/{n}/{m}")
    public R index(@PathVariable int n,@PathVariable int m){
        //查询后8条热门电影
        QueryWrapper<MovieInfo> wrapper = new QueryWrapper<>();
//        wrapper.orderByDesc("id");
        wrapper.between("id", n, m);
        List<MovieInfo> list = movieInfoService.list(wrapper);
        return R.ok().data("list",list);
    }

    /**
     * 获取电影详情（点击海报时调用）
     * 此接口会：1. 返回电影详情 2. 更新对应分类的fid（点击量）
     *
     * @param id 电影ID
     * @return 电影信息
     */
    @ApiOperation(value = "获取电影详情（更新点击量）")
    @GetMapping("getMovieDetail/{id}")
    public R getMovieDetail(@PathVariable Integer id) {
        try {
            log.info("获取电影详情（带点击量更新），电影ID: {}", id);

            // 调用服务方法，获取详情并更新分类点击量
            MovieInfo movieInfo = movieInfoService.getMovieDetailWithFidIncrement(id);

            if (movieInfo != null) {
                return R.ok()
                        .data("movieInfo", movieInfo)
                        .message("获取电影详情成功");
            } else {
                return R.error()
                        .message("电影不存在或获取失败");
            }

        } catch (Exception e) {
            log.error("获取电影详情失败，电影ID: {}", id, e);
            return R.error()
                    .message("获取电影详情失败: " + e.getMessage());
        }
    }

    /**
     * 测试获取电影详情并更新点击量
     */

    @ApiOperation(value = "测试获取电影详情（更新点击量）")
    @GetMapping("testMovieDetail/{id}")
    public R testGetMovieDetail(@PathVariable Integer id) {
        try {
            log.info("测试获取电影详情，电影ID: {}", id);

            MovieInfo movieInfo = movieInfoService.getMovieDetailWithFidIncrement(id);

            if (movieInfo != null) {
                return R.ok()
                        .data("movieInfo", movieInfo)
                        .message("测试成功，已更新对应分类的点击量");
            } else {
                return R.error()
                        .message("电影不存在，测试失败");
            }

        } catch (Exception e) {
            log.error("测试获取电影详情失败，电影ID: {}", id, e);
            return R.error()
                    .message("测试失败: " + e.getMessage());
        }
    }

    /**
     * 增加电影点击量
     */
    @ApiOperation(value = "增加电影点击量")
    @PostMapping("incrementClick/{id}")
    public R incrementClickNum(@ApiParam(value = "电影ID", required = true) @PathVariable Integer id) {
        try {
            boolean success = movieInfoService.incrementClickNum(id);

            if (success) {
                // 获取更新后的电影信息
                MovieInfo movieInfo = movieInfoService.getById(id);
                return R.ok()
                        .data("success", true)
                        .data("clickNum", movieInfo.getClickNum())
                        .message("点击量增加成功");
            } else {
                return R.error()
                        .message("点击量增加失败");
            }
        } catch (Exception e) {
            return R.error()
                    .message("点击量增加异常: " + e.getMessage());
        }
    }

    //后端
    //添加电影信息
    @PostMapping
    public R addMovieInfo (@RequestBody MovieInfo movieInfo) {
        boolean save = movieInfoService.save(movieInfo);
        int newid = movieInfo.getId();
        if(save){
            return R.ok().data("newid",newid);
        }else{
            return R.error();
        }
    }

    //根据id查询电影信息
    @GetMapping("getMovieInfo/{id}")
    public R getMovieInfo(@PathVariable String id) {
        MovieInfo mInfo = movieInfoService.getById(id);
        return R.ok().data("mInfo",mInfo);
    }
    //根据id修改电影信息
    @PostMapping("updateMovie/{id}")
    public R updateMovie(@PathVariable String id,
                         @RequestBody MovieInfo movieInfo){
        boolean b = movieInfoService.updateById(movieInfo);
        if(b){
            return R.ok();
        }else {
            return R.error();
        }
    }

    //查询所有电影信息
    @GetMapping("listMovie")
    public R getAllMovieInfo(){
        List<MovieInfo> list = movieInfoService.list(null);
        return R.ok().data("items",list);
    }

    //查询所有电影数
    @GetMapping("/movieCount")
    public R getAllMovieCount() {
        List<MovieInfo> list = movieInfoService.list(null);
        int movieCount = list.size();
        return R.ok().data("movieCount", movieCount);
    }
    //逻辑删除电影信息
    @DeleteMapping("{id}")
    public R deleteMovieById(@PathVariable Integer id){
        boolean b = movieInfoService.removeById(id);
        if(b) {
            return R.ok();
        } else {
            return R.error();
        }
    }
    //多条件组合分页查询
    @PostMapping("moreCondtionPageList/{page}/{limit}")
    public R getMoreCondtionPageList(@PathVariable long page,
                                     @PathVariable long limit,
                                     @RequestBody(required = false) QueryMovie queryMovie){
        Page<MovieInfo> page2 = new Page<>(page,limit);
        //调用service的方法实现条件查询带分页功能
        movieInfoService.pageListCondtion(page2,queryMovie);
        //从page1对象里面获取分页数据
        long total = page2.getTotal();
        List<MovieInfo> records = page2.getRecords();
        return R.ok().data("total",total).data("items",records);
    }




    // ========== 新增：视频集数管理接口 ==========

    @ApiOperation(value = "获取电影详情（包含视频集数）")
    @GetMapping("getMovieDetailWithVideos/{id}")
    public R getMovieDetailWithVideos(@PathVariable Integer id) {
        try {
            log.info("获取电影详情（包含视频集数），电影ID: {}", id);

            MovieInfo movieInfo = movieInfoService.getMovieDetailWithVideos(id);

            if (movieInfo != null) {
                return R.ok()
                        .data("movieInfo", movieInfo)
                        .message("获取电影详情成功");
            } else {
                return R.error()
                        .message("电影不存在或获取失败");
            }

        } catch (Exception e) {
            log.error("获取电影详情（包含视频集数）失败，电影ID: {}", id, e);
            return R.error()
                    .message("获取电影详情失败: " + e.getMessage());
        }
    }

    @ApiOperation(value = "获取电影的视频集数列表")
    @GetMapping("getVideoEpisodes/{movieId}")
    public R getVideoEpisodes(@PathVariable Integer movieId) {
        try {
            log.info("获取视频集数列表，电影ID: {}", movieId);

            List<VideoEpisode> episodes = movieInfoService.getVideoEpisodes(movieId);

            return R.ok()
                    .data("episodes", episodes)
                    .data("total", episodes != null ? episodes.size() : 0)
                    .message("获取视频集数列表成功");

        } catch (Exception e) {
            log.error("获取视频集数列表失败，电影ID: {}", movieId, e);
            return R.error()
                    .message("获取视频集数列表失败: " + e.getMessage());
        }
    }

    @ApiOperation(value = "添加视频集数")
    @PostMapping("addVideoEpisode/{movieId}")
    public R addVideoEpisode(@PathVariable Integer movieId,
                             @RequestBody VideoEpisode episode) {
        try {
            log.info("添加视频集数，电影ID: {}, 标题: {}", movieId, episode.getTitle());

            if (episode.getTitle() == null || episode.getTitle().trim().isEmpty()) {
                return R.error().message("集数标题不能为空");
            }

            if (episode.getUrl() == null || episode.getUrl().trim().isEmpty()) {
                return R.error().message("视频地址不能为空");
            }

            boolean success = movieInfoService.addVideoEpisode(
                    movieId,
                    episode.getTitle().trim(),
                    episode.getUrl().trim(),
                    episode.getDuration() != null ? episode.getDuration().trim() : ""
            );

            if (success) {
                return R.ok()
                        .data("success", true)
                        .message("添加视频集数成功");
            } else {
                return R.error()
                        .message("添加视频集数失败");
            }

        } catch (Exception e) {
            log.error("添加视频集数异常，电影ID: {}", movieId, e);
            return R.error()
                    .message("添加视频集数异常: " + e.getMessage());
        }
    }

    @ApiOperation(value = "删除视频集数")
    @DeleteMapping("deleteVideoEpisode/{movieId}/{episodeIndex}")
    public R deleteVideoEpisode(@PathVariable Integer movieId,
                                @PathVariable Integer episodeIndex) {
        try {
            log.info("删除视频集数，电影ID: {}, 集数索引: {}", movieId, episodeIndex);

            if (episodeIndex < 0) {
                return R.error().message("集数索引不能为负数");
            }

            boolean success = movieInfoService.deleteVideoEpisode(movieId, episodeIndex);

            if (success) {
                return R.ok()
                        .data("success", true)
                        .message("删除视频集数成功");
            } else {
                return R.error()
                        .message("删除视频集数失败，可能是不存在该集数");
            }

        } catch (Exception e) {
            log.error("删除视频集数异常，电影ID: {}, 集数索引: {}", movieId, episodeIndex, e);
            return R.error()
                    .message("删除视频集数异常: " + e.getMessage());
        }
    }

    @ApiOperation(value = "批量更新视频集数")
    @PostMapping("saveVideoEpisodes/{movieId}")
    public R saveVideoEpisodes(@PathVariable Integer movieId,
                               @RequestBody List<VideoEpisode> episodes) {
        try {
            log.info("批量更新视频集数，电影ID: {}, 集数数量: {}", movieId,
                    episodes != null ? episodes.size() : 0);

            if (episodes == null) {
                return R.error().message("集数列表不能为空");
            }

            // 验证数据
            for (int i = 0; i < episodes.size(); i++) {
                VideoEpisode episode = episodes.get(i);
                if (episode.getTitle() == null || episode.getTitle().trim().isEmpty()) {
                    return R.error().message("第" + (i + 1) + "集标题不能为空");
                }
                if (episode.getUrl() == null || episode.getUrl().trim().isEmpty()) {
                    return R.error().message("第" + (i + 1) + "集视频地址不能为空");
                }
            }

            boolean success = movieInfoService.saveVideoEpisodes(movieId, episodes);

            if (success) {
                return R.ok()
                        .data("success", true)
                        .data("count", episodes.size())
                        .message("保存视频集数成功");
            } else {
                return R.error()
                        .message("保存视频集数失败");
            }

        } catch (Exception e) {
            log.error("批量更新视频集数异常，电影ID: {}", movieId, e);
            return R.error()
                    .message("批量更新视频集数异常: " + e.getMessage());
        }
    }

}

