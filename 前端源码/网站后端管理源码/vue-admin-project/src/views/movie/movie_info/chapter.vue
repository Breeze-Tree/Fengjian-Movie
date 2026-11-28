<template>
      <div class="app-container" style="">
        <h2 style="text-align: center;">添加/修改电影</h2>
        <el-steps :active="2" process-status="wait" align-center space="420px"
         style="margin-bottom: 40px;margin-left: 320px;margin-right: 300px;">
          <el-step title="填写课程基本信息"/>
          <el-step title="提交审核"/>
        </el-steps>
        <div id="one" style="width: 450px; height: 500px;">
                <img v-if="this.movieInfo.movieImg" :src="this.movieInfo.movieImg" alt="">
        </div>
        <div id="two">
            <h2>{{this.movieInfo.movieName}}</h2>
            <h4 v-for="classf in classfs" v-if="classf.id === movieInfo.movieType" :key="classf.id"  >{{ classf.className }}</h4>
            <h4>{{ this.movieInfo.movieRegion }}</h4>
            <h5>{{ this.movieInfo.movieDescription }}</h5>

        </div>
        <el-form label-width="120px">
          <el-form-item space="100px">
            <el-button @click="previous" type="primary">返回修改</el-button>
            <el-button :disabled="saveBtnDisabled" type="primary" @click="next">确定提交</el-button>
          </el-form-item>
        </el-form>
      </div>
    </template>

    <script>
    import movie_info from '@/api/movie_info'
    export default {
      data() {
        return {
          saveBtnDisabled: false, // 保存按钮是否禁用,
          list: null,
          movieInfo: {
            id: null,
            movieImg: "空",
            movieName: "",
            movieRegion: "",
            movieDescription: "",
            delted: 1
          },
          classfs: []   //用于存储电影类型集合
        }
      },
      created() {
        console.log('chapter created')
        this.init()
        this.getClassfList()
      },
      methods: {
         //获取所有电影
            getAllMovie(){
                movie_info.getAllMovieInfoList()
                    .then(response =>{
                        this.list = response.data.items
                    })
            },
            //获取所有电影类型
            getClassfList(){
                movie_info.getAllClassfList()
                    .then(response => {
                        this.classfs = response.data.items
                        console.log(this.classfs)
                    })
            },
            //根据id查询电影信息
            getIdMovie(id){
                movie_info.getMovieInfoById(id)
                    .then(response => {
                        console.log('getIdMovie')
                        this.movieInfo = response.data.mInfo

                        console.log('getIdMovie')
                    })
            },
        init(){
            //获取路由id值
            if(this.$route.params && this.$route.params.id){
                const id = this.$route.params.id
                console.log(id)
                this.getIdMovie(id)
                //根据id查询

            }
        },
        toggleFloat() {
                this.isFloat = !this.isFloat;
                // 使用nextTick方法或者setTimeout延迟重绘
                this.$nextTick(() => {
                    window.setTimeout(() => {
                    window.dispatchEvent(new Event('resize'));
                    }, 0);
                });
            },
        previous() {
          console.log('previous')
          this.$router.push({ path: '/movie_info/add/'+this.movieInfo.id })
        //   this.toggleFloat()
        },
        next() {
          console.log('next')
          this.$router.push({ path: '/movie_info/list' })

                this.$message({
                    type: 'success',
                    message: '已提交成功!'
                })

        }
      }
    }
    </script>
    <style scoped>
    #one{
        margin-left: 400px;
    }
    #two{
        float: right;
        margin-right: 400px;
        margin-left:780px;
        margin-top: -500px;
    }
    img{
        max-width: 100%;
        max-height: 100%;
        /* position: absolute; */
        /* top: 50%;
        left: 50%;
        transform: translate(-50%, -50%); */
    }
    .el-button{
        margin-left: 300px;
        /* margin-right: 100px; */
        margin-top: 50px;
    }
    </style>
