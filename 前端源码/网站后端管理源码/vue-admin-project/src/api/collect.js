import request from '@/utils/request'

export default {

  //获取各电影类型的收藏统计
  getCollectStatByType(){
    return request({
      url: '/filmservice/collect/stat/type',
      method: 'get'
    })
  },

//查询所有收藏数信息
getAllCollectInfoList(){
  return request({
    url: '/filmservice/collect/listAll',
    method: 'get'
  })
},
  //保存收集信息
  saveCollect(collect) {
    return request({
      url: '/filmservice/collect/addCollect',
      method: 'post',
      data: collect
    })
  },
  //删除收藏信息
  deleteCollect(id) {
    return request({
      //后端Controller路径
      url: '/filmservice/collect/'+id,
      method: 'delete'
    })
  },
  //分页条件查询方法
  //三个参数：当前页，每页记录条数，条件封装对象
  getMovieCollectPageList(page,limit,searchObj) {
    return request({
      //后端Controller路径
      url: '/filmservice/collect/moreCondtionPageList/'+page+'/'+limit,
      //提交方式
      method: 'post',
      //传递条件对象，此处传递的是json数据，因此用data
      data: searchObj
    })
  },
}
