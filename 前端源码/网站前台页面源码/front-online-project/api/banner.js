import request from '@/utils/request'

export default {
    //查询Banner信息
    getListBanner() {
        return request({
            url: '/filmservice/banner/getAllBanner',
            method: 'get'
    })
    }
}