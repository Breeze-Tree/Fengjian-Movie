import request from '@/utils/request'


export default {
  addBannerInfo(banner) {
    return request({
      url: '/filmservice/banner/addBanner',
      method: 'post',
      data: banner
      
    })
  },
  //根据id查询banner信息
  getBannerInfoById(id) {
    return request({
      url: '/filmservice/banner/get/'+id,
      method: 'get',
      
    })
  },
  //根据id修改banner信息
  updateBannerInfoById(banner) {
    return request({

      url: '/filmservice/banner/update',
      method: 'put',
      data: banner
    })
  },
 
 //查询前两条banner数据
 getListBanner() {
    return request({
      url: '/filmservice/banner/getAllBanner',
      method: 'get'
    })
  },
  //逻辑删除banner信息
  deleteBanner(id){
    return request({
        //后端Controller路径
        url: '/filmservice/banner/remove/'+id,
        method: 'delete'
    })
  },
  //分页条件查询方法
    //三个参数：当前页，每页记录条数，条件封装对象
    getBannerInfoPageList(page,limit,searchObj){
    return request({
        //后端Controller路径
        url: '/filmservice/banner/pageBanner/'+page+'/'+limit,
        method: 'get',
        data: searchObj
    })
  }
}