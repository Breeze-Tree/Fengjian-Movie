import request from '@/utils/request'

export default {
    //注册
    registerUser(userObject) {
        return request({
            url: '/filmservice/user-info/register',
            method: 'post',
            data: userObject
    })
    }
}