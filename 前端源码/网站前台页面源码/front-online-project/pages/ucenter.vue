<template>
    <div class="uf-a">
        <div class="uf-b">
        <ul class="ul-a"><img style="width:90px; height:90px; border-radius: 50px; margin-top: 20px;margin-left: 0px;"
                class="vam picImg" :src="this.loginInfo.avatar" alt="">
            <i style="padding-bottom: 10px;"></i>
            <i style="font-size: 15px;padding-bottom: 5px;">{{this.loginInfo.username}}</i>
            <i>{{this.loginInfo.nickname}}</i></ul>

        <ul class="ul-b">
            <li @click="click(1)" :class=" {l: nl == 1 }"><nuxt-link    class="nu"  to="/ucenter">个人首页</nuxt-link></li>
            <li @click="click(1)" :class=" {l: nl == 1 }"><nuxt-link    class="nu"  to="/ucenter/private">个人资料</nuxt-link></li>
            <li  @click="click(2)" :class="{ l: nl == 2} "><nuxt-link to="/ucenter/collect" class="nu">我的收藏</nuxt-link></li>
<!--            <li @click="click(3)" :class="{ l: nl == 3 }"><nuxt-link to="/ucenter/update"  class="nu"  >修改个人信息</nuxt-link></li>-->
            <li @click="click(3)" :class="{ l: nl == 3 }"><nuxt-link to="/ucenter/upPasswork"  class="nu"  >修改密码</nuxt-link></li>
            <li @click="manager()" v-show="m">后台管理</li>
            <li @click="click(4)" :class="{ l: nl == 4 }"><span  class="nu" @click="exit()"   >退出</span></li>
        </ul>
        <nuxt-child/>
        </div>
        <!-- <div class="uf-c">
            <div class="uf-d">
                个人中心资料页面
            </div>
        </div> -->

    </div>
</template>

<script>
import cookie from 'js-cookie';

    export default {
        data() {
            return {
                nl: 0,
                n: 1,
                m: false,   //控制后台管理按钮
                token: '',
                loginInfo: {
                id: "",
                username: '',
                email: '',
                nickname: '',
                role:0
                }
            }
        },
        created() {

            this.$nextTick(() => {
                if (process.client) {
                    // 只在客户端执行的代码
                    // 在这里可以安全地使用 window 对象
                    // 例如：window.innerWidth，window.open() 等等
                    window.scrollTo(0, 130);

                }
            })
            this.showInfo()

        //   console.log(this.loginInfo)
        },
        methods: {
            //从token中获取信息
            showInfo(){
                var userStr = cookie.get('fjzy_ucenter')
                //把字符串转化为json对象
                if(userStr){
                    // var userStr1 = JSON.stringify(userStr);
                    this.loginInfo = JSON.parse(userStr)
                    if(this.loginInfo.role == 2){
                        this.m = true
                        console.log(this.loginInfo.role)
                    }
                }else{
                    this.$router.push( {path: '/login'})
                }
            },
            logout() {
                //debugger
                cookie.set('fjzy_ucenter', '', {domain: 'localhost'})
                cookie.set('fjzy_token','', {domain: 'localhost'})
                this.loginInfo = {}
                //跳转页面
                window.location.href="/"
            },
            click(num){

                    this.nl = num
                    console.log(this.nl)

            },
            manager(){

                window.location.href = "http://localhost:9528/?str=" + this.loginInfo.id;
            },
            exit(){
                //debugger
                cookie.set('fjzy_ucenter', '', {domain: 'localhost'})
                cookie.set('fjzy_token','', {domain: 'localhost'})
                this.loginInfo = {}
                //跳转页面
                this.$router.push({path: '/login'})
            }
        }
    }
</script>
<style scoped>
    .m{

    }
    i{
        font-weight: bold;
        font-size: 12px;
        color: black;


        /* margin-top: 10px; */
    }
    .ul-a{
        display: flex;
        width: 100%;
        height: 35%;
        /* background-color: antiquewhite; */
        flex-direction:column;
        align-items: center;

        border-radius: 20px;
    }

    .l {
        color: black;
    }
    .ul-b{
        display: flex;
        widows: 100%;
        height: 65%;
        text-decoration: none;
        /* background-color: antiquewhite; */
        flex-direction:column;
        align-items: center;
        border-radius: 20px;
    }
    /* #nuxt{

        color: white;
    } */
    .nu{
        color:rgb(255, 255, 255);
        text-decoration: none;
    }
    /* li:hover{
        color: black;
    } */
    li{
        width: 100px;
        height: 20px;
        color: white;
        margin-top: 30px;
        font-weight: bold;
        font-size: 15px;
        text-align: center;
        text-decoration: none;
        /* padding-top: 20px; */
        display: flexbox;
    }
    .uf-a{
        width: 100%;
        height: 860px;
        display: flex;
        flex-direction:row;
        align-items: center;
        /* background-image: url('~/assets/img/bg/H8KDMRWS0292.jpg');No-Face */
        background-image: url('~/assets/img/movie_details_bg.jpg');
        background-size: cover;
        background-repeat: no-repeat;
        background-position: center;
    }
    .uf-b{
        width: 300px;
        height: 70%;
        display: flexbox;
        margin-left: 260px;
        /* margin-top: 300px; */
        background-color: rgba(255, 255, 255, 0.5);
        border: 1.25px solid #e7fafb;
        border-radius: 20px;
    }
    /* .uf-c{
        width: 800px;
        height: 70%;
        display: flexbox;
        margin-left: 20px;
        margin-top: 0px;
        background-color: rgb(148, 215, 227);
        border: 1.25px solid #e7fafb;
        border-radius: 20px;
    }
    .uf-d{
        width: 600px;
        height: 100%;
        display: flexbox;
        margin-left: 100px;
        background-color: rgb(178, 253, 228);
        border: 1.25px solid #e7fafb;
        border-radius: 20px;
    } */
</style>
