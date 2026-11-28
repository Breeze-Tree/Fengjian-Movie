import axios from 'axios'
import { MessageBox, Message } from 'element-ui'
import cookie from 'js-cookie'
import qs from 'qs'
 

//创建axios实例
const service = axios.create({
    baseURL: 'http://localhost:9001', //api的base_url
    timeout: 20000 //请求超时时间
})

// http request拦截器
service.interceptors.request.use(
    config => {
        //debugger
        if (cookie.get('fjzy_token')) {
            config.headers['token'] = cookie.get('fjzy_token');
        }
        config.paramsSerializer = function (params) {
            return qs.stringify(params, { arrayFormat: 'repeat' })
          }
        return config
    },
    err => {
    return Promise.reject(err);
}
)

export default service