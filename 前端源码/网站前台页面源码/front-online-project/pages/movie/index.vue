<template>
      <div id="app" class="bg-fa of">
        <!-- /课程列表 开始 -->
        <section class="container">
          <!-- <header class="comm-title">
            <h2 class="fl tac">
              <span class="c-333">全部电影</span>
            </h2>
          </header> -->
          <section class="c-sort-box">
            <section class="c-s">
              <div class="row movie-content">
                <div class="a" style="padding-right: 255px;">
                  <h6 class="title">排序：
                    <div class="qbox">
                  <button @click="searchclassf(0,0,0,-1,1)" :class="{ a1: a1Index == -1 }">默认</button>
                  <button @click="searchclassf(0,0,0,1,1)" :class="{ a1: a1Index == 1 }">评分</button>
                  <button @click="searchclassf(0,0,0,2,1)" :class="{ a1: a1Index == 2 }">最新更新时间</button>
                      </div>
                  </h6>
				        </div>
              </div>
<!--            <div class="row movie-content">-->
<!--                <div class="b" style="padding-right: 367px;">-->
<!--                  <h6 class="title">地区：-->
<!--                    <div class="qbox">-->
<!--                  <button @click="searchclassf(0,null,0,-1,2)"   :class="{ b1: b1Index == -1 }">全部</button>-->
<!--                  <button @click="searchclassf(0,moviec.classRegion,0,index,2)"  :class="{ b1: b1Index == index }" v-for="(moviec,index) in movieClassfList" :key="index" onclick="">{{moviec.classRegion}}</button>-->
<!--                    </div>-->
<!--                  </h6>-->
<!--                </div>-->
<!--			        </div>-->

              <div class="row movie-content">
                  <div class="c" style="padding-right: 115px;">
                      <h6 class="title">类型：
                        <div class="qbox">
                          <button @click="searchclassf(null,0,0,-1,3)" :class="{ c1: c1Index == -1 }">全部</button>
                          <button @click="searchclassf(moviec.id,0,0,index,3)" :class="{ c1: c1Index == index }" v-for="(moviec,index) in movieClassfList" :key="index">{{ moviec.className }}</button>
                        </div>
                      </h6>
                  </div>
              </div>

              <div class="row movie-content">
                  <div class="d" style="padding-right: 90px;">
                      <h6 class="title">年份：
                        <div class="qbox">
                      <button @click="searchclassf(0,0,null,-1,4)" :class="{ d1: d1Index == -1 }">全部</button>
                      <button  @click="searchclassf(0,0,moviec.classYear,index,4)" :class="{ d1: d1Index == index }" v-for="(moviec,index) in movieClassfList" :key="index">{{ moviec.classYear == -100 ? '2010-更早' : moviec.classYear }}</button>
                        </div>
                      </h6>
                  </div>
              </div>

              <div class="clear"></div>
            </section>

            <div class="mt40">
              <!-- /无数据提示 开始-->
              <section class="no-data-wrap"  v-if="movieList.total==0">
                <em class="icon30 no-data-ico">&nbsp;</em>
                <span class="c-666 fsize14 ml10 vam">没有相关数据，小编正在努力整理中...</span>
              </section>
              <!-- /无数据提示 结束-->
              <article class="comm-course-list" v-if="movieList.total > 0">
                <ul class="of" id="bna">
                  <li v-for="item in this.movieList.items" :key="item.id">
                    <div class="cc-l-wrap">
                      <section @click="handleImageClick(item.id)"  class="course-img">
                        <img :src="item.movieImg" class="img-responsive" >
                        <div class="cc-mask">
                          <a style="margin-top: -80px;" :href="'/movie/'+item.id" :title="item.movieType" class="comm-btn c-btn-1">豆瓣：{{item.movieScore}}</a>
                        </div>
                        <div class="cc-mask">
                          <a style="margin-top: 160px;" :href="'/movie/'+item.id" :title="item.movieType" class="com-btn-a">{{item.movieAuthor}}</a>
                        </div>
                      </section>
                      <h3 class="hLh30 txtOf mt10">
                        <a :href="'/movie/'+item.id" :title="item.movieName" class="course-title fsize18 c-fff">{{item.movieName}}</a>
                      </h3>
                      <section class="mt10 hLh20 of">
                        <span class="fr jgTag ">
                          <i class="c-fff fsize12 f-fA">{{ item.movieTime }} min</i>
                        </span>
                        <span class="fl jgAttr c-ccc f-fA">
                          <i class="c-999 f-fA">4k</i>
                          |
                          <i class="c-fff f-fA">{{item.movieRegion}}</i>
                        </span>
                      </section>
                    </div>
                  </li>

                </ul>
                <div class="clear"></div>
              </article>
            </div>
            <!-- 公共分页 开始 -->
            <div>
              <div class="paging">
              <!-- undisable这个class是否存在，取决于数据属性hasPrevious -->
              <a :class="{undisable: !movieList.hasPrevious}" href="#" title="首页"
                @click.prevent="gotoPage(1)">首
              </a>
              <a :class="{undisable: !movieList.hasPrevious}" href="#" title="前一页"
                @click.prevent="gotoPage(movieList.current-1)">&lt;
              </a>
              <a
                v-for="page in movieList.pages" :key="page" :class="{current: movieList.current == page, undisable: movieList.current == page}" :title="'第'+page+'页'"
                href="#"
                @click.prevent="gotoPage(page)">{{ page }}
              </a>
              <a :class="{undisable: !movieList.hasNext}"
                href="#"
                title="后一页"
                @click.prevent="gotoPage(movieList.current+1)">&gt;
              </a>
              <a :class="{undisable: !movieList.hasNext}"
                href="#"
                title="末页"
                @click.prevent="gotoPage(movieList.pages)">末
              </a>
              <div class="clear"/>
              </div>
            </div>
            <!-- 公共分页 结束 -->
          </section>
        </section>
        <!-- /课程列表 结束 -->
      </div>
    </template>
    <script>
