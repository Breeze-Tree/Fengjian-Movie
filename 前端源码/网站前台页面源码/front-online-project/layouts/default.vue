<template>
    <div class="in-wrap">
      <!-- 公共头引入 -->
      <header id="header">
        <section class="container">
          <h1 id="logo">
            <a href="#" title="风间逐影">
<!--              <h2 style="color: white; font-size: 40px;margin-top: -50px" >风间学苑</h2>-->
              <img src="~/assets/img/in.jpg" width="300px" height="300px" alt="风间逐影">
            </a>
          </h1>
          <div class="h-r-nsl">
            <ul class="nav">
              <router-link to="/" tag="li" class="router" active-class="current" exact>
                <a>首页</a>
              </router-link>
              <router-link to="/movie" class="router"  tag="li" active-class="current">
                <a>课程</a>
              </router-link>
              <router-link to="/ucenter/" class="router"  tag="li" active-class="current">
                <a>个人中心</a>
              </router-link>
              <!-- <router-link to="/article" tag="li" active-class="current">
                <a>文章</a>
              </router-link>
              <router-link to="/qa" tag="li" active-class="current">
                <a>问答</a>
              </router-link> -->
            </ul>
            <!-- / nav -->
          <ul class="h-r-login">
            <li v-if="!loginInfo.id" id="no-login">
              <a href="/login" title="登录">
                <em class="icon18 login-icon">&nbsp;</em>
                <span class="vam ml5">登录</span>
              </a><a> |</a>
              <a href="/register" title="注册">
                <span class="vam ml5">注册</span>
              </a>
            </li>
          <!-- <li v-if="loginInfo.id" id="is-login-one" class="mr10">
            <a id="headerMsgCountId" href="#" title="消息">
            <em class="icon18 news-icon">&nbsp;</em>
            </a>
            <q class="red-point" style="display: none">&nbsp;</q>
          </li> -->
          <li v-if="loginInfo.id" id="is-login-two" class="h-r-user">
            <a href="/ucenter" title>
              <img
                :src="this.loginInfo.avatar"
                width="30" height="30"
                class="vam picImg" alt >
              <span id="cuserName"  class="vam disIb">{{ this.loginInfo.username }}</span>
            </a>

            <a href="javascript:void(0);" title="退出" @click="logout()" class="ml5">退出</a>
          </li>
        <!-- /未登录显示第1 li；登录后显示第2，3 li -->
          </ul>
            <ul class="h-r-search">
              <aside class="">
                <form :action="'/movie/find?str='+this.findString" method="post">
                  <label class="h-r-s-box">
                    <input type="text" placeholder="搜索课程名" v-model="findString" value>
                    <button type="submit" class="s-btn">
                      <em class="icon18">&nbsp;</em>
                    </button>
                  </label>
                </form>
              </aside>
            </ul>


          </div>
          <aside class="mw-nav-btn">
            <div class="mw-nav-icon"></div>
          </aside>
          <div class="clear"></div>
        </section>
      </header>
      <!-- /公共头引入 -->
      <nuxt/>
      <!-- AI助手组件 -->
      <client-only>
        <AIChat />
      </client-only>
      <!-- 公共底引入 -->
      <footer id="footer">
        <section class="container">
          <div class="end">
            <h4 class="hLh30">
              <span class="fsize18 f-fM c-999">友情链接</span>
            </h4>
            <ul class="of flink-list">
              <li>
                <!-- <a href="http://www.atguigu.com/" title="" target="_blank"></a> -->
              </li>
            </ul>
            <div class="clear"></div>
          </div>
          <div class="b-foot">
            <section class="fl col-7">
              <section class="mr20">
                <section class="b-f-link">
                  <a href="#" title="关于我们" target="_blank">关于我们</a>|
                  <a href="#" title="联系我们" target="_blank">联系我们</a>|
                  <a href="#" title="帮助中心" target="_blank">帮助中心</a>|
                  <a href="#" title="资源下载" target="_blank">资源下载</a>|
                  <!-- <span>服务热线：010-56253825(北京) 0755-85293825(深圳)</span> -->
                  <span>Email：2823930144@qq.com</span>
                </section>
                <section class="b-f-link mt10">
                  <span>©版权均归'风间'所有</span>
                </section>
              </section>
            </section>
            <div class="clear"></div>
          </div>
        </section>
      </footer>
      <!-- /公共底引入 -->
    </div>
  </template>
  <script>
  import "~/assets/css/reset.css";
  import "~/assets/css/theme.css";
  import "~/assets/css/global.css";
  import "~/assets/css/web.css";
  import cookie from 'js-cookie';
  import userApi from '@/api/login'

  export default {
    data() {
      return {
        findString: '',
        token: '',
        loginInfo: {
          id: "",
          username: '',
          email: '',
          nickname: '',
          role:"",
          avatar:"",
        }
      }
    },
    created() {
      this.showInfo()
    },
    methods: {
      //从token中获取信息
      showInfo(){
        var userStr = cookie.get('fjzy_ucenter')
        //把字符串转化为json对象
        if(userStr){
          // var userStr1 = JSON.stringify(userStr);
          this.loginInfo = JSON.parse(userStr)
        }
      },
      logout() {
        //debugger
        cookie.set('fjzy_ucenter', '', {domain: 'localhost'})
        cookie.set('fjzy_token','', {domain: 'localhost'})
        this.loginInfo = {}
        //跳转页面
        window.location.href="/login"
      }
  }}
  </script>
  <style scoped>
    .nav {
      width: 600px;
      margin: 0 auto;
    }
    #header{
      /* background-color:#1a1a1a; */
      background-color: black;
    }
    #logo img{
      margin-top: -80px;
    }
    .end{
      height: 10px;
    }
    #footer{
      height: 120px;
    }
    .router{

      margin-left: 70px ;
      padding-right: 0px;
    }
  </style>
<style>
/* 全局样式，不添加 scoped */
/* 确保AI助手按钮在最上层 */
.ai-floating-btn {
  z-index: 10000 !important;
}

/* 确保AI聊天窗口在最上层 */
.ai-chat-window {
  z-index: 9999 !important;
}
</style>
