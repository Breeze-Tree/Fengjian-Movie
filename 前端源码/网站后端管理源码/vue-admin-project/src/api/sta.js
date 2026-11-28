import request from '@/utils/request'

export default {
  // 生成统计数据
  createStaData(day) {
    return request({
      url: '/moviestatistics/sta/registerCount/' + day,
      method: 'post',
      baseURL: 'http://localhost:9003'      //将请求打到 9003，不加会请求到9001
    })
  },
  // 获取统计数据
  getDataSta(searchObj) {
    return request({
      url: `/moviestatistics/sta/showData/${searchObj.type}/${searchObj.begin}/${searchObj.end}`,
      method: 'get',
      baseURL: 'http://localhost:9003'      //将请求打到 9003，不加会请求到9001
    })
  }
}
