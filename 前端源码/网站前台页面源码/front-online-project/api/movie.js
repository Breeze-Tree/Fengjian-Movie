import request from '@/utils/request'

export default {
  // 获取电影详情（带视频集数）
  getMovieDetailWithVideos(id) {
    return request({
      url: `/filmservice/movie-info/getMovieDetailWithVideos/${id}`,
      method: 'get'
    })
  },
    //电影所有分类
    getAllClassf() {
        return request({
            url: '/filmservice/movie-classf',
            method: 'get'
    })
    },
    ////查询任意多个不连续的id值的电影
    getIndexMovie(idArrays) {
        return request({
            url: '/filmservice/movie-info/tjs',
            method: 'post',
            data: idArrays
        })
    },
    getRecommendationMovie(movieIds) {
        return request({
            url: '/filmservice/movie-info/recommendation?movieIds=23,34,33,37,36,2,12,8',
            method: 'get',
            data: movieIds
        })
    },
    //查询后n-m条电影信息
    getBetweenMovie(n,m) {
        return request({
            url: '/filmservice/movie-info/mIndex/'+n+'/'+m,
            method: 'get'
        })
    },
    //查询后n条电影信息
    getListMovie(num) {
        return request({
            url: '/filmservice/movie-info/mIndex/'+num,
            method: 'get'
        })
    },
    //多条件组合分页查询
    getMovieList(page,limit,searchObj) {
        return request({
            url: '/filmservice/frontmovie/getFrontMovieList/'+page+'/'+limit,
            method: 'post',
            data: searchObj
        })
    },
    //分页条件查询方法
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
    getFrontMovieInfo(id) {
        return request({

            url: '/filmservice/frontmovie/getFrontMovieInfo/'+id,
            method: 'get',

        })
    },
    //根据id查询用户
    getUserId(id) {
        return request({
            //后端Controller路径
            url: '/filmservice/user-info/getUserInfo/'+id,
            method: 'get'
        })
    },
    //根据id修改用户
    updateUserId(id,user) {
        return request({
            //后端Controller路径
            url: '/filmservice/user-info/updateUser/'+id,
            method: 'post',
            data: user
        })
    },
  /**
   * 获取电影详情（会更新对应分类点击量）- 点击海报时调用
   * @param {number} id 电影ID
   * @returns Promise
   */
  getMovieDetail(id) {
    return request({
      url: `/filmservice/movie-info/getMovieDetail/${id}`,
      method: 'get'
    })
  },

  /**
   * 获取电影信息（不更新点击量）
   * @param {number} id 电影ID
   * @returns Promise
   */
  getMovieInfo(id) {
    return request({
      url: `/filmservice/movie-info/getMovieInfo/${id}`,
      method: 'get'
    })
  },
  /**
   * 获取电影详情（会更新点击量）- 点击海报时调用
   * @param {number} id 电影ID
   * @returns Promise
   */
  incrementClickNum(id) {
    return request({
      url: `/filmservice/movie-info/incrementClick/${id}`,
      method: 'post'
    })
  },

}
