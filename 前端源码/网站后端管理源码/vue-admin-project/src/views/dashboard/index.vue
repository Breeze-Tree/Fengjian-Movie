<template>
  <!-- <div class="dashboard-container">
    <div class="dashboard-text">name:{{ this.user.username }}</div>
  </div> -->
  <div class="uimini-main layui-top-box">
        <div class="ui-row layui-col-space10">

            <div class="ui-col-md1">
                <div class="col-xs-6 col-md-3">
                    <div class="panel layui-bg-cyan">
                        <div class="panel-body">
                            <div class="panel-title">
                                <span class="label">实时</span>
                                <h5>课程总数：</h5>
                            </div>
                            <div class="panel-content">
                                <h1 class="no-margins">{{this.movienum}} 部</h1>
                                <small>当前课程的总记录数</small>
                            </div>
                        </div>
                    </div>
                </div>
            </div>

            <div class="ui-col-md2">
                <div class="col-xs-6 col-md-3">
                    <div class="panel layui-bg-blue">
                        <div class="panel-body">
                            <div class="panel-title">
                                <span class="label2 pull-right layui-bg-cyan">实时</span>
                                    <h5>网站注册人数：</h5>
                            </div>
                            <div class="panel-content">
                                <h1 class="no-margins"> {{this.usernum}}人</h1>
                                <small>目前本网站的注册总人数</small>
                            </div>
                        </div>
                    </div>
                </div>
            </div>

            <!-- <div class="ui-col-md1">
                <div class="col-xs-6 col-md-3">
                    <div class="panel layui-bg-green">
                        <div class="panel-body">
                            <div class="panel-title">
                                <span class="label pull-right layui-bg-orange">实时</span>
                                <h5>总成交订单数</h5>
                            </div>
                            <div class="panel-content">
                                <h1 class="no-margins">3 个</h1>
                                <small>已经完成的订单总记录数</small>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
            <div class="ui-col-md1 ">
                <div class="col-xs-6 col-md-3">
                    <div class="panel layui-bg-orange">
                        <div class="panel-body">
                            <div class="panel-title">
                                <span class="label">实时</span>
                                <h5>总盈利</h5>
                            </div>
                            <div class="panel-content">
                                <h1 class="no-margins">￥1200 </h1>
                                <small>目前的总收入</small>
                            </div>
                        </div>
                    </div>
                </div>
            </div> -->
        </div>
        <div class="ui-box">
          <div class="ui-col">
              <div class="uiuuu">
                  <blockquote class="ui-elem">
                      <p>1.本毕业设计基于 SpringBoot+Mybatis-plus 框架的前后端分离的“教育资源在线分享网站系统”，包含Springboot、Mybatis-Plus、MySQL、Element-ui、千问API大模型等相关技术。</p>
                      <p>2.编程语言使用 java。后端使用的 SpringBoot 框架，它具有简化依赖、简化配置、简化部署、简化监控等优点。</p>
                      <p>3.使用 MySQL 作为数据库，并用 Navicat 数据库管理工具管理。数据库中包含了海量课程信息、资源，以及用户的信息。</p>
                      <p>4.数据分析功能运用基于 JavaScript 的开源可视化图表库——ECharts</p>
                  </blockquote>
              </div>
          </div>
        </div>

    </div>

</template>

<script>
import { mapGetters } from 'vuex'
import movie_user from '@/api/movie_user'
import movie_info from '@/api/movie_info'

export default {
  data() {
    return{
      user: {
        username: "",
        role: "",
        password: "",
        nickname: "",
        email: "",
        deleted: 0,
        poem:"",
        image: "",
        avater: ""  //头像
      },
      movienum: 0,
      usernum: 0,
      name: 'Dashboard',

    }
  },
  // computed: {
  //   // ...mapGetters([
  //   //   'name',
  //   //   'roles'
  //   // ])
  // },
  created() {

    const queryString = window.location.search;
    const urlParams = new URLSearchParams(queryString);
    const idParam = urlParams.get('str');
    if(!idParam){
      window.location.href = "http://localhost:3000"
    }else{
      this.getUserById(idParam)
      this.getAllMovieCount()
      this.getAllUserCount()
    }
    console.log(idParam);


  },
  methods: {
    //获取所有电影总数
      getAllMovieCount(){
          movie_info.getAllMovieCount()
              .then(response =>{
                  this.movienum = response.data.movieCount
              })
      },
      //获取所有用户总数
      getAllUserCount(){
        movie_user.getAllUserCount()
              .then(response =>{
                  this.usernum = response.data.userCount
              })
      },
      //根据用户id查询用户信息
      getUserById(id) {
          movie_user.getUserId(id)
              .then(response => {
                  this.user = response.data.byId
              })
      },
  }
}
</script>

<style rel="stylesheet/scss" lang="scss" scoped>
.dashboard {
  &-container {
    margin: 30px;
  }
  &-text {
    font-size: 30px;
    line-height: 46px;
  }
}

.ui-row{
  display: flex;
  margin-top: 30px;
  margin-left:1%;
  flex-direction:row;
  align-items: center;
}

.ui-col-md1{
  width: 300px;
  height: 150px;
  color: white;
  padding-bottom: 20px;
  // text-align: center;

  border-radius: 4px;
  background-color: rgb(37, 55, 71);
  margin-left: 10px;
}
.ui-col-md2{
  width: 300px;
  height: 150px;
  color: white;
  padding-bottom: 20px;
  // text-align: center;

  border-radius: 4px;
  background-color: rgb(23, 124, 247);
  margin-left: 10px;
}
.panel-body{
  position:absolute;
  margin-top: -6px;
}
.panel-title{
  margin-left: 20px;
}
.label{
  position:absolute;
  margin-left: 250px;
  color: white;
  font-size:12px;
  padding: 2px 2px 2px 2px;
  border-radius: 4px;
  background-color: rgb(23, 124, 247);
}
.label2{
  position:absolute;
  margin-left: 250px;
  color: white;
  font-size:12px;
  padding: 2px 2px 2px 2px;
  border-radius: 4px;
  background-color: rgb(37, 55, 71);
}
.panel-content{
  margin-left: 100px;
}
.ui-box{
  height: 165px;
  margin-top: 20px;
  margin-left:2%;
  background-color: rgba(190, 190, 190, 0.5);
}
.ui-col{
  width: 5px;
  height: 165px;
  background-color: rgb(5, 237, 133);
}
.uiuuu{
  position:absolute;
  margin-left: -20px;
}
// small{
//   margin-left: -20px;
// }
// .layui-row{
//   display: flexbox;
//   flex-direction:row;
//   align-items: center;
// }

</style>
