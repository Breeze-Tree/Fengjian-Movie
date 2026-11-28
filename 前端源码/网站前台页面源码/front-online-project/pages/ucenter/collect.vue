<template>
    <div class="ufc-a">
        <div class="ufc-b" >
        <h6>我的收藏：</h6>
        <div style="display: flex; flex-wrap: wrap;margin-left:20px; ">
            <div v-for="items in this.fmovieInfo" :key="items.id" v-if="items"
                 style="flex: 0 0 25; padding-top: 20px;padding-right:20px ;display: inline-block;">
                <img  @click="handleImageClick(items.id)" style="width:150px;height:200px;" :src="items.movieImg">
                <h3 class="hLh30 txtOf mt10">
                        <a :href="'/movie/'+items.id" :title="items.movieName" class="course-title fsize40 c-ddd">
                          {{items.movieName}}</a>
                      </h3>
                      <section class="mt10 hLh20 of">
                        <span v-on:click.stop="collectc(items.id)" class="fr jgTag ">
                          <i class="bg-blue fsize12 c-ddd">取消收藏</i>
                        </span>
                        <span class="fl jgAttr c-ccc f-fA">
                          <i class="c-999 f-fA">4k</i>
                          |
                          <i class="c-ddd f-fA">{{items.movieRegion}}</i>
                        </span>
                      </section>
            </div>
        </div>
    </div>
    </div>
</template>
<script>
    import cookie from 'js-cookie'
    import frontMovie from '@/api/movie'
    import collectAPI from '@/api/collect'
        let a= 0
    export default {
        data() {
            return{

                listLoading: false,
                list: {}, //每页数据list集合
                list2: {},
                total: 0,   //总记录数
                page: 1,    //当前页
                limit: 300,   //每页记录数
                loginInfo: {
                    id: 0,
                    username: '',
                    email: '',
                    nickname: '',
                    role:""
                },
                searchObj: {
                    uid: -1
                },
                searchObj2 :{
                    mid: -1,
                    uid: -1
                },
                fmovieInfo: [
                // id: 0,
                // movieImg: '',
                // movieName: "",
                // movieRegion: "",
                // movieDescription: "",
                // delted: 1,
                // movieType: null
            ],
                movies: []
            }

        },
        created() {
            this.showInfo()
            this.getListCollect(1)

            // this.init()

        },
        methods: {
            init(){
                for(let i=0;i<this.list.length;i++){
                    this.getFrontMovie(this.list[i].mid)
                    // console.log('this.list forid:'+this.list[i].id)
                    // console.log('this.list for:'+this.list[i].mid)
                    // console.log('this.list for uid:'+this.list[i].uid)

                }
                for(let j=0; j<this.fmovieInfo.length;j++){
                    console.log('this.fmovieInfo: '+this.fmovieInfo[i].id)
                }
            },
            //从token中获取信息
            showInfo(){
                var userStr = cookie.get('fjzy_ucenter')
                //把字符串转化为json对象
                if(userStr){
                // var userStr1 = JSON.stringify(userStr);
                this.loginInfo = JSON.parse(userStr)

                this.searchObj.uid = this.loginInfo.id
                }
            },

            //分页查询
            getListCollect(page) {
                    this.page = page
                    this.listLoading = true
                    collectAPI.getMovieCollectPageList(this.page,this.limit,this.searchObj)
                        .then(response => {
                            //每页数据
                            this.list = response.data.data.items
                            this.fmovieInfo = []
                            for(let i=0;i<this.list.length;i++){
                                this.getFrontMovie(this.list[i].mid)

                                // console.log('this.list for:'+this.fmovieInfo[i])
                            // console.log('this.list forid:'+this.list[i].id)
                            console.log('this.list for:'+this.list[i].mid)
                            // console.log('this.list for uid:'+this.list[i].uid)
                            // if(this.list[i]){
                            //     this.isGray = false
                            // }
                            }

                            // a= 0
                            // console.log('this.list for:'+this.fmovieInfo[0])
                            // console.log('this.list for:'+this.list[0].id)
                            //总记录数
                            this.total = response.data.data.total
                            this.listLoading = false
                            console.log(this.collectList)
                        })     //请求成功（返回码为20000），执行then()里面的操作，否则执行catch()
                        .catch(response => {
                            console.log(response)
                        })
                },
                //根据id查询电影信息
                getFrontMovie(id){
                frontMovie.getFrontMovieInfo(id)
                    .then(response => {
                        this.fmovieInfo.push(response.data.data.mInfo)
                        // for(let i=0;i<this.list.length;i++){
                        // this.movies.push(this.fmovieInfo[a])
                        a+=1
            //    }
                    })
                },
                handleImageClick(id) {
                //  window.location.href = '/movie/'+item.id;
                this.$router.push( {path: '/movie/'+id})
            },
            collectc(id){
                this.searchObj2.uid = this.loginInfo.id
                this.searchObj2.mid = id
                console.log("this.searchObj2.uid "+this.searchObj2.uid )
                console.log("this.searchObj2.mid "+this.searchObj2.mid )
                this.getListCollectId(1)
            },
            //分页查询收集表id
            getListCollectId(page) {
                    this.page = page
                    this.listLoading = true
                    collectAPI.getMovieCollectPageList(this.page,this.limit,this.searchObj2)
                        .then(response => {
                            //每页数据
                            this.list2 = response.data.data.items
                            for(let i=0;i<this.list2.length;i++){
                                this.removeDataById(this.list2[i].id)

                                // console.log('this.list for:'+this.fmovieInfo[i])
                            // console.log('this.list forid:'+this.list[i].id)
                            console.log('this.list for:'+this.list2[i].id)
                            // console.log('this.list for uid:'+this.list[i].uid)
                            // if(this.list[i]){
                            //     this.isGray = false
                            // }
                            }

                            // a= 0
                            // console.log('this.list for:'+this.fmovieInfo[0])
                            // console.log('this.list for:'+this.list[0].id)
                            //总记录数
                            this.total = response.data.data.total
                            this.listLoading = false
                            console.log(this.collectList)
                        })     //请求成功（返回码为20000），执行then()里面的操作，否则执行catch()
                        .catch(response => {
                            console.log(response)
                        })
                },

            //删除收藏方法
        removeDataById(id) {
            console.log('id'+id)
            this.$confirm('此操作将永久取消该收藏, 是否继续?', '提示', {
                confirmButtonText: '确定',
                cancelButtonText: '取消',
                type: 'warning'
                }).then(() => {
                    collectAPI.deleteCollect(id)
                    this.isGray = true
                    // this.getListUser(),
                    this.$message({
                    type: 'success',
                    message: '取消收藏成功!'
                })
                }).catch((response) => { // 失败
                    if (response === 'cancel') {
                        this.$message({
                            type: 'info',
                            message: '已取消操作'
                        })
                    } else {
                        this.$message({
                            type: 'error',
                            message: '取消收藏失败'
                        })
                    }
                })

            }
        }
    }
</script>
<style scoped>
    h6 {
      width: 120px;
      margin-left: 10px;
    }
    .ufc-a{
        width: 800px;
        height: 100%;
        display: flex;
        overflow: auto;
        margin-left: 320px;
        margin-top: -600px;
        background-color: rgba(255, 255, 255,0.5);
        border: 1.25px solid #e7fafb;
        border-radius: 20px;
    }
    .ufc-b{
        width: 700px;
        height: 100%;
        display: flex;
        margin-left: 70px;
         margin-top: 20px;
        /* background-color: rgb(178, 253, 228); */
        /* border: 1.25px solid #e7fafb;   */
        border-radius: 20px;
    }
</style>
