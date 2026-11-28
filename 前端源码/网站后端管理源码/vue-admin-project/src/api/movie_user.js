import request from '@/utils/request'
// 模板提供的组件，axios的封装

export default {
    // 分页条件查询方法
    // 三个参数：当前页，每页记录条数，条件封装对象
    getMovieUserPageList(page,limit,searchObj) {
        return request({
            //后端Controller路径
            url: '/filmservice/user-info/moreCondtionPageList/'+page+'/'+limit,
            //提交方式
            method: 'post',
            //传递条件对象，此处传递的是json数据，因此用data
            data: searchObj
        })
    },
    deleteUserId(id) {
        return request({
            //后端Controller路径
            url: '/filmservice/user-info/'+id,
            method: 'delete'
        })
    },
    //添加保存用户/
    saveUser(user) {
        return request({
            //后端Controller路径
            url: '/filmservice/user-info/addUser',
            method: 'post',
            data: user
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
    //查询所有用户总数
    getAllUserCount(){
      return request({
          url: '/filmservice/user-info/userCount',
        method: 'get'
      })
    },
  // 查询近三个月用户注册趋势
  getRegisterTrend() {
    return request({
      url: '/filmservice/user-info/registerTrend',
      method: 'get'
    })
  },

}
