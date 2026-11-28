<template>
    <div class="app">


      <el-carousel :items="5" :interval="4000" type="card" height="430px"  >
          <el-carousel-item v-for="banner in bannerList" :key="banner.id" style="width: 1000px; height: 400px;margin-left: -130px;margin-top: 50px;">
          <img @click="movieClick(banner.sort)" :src="banner.imageUrl" alt="banner.title" height="150px" width="800px">

          </el-carousel-item>
      </el-carousel>

      <div id="aCoursesList">
        <div>
          <section class="container">
            <header class="comm-title">
              <h2 class="tal">
                <span class="c-fff">热门课程</span>
              </h2>
              <h2 class="tar">
                <span  ><a class="c-fff" href="/movie">更多></a></span>
              </h2>
            </header>
            <div>
              <article class="comm-course-list">
                <ul class="of" id="bna">
                  <li v-for="movie in movieList" :key="movie.id">
                    <div class="cc-l-wrap">
                      <section @click="movieClick(movie.id)" class="course-img">
                        <img :href="'/movie/'+movie.id"
                          :src="movie.movieImg"
                          class="img-responsive"
                        >
                        <div class="cc-mask">
                          <a style="margin-top: -80px;" :href="'/movie/'+movie.id" :title="movie.movieScore" class="comm-btn c-btn-1">评分：{{movie.movieScore}}</a>
                        </div>
                        <div class="cc-mask">
                          <a style="margin-top: 160px;" :href="'/movie/'+movie.id" title="" class="com-btn-a">{{movie.movieAuthor}}</a>
                        </div>
                      </section>
                      <h3 class="hLh30 txtOf mt10">
                        <a :href="'/movie/'+movie.id" :title="movie.movieName" class="course-title fsize18 c-fff">{{movie.movieName}}</a>
                      </h3>
                      <section class="mt10 hLh20 of">
                        <!-- <span class="fr jgTag bg-green">
                          <i class="c-fff fsize12 f-fA">免费</i>
                        </span> -->
                        <span class="fl jgAttr c-ccc f-fA">
                          <i class="c-999 f-fA">免费</i>
                          |
                          <i class="c-fff f-fA">{{movie.movieRegion}}</i>
                        </span>
                      </section>
                    </div>
                  </li>
                </ul>
                <!-- <div class="clear"></div> -->
              </article>
            </div>
          </section>
        </div>

        <div id="aCoursesList">
        <div class="movieiii">
          <section class="container">
            <header class="comm-title">
              <h2 class="tal">
                <span class="c-fff">推荐课程</span>
              </h2>
              <h2 class="tar">
                <span  ><a class="c-fff" href="/movie">更多></a></span>
              </h2>
            </header>
            <div>
              <article class="comm-course-list">
                <ul class="of" id="bna">
                  <li v-for="movies in movieList2" :key="movies.id">
                    <div class="cc-l-wrap">
                      <section @click="movieClick(movies.id)" class="course-img">
                        <img :href="'/movie/'+movies.id"
                          :src="movies.movieImg"
                          class="img-responsive"
                        >
                        <div class="cc-mask">
                          <a style="margin-top: -80px;" :href="'/movie/'+movies.id" :title="movies.movieScore" class="comm-btn c-btn-1">评分：{{movies.movieScore}}</a>
                        </div>
                        <div class="cc-mask">
                          <a style="margin-top: 160px;" :href="'/movie/'+movies.id" title="" class="com-btn-a">{{movies.movieAuthor}}</a>
                        </div>
                      </section>
                      <h3 class="hLh30 txtOf mt10">
                        <a :href="'/movie/'+movies.id" :title="movies.movieName" class="course-title fsize18 c-fff">{{movies.movieName}}</a>
                      </h3>
                      <section class="mt10 hLh20 of">
                        <!-- <span class="fr jgTag bg-green">
                          <i class="c-fff fsize12 f-fA">免费</i>
                        </span> -->
                        <span class="fl jgAttr c-ccc f-fA">
                          <i class="c-999 f-fA">免费</i>
                          |
                          <i class="c-fff f-fA">{{movies.movieRegion}}</i>
                        </span>
                      </section>
                    </div>
                  </li>
                </ul>
                <!-- <div class="clear"></div> -->
              </article>
            </div>
          </section>
        </div>
      </div>
      </div>
    </div>
  </template>
  <script>
  import banner from '@/api/banner'
  import movieInfo from '@/api/movie'

  export default {
    data () {
      return {
            num:8,
        swiperOption: {
            //配置分页
            pagination: {
              el: '.swiper-pagination'//分页的dom节点
            },
            //配置导航
            navigation: {
              nextEl: '.swiper-button-next',//下一页dom节点
              prevEl: '.swiper-button-prev'//前一页dom节点
            }
        },
        bannerList: [],
        movieList: [],
        idList:{ "movieIds": [1, 2, 3] },
        movieList2: []
      }
    },
    created () {
      this.getBannerList()
      this.getMovieList()
      this.getIndexMovie()
    },
    methods: {
      //
      getIndexMovie(){
        const jsonStr = JSON.stringify(this.idArrays);
        console.log('this.idList'+this.jsonStr)
        // movieInfo.getIndexMovie(this.idArrays)
        movieInfo.getRecommendationMovie()
          .then(response => {
            this.movieList2 = response.data
            console.log("this.movieList2: " + this.movieList2)
          })
      },
      //查询banner数据
      getBannerList () {
        banner.getListBanner()
          .then(response => {
            this.bannerList = response.data.data.list
          })
      },
      getMovieList(){
        movieInfo.getListMovie(8)
          .then(response => {
            this.movieList = response.data.data.list
          })
      },
      movieClick(id){
        this.$router.push({ path: '/movie/'+id})
      }
    }
  }
  </script>
  <style scoped>
  .movieiii{
    margin-top: -80px;
  }
    .app{
      background-color:black;
    }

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
    img{
    width: 1000px;
    height: 400px;
  }

  .el-carousel__item h3 {
    color: #475669;
    font-size: 14px;
    opacity: 0.75;
    line-height: 200px;
    margin: 0;
  }

  .el-carousel__item:nth-child(2n) {
    background-color: #99a9bf;
  }

  .el-carousel__item:nth-child(2n+1) {
    background-color: #d3dce6;
  }
  .tal{
    /* margin-left: 0px; */
    margin-top: 50px;
  }
  .tar{
    /* margin-left: 100px; */
    font-size: 10px;
  }
</style>
