import request from '@/utils/request'

export default {
    //注册
    loginUser(userObject) {
        return request({
            url: '/filmservice/user-info/front-login',
            method: 'post',
            data: userObject
    })
    },
     //根据token获取用户信息
     getTokenUser() {
        return request({
            url: '/filmservice/user-info/getTokenUser',
            method: 'get'
    })
    }
}