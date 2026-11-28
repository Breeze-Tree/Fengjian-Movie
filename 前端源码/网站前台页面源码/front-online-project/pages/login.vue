<template>
    <div class="main">
<!--        <el-alert v-if="this.loginInfo"-->
<!--            title="您还未登录，请登录!"-->
<!--            type="error"-->
<!--            center-->
<!--            show-icon>-->
<!--        </el-alert>-->
        <div class="title">
            <a class="active" href="/login">登录</a>
            <span>·</span>
            <a href="/register">注册</a>
        </div>
        <div class="sign-up-container">
        <el-form ref="userForm" :model="user">
            <el-form-item class="input-prepend restyle" prop="username" :rules="[{required: true, message: '请输入用户名',trigger: 'blur' },
            ]">
                <div>
                    <el-input  type="text" placeholder="用户名" v-model="user.username"/>
                    <i class="iconfont icon-phone"/>
                </div>
            </el-form-item>
            <el-form-item class="input-prepend" prop="password" :rules="[{ required:true, message: '请输入密码',trigger: 'blur' }]">
                <div>
                    <el-input type="password" placeholder="密码" v-model="user.password"/>
                    <i class="iconfont icon-password"/>
                </div>
            </el-form-item>
            <div class="btn">
                <input type="button" class="sign-in-button" value="登录" @click="submitLogin()">
            </div>
        </el-form>
        <!--更多登录方式-->
        <!-- <div class="more-sign">
            <h6>社交帐号登录</h6>
            <ul>
                <li>
                    <a id="weixin" class="weixin" target="_blank" href="http://qy.free.idcfengye.com/api/ucenter/weixinLogin/login">
                        <i class="iconfont icon-weixin"/>
                    </a>
                </li>
            <li>
                <a id="qq" class="qq" target="_blank" href="#"><i class="iconfont icon-qq"/></a></li>
            </ul>
        </div> -->
    </div>
</div>
</template>
<script>
import '~/assets/css/sign.css'
import '~/assets/css/iconfont.css'
import cookie from 'js-cookie'
import loginApi from '@/api/login'

export default {
    layout: 'sign',
    data () {
        return {
            user:{
                username:'',
                password:''
            },
            loginInfo:{}
        }
    },
    created(){
        this.init()
        // 刚进入登录页就提示
        this.$nextTick(() => {
          const msg = this.$message.warning({
            message: '您还未登录，请登录!',
            type: 'warning',
            customClass: 'reg-center'   // 👈 单独类名
          })
          setTimeout(() => msg.close(), 3000)
        })


    },
methods: {
    init(){
       // alert('您还未登录，请登录!');

    },
    submitLogin(){
    loginApi.loginUser(this.user)
        .then(response => {
            if(response.data.success){

                //把token存在cookie中、也可以放在localStorage中
                cookie.set('fjzy_token', response.data.data.token, { domain:'localhost' })
                 //提示登录成功
                 this.$message({
                        type: 'success',
                        message: "登录成功"
                    })
                //登录成功根据token获取用户信息
                loginApi.getTokenUser()
                    .then(response => {
                        this.loginInfo=response.data.data.byId
                        console.log(this.loginInfo)
                        //将用户信息记录到cookie里
                        cookie.set('fjzy_ucenter', JSON.stringify(this.loginInfo), { domain: 'localhost'})

                        //跳转页面
                        window.location.href="/";
                        // this.$router.push({ path: '/'})
                })
            }else{
                 //提示登录失败
                 this.$message({
                        type: 'erro',
                        message: "账号信息错误或账号被封禁！"
                    })
            }
    })
},
    checkPhone (rules, value, callback) {
        //debugger
        if (!(/^1[34578]\d{9}$/.test(value))) {
            return callback(new Error('手机号码格式不正确'))
        }
        return callback()
        }
        }
    }
</script>
<style>
.reg-center .el-message__content {
  text-align: center;
  width: 80%;
}
.el-form-item__error{
    z-index: 9999999;
}
</style>