import mvoieApi from '@/api/movie'

export default {
    data() {
      return {
        page: 1,    //当前页\
        movieList: [],  //电影列表
        movieClassfList: [],  //分类集合
        searchObj: {},  //查询表单对象
        oneIndex: -1,
        movieScore: -1, //评分
        idSort: -1, //最新
        all: "",   //全部
        bclass: "",
        a1Index: -1 ,
        b1Index: -1 ,
        c1Index: -1 ,
        d1Index: -1


      }
    },
    created() {
      this.initMovieFirst()
      this.initClassf()
    },
    methods: {
      //查询第一数据
      initMovieFirst() {
        mvoieApi.getMovieList(1,24,this.searchObj)
          .then(response => {
            this.movieList = response.data.data
            // console.log(this.movieList)
          })
      },
      //查询分类
      initClassf() {
        mvoieApi.getAllClassf()
          .then(response => {
            this.movieClassfList = response.data.data.items
            // console.log(this.movieClassfList)
          })
      },
      //分页切换
      gotoPage(page) {
        mvoieApi.getMovieList(page,24,this.searchObj)
          .then(response => {
            this.movieList = response.data.data
          })
      },
      //点击分类查询电影
      searchclassf(classfid,classR,classY,index,bclass) {
        if(bclass == 1){
          this.a1Index =index
          if(index == 1) {
            this.searchObj.id = null
            this.searchObj.movieScore = 1
          }else if(index == 2) {

            this.searchObj.movieScore = null
            this.searchObj.id = 1

          }else {
            this.searchObj.id = null
            this.searchObj.movieScore = null
            // this.searchObj.movieTime = null
          }
          console.log(this.a1Index)
        }else if(bclass == 2) {
          this.b1Index = index
        }else if(bclass == 3) {
          this.c1Index = index
        }else{
          this.d1Index = index
        }
        if(classfid != 0) {
          this.searchObj.movieType = classfid

        }
        // if(classR != 0){
        //   this.searchObj.movieRegion = null
        // }else
         if(classR != 0) {
          this.searchObj.movieRegion = classR
        }
        if(classY != 0) {
          this.searchObj.movieYear = classY
        }

        console.log(classfid)
        // console.log(this.searchObj.id)
        this.gotoPage(1)
      },
      handleImageClick(id) {
    //  window.location.href = '/movie/'+item.id;
      this.$router.push( {path: '/movie/'+id})
   },

    }

}
</script>
<style scoped>
  button {
    background-color: transparent;
    border: 1.25px solid #e7fafb;
    border-radius: 12px;
    color: #fcfbfb;
    cursor: pointer;
    font-size: 14px;
    padding: 3px 14px;
    margin-left: 8px;
    margin-top: 5px;
    text-decoration: none;
    transition: background-color 0.3s, border-color 0.3s;

  }
  .a1,.b1,.c1,.d1 {
    /* background-color: #555454;   */
    border: 2px solid #1ac1f8;
}
.c-sort-box{
  width: 1300px;
  margin-top: 50px;
  margin-left: 20px;
}
.b{
  width: 100%;
}
.qbox {
  width: 100%;
  margin-left: 40px;
  margin-top: -30px;
}
/* .row movie-content {
  padding-top: 10px;
  margin-top: 50px;
}
.c-s{
  height : 200px
} */
.com-btn-a{
      display:inline-block;
      text-align:center;
      /* top: 70%; */
      margin-left: -5px;
      height:100px;
      line-height:32px;
      padding:0 12px;
      color:#fff;
      width:200px;
      font-size:15px;
    }
    .title{
        color: aqua;
      margin-top: 25px;
        /*width: 100%;*/
      }
    #app{
      background-color:black;
    }
</style>
