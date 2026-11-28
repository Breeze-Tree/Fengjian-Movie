<template>
    <div class="find-a">
            <!--查询表单-->
        <div class="form-wrapper">
            <el-form :inline="true" class="demo-form-inline">
                <i style="font-size: 15px;color: aliceblue;">课程：</i><el-form-item>
                    <el-input v-model="searchObj.movieName" placeholder="片名"/>
                </el-form-item>
                <el-button type="primary" icon="el-icon-search" @click="getListMovie()">查询</el-button>
                <el-button type="default" @click="resetData()">清空</el-button>
            </el-form>
        </div>
        <div class="find-b">
            <section class="no-data-wrap"  v-if="this.total==0">
            <em class="icon30 no-data-ico">&nbsp;</em>
            <span class="c-fff fsize14 ml10 vam">没有相关数据，小编正在努力整理中...</span>
            </section>

            <article class="comm-course-list" v-if="this.total > 0">
                <ul class="of" id="bna">
                    <li class="f-li" v-for="item in this.list" :key="item.id">
                    <div class="cc-l-wrap">
                        <section @click="handleImageClick(item.id)"  class="course-img">
                        <img :src="item.movieImg" class="img-responsive" >
                        <div class="cc-mask">
                            <a style="margin-top: -80px;" :href="'/movie/'+item.id" :title="item.movieType" class="comm-btn c-btn-1">评分：{{item.movieScore}}</a>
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
                            <i class="c-999 f-fA">免费</i>
                            |
                            <i class="c-fff f-fA">{{item.movieRegion}}</i>
                        </span>
                        </section>
                    </div>
                    </li>
                </ul>
            </article>
            <el-pagination
                :current-page="page"
                :page-size="limit"
                :total="total"
                style="padding: -30px 0; text-align: center;"
                layout="total, prev, pager, next, jumper"
                @current-change="getListMovie"
            />
        </div>

    </div>



</template>
<script>
import movie_info from '@/api/movie'



export default {
    data() {
        return {
            listLoading: true,  //是否显示loading信息
                list: null, //每页数据list集合
                total: 0,   //总记录数
                page: 1,    //当前页
                limit: 8,   //每页记录数
                searchObj: {
                    movieName: ''
                },   //条件封装对象,
                classfs:[], //用于存储电影类型集合
                movieInfo: {
                    movieType: null
                }
        }
    },
    created() {

        if (this.$route.query.str) {
            this.searchObj.movieName = this.$route.query.str;
            this.getListMovie()
            // console.log(this.searchObj.movieName)
        }
    },
    methods: {
        //分页查询，搜索电影
        getListMovie(page=1) {
                this.page = page
                this.listLoading = true
                movie_info.getMovieInfoPageList(this.page,this.limit,this.searchObj)
                    .then(response => {
                        //每页数据
                        this.list = response.data.data.items
                        console.log(this.list)
                        //总记录数
                        this.total = response.data.data.total

                        this.listLoading = false
                    })     //请求成功（返回码为20000），执行then()里面的操作，否则执行catch()
                    .catch(response => {
                        console.log(response)
                    })
        },//清空查询条件，并重新查询所有用户
            resetData () {
                this.searchObj = {}
                // this.getListMovie()
            },
        handleImageClick(id) {
            this.$router.push( {path: '/movie/'+id})
        }
    }
}
</script>
<style scoped>
.com-btn-a{
      /*overflow-x: hidden;*/
      display:inline-block;
      text-align:center;
      /* top: 70%; */
      margin-left: -5px;
      height:100px;
      line-height:32px;
      padding:0 12px;
      color:#fff;
      width:200px;
      font-size:17px;
    }
.f-li {
    /*max-width:220px;*/
    max-height: 400px;
}
.find-a {
    width: 100%;
    height: 1000px;
    background-image: url('~/assets/img/bg/u.jpg');
    background-size: cover;
    background-repeat: no-repeat;
    background-position: center;
}
.find-b{
    display: inline-flexbox;
    /* position:absolute; */
    /* justify-content: center; */
    width: 1000px;
    /*height: 1500px;*/
    margin-top: -700px;
    margin-left: 210px;
    /*margin: 0 auto;*/
}
/* el-pagination {
    position:absolute;
} */
.form-wrapper {
  margin: 0 auto;
  width: 1100px;
  height: 100vh;
    display:inline-flexbox;
  justify-content: center;
  /* margin-top: 20px; */
  padding-top: 20px;
    /*margin-left: 550px;*/
  /* align-items: center; */
}
el-pagination{
    color: black;
}
.demo-form-inline{
    font-size: 15px;
    margin: 0 auto;
  width: 500px;
}
</style>
