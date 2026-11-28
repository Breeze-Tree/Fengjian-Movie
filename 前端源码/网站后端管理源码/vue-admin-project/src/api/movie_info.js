import request from '@/utils/request'


export default {
  addMovieInfo(movieInfo) {
    return request({
      url: '/filmservice/movie-info',
      method: 'post',
      data: movieInfo

    })
  },
  // 修改电影信息 - 新增这个接口
  updateMovie(movieId, movieInfo) {
    return request({
      url: `/filmservice/movie-info/updateMovie/${movieId}`,
      method: 'post',  // 或者 post，根据后端接口
      data: movieInfo
    })
  },
  getAllClassfList() {
    return request({

      url: '/filmservice/movie-classf',
      method: 'get',

    })
  },//分页条件查询方法
  //三个参数：当前页，每页记录条数，条件封装对象
  getMovieInfoPageList(page,limit,searchObj){
    return request({
      //后端Controller路径
      url: '/filmservice/movie-info/moreCondtionPageList/'+page+'/'+limit,
      method: 'post',
      data: searchObj
    })
  },
  //根据id查询电影信息
  getMovieInfoById(id) {
    return request({

      url: '/filmservice/movie-info/getMovieInfo/'+id,
      method: 'get',

    })
  },

  //查询所有电影信息
  getAllMovieInfoList(){
    return request({
        url: '/filmservice/movie-info/listMovie',
      method: 'get'
    })
  },
  //查询所有电影数
  getAllMovieCount(){
    return request({
        url: '/filmservice/movie-info/movieCount',
      method: 'get'
    })
  }, // 删除电影
  deleteMovie(id) {
    return request({
      url: `/filmservice/movie-info/${id}`,  // 确保路径正确
      method: 'delete'
    })
  },

  // 获取电影详情（带视频集数）
  getMovieDetailWithVideos(id) {
    return request({
      url: `/filmservice/movie-info/getMovieDetailWithVideos/${id}`,
      method: 'get'
    })
  },

  // 获取电影的视频集数列表
  getVideoEpisodes(movieId) {
    return request({
      url: `/filmservice/movie-info/getVideoEpisodes/${movieId}`,
      method: 'get'
    })
  },

  // 添加视频集数
  addVideoEpisode(movieId, videoInfo) {
    return request({
      url: `/filmservice/movie-info/addVideoEpisode/${movieId}`,
      method: 'post',
      data: videoInfo
    })
  },

  // 删除视频集数
  deleteVideoEpisode(movieId, episodeIndex) {
    return request({
      url: `/filmservice/movie-info/deleteVideoEpisode/${movieId}/${episodeIndex}`,
      method: 'delete'
    })
  },

  // 批量保存视频集数
  saveVideoEpisodes(movieId, episodes) {
    return request({
      url: `/filmservice/movie-info/saveVideoEpisodes/${movieId}`,
      method: 'post',
      data: episodes
    })
  }

}
