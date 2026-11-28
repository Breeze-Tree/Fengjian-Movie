<template>
    <div class="app-container">
            <!--查询表单-->
        <!-- <el-form :inline="true" class="demo-form-inline">
            <el-form-item>
                <el-input v-model="searchObj.movieName" placeholder="片名"/>
            </el-form-item>
            <el-form-item>
                <el-input v-model="searchObj.movieYear" placeholder="年代"/>
            </el-form-item> -->
            <!-- <el-form-item>
                <el-select v-model="searchObj.movieType" clearable placeholder="类型">
                <el-option :value="1" label="普通用户"/>
                <el-option :value="2" label="管理员"/>
                </el-select>
            </el-form-item> -->
            <!-- <el-form-item label="注册时间">
                <el-date-picker
                v-model="searchObj.begin_registerDate"
                type="datetime"
                placeholder="选择注册时间"
                value-format="yyyy-MM-dd HH:mm:ss"
                default-time="00:00:00"
                />
            </el-form-item> -->
            <!-- <el-form-item>
                <el-date-picker
                v-model="searchObj.end_registerDate"
                type="datetime"
                placeholder="选择截止时间"
                value-format="yyyy"
                default-time="00"
                />
             </el-form-item> -->
        <!-- <el-button type="primary" icon="el-icon-search" @click="getListMovie()">查询</el-button>
        <el-button type="default" @click="resetData()">清空</el-button> -->
        <!-- </el-form> -->
       表格
        <el-table
        v-loading="listLoading"
        :data="list"
        element-loading-text="数据加载中"
        border
        fit
        highlight-current-row>
            <el-table-column
                label="序号"
                width="50"
                align="center">
                <template slot-scope="scope">
                {{ (page - 1) * limit + scope.$index + 1 }}
                </template>
            </el-table-column>
            <el-table-column prop="title" label="片名" width="200" />
            <el-table-column prop="imageUrl" label="封面链接" width="200" show-overflow-tooltip>
            </el-table-column>
            <el-table-column prop="sort" label="课程id" width="100"/>
            <el-table-column label="操作" width="200" align="center">
                <template slot-scope="scope">
                <router-link :to="'/banner/update/'+scope.row.id">
                    <el-button type="primary" size="mini" icon="el-icon-edit">修改</el-button>
                </router-link>
                <el-button type="danger" size="mini" icon="el-icon-delete" @click="removeDataById(scope.row.id)">删除</el-button>
                </template>
            </el-table-column>
        </el-table>
            分页
            <el-pagination
                :current-page="page"
                :page-size="limit"
                :total="total"
                style="padding: 30px 0; text-align: center;"
                layout="total, prev, pager, next, jumper"
                @current-change="getListBanner"
            />


                </div>

</template>

<script>
    import bannerAPI from '@/api/banner'

    export default {



        //定义变量和初始值
        data() {
            return {
                listLoading: true,  //是否显示loading信息
                list: null, //每页数据list集合
                total: 0,   //总记录数
                page: 1,    //当前页
                limit: 5,   //每页记录数
                searchObj: {},   //条件封装对象,
                classfs:[], //用于存储电影类型集合
                movieInfo: {
                    movieType: null
                }


            }
        },
        computed: {
            // getMovieType() {
            //     for( i =0; i<classfs.length();i++){
            //         for(j = 0;j<list.length();j++){
            //             if(i.id==j.movieType){
            //                 console.log(i.id)
            //             console.log(i.className)
            //             return i.className

            //         }
            //         }

            //     }
            // }
        },
        //在页面渲染前调用具体的某个方法
        created() {
            this.getListBanner()
            // this.getClassfList()
        },
        //写具体的方法调用
        methods: {
            //获取所有电影
            getAllBanner(){
                bannerAPI.getListBanner()
                    .then(response =>{
                        this.list = response.data.list
                    })
            },
            //分页查询
            //获取所有电影类型
            // getClassfList(){
            //     bannerAPI.getAllClassfList()
            //         .then(response => {
            //             this.classfs = response.data.items
            //         })
            // },
            //根据id查询电影信息
            // getIdMovie(id){
            //     movie_info.getMovieInfoById(id)
            //         .then(response => {
            //             console.log('getIdMovie')
            //             this.movieInfo = response.data.mInfo

            //             console.log('getIdMovie')
            //         })
            // },
            getListBanner(page=1) {
                this.page = page
                this.listLoading = true
                bannerAPI.getBannerInfoPageList(this.page,this.limit,this.searchObj)
                    .then(response => {
                        //每页数据
                        this.list = response.data.items
                        console.log(this.list)
                        //总记录数
                        this.total = response.data.total

                        this.listLoading = false
                    })     //请求成功（返回码为20000），执行then()里面的操作，否则执行catch()
                    .catch(response => {
                        console.log(response)
                    })
            },
            //清空查询条件，并重新查询所有用户
            // resetData () {
            //     this.searchObj = {}
            //     this.getListMovie()
            // },
            //逻辑删除电影信息方法
            removeDataById(id) {

                this.$confirm('此操作将永久删除该用户, 是否继续?', '提示', {
                    confirmButtonText: '确定',
                    cancelButtonText: '取消',
                    type: 'warning'
                    }).then(() => {
                        bannerAPI.deleteBanner(id),
                        this.getListBanner(),
                        this.$message({
                            type: 'success',
                            message: '删除成功!'
                        })
                        this.$router.push({ path: '/dashboard'})
                    }).catch((response) => { // 失败
                        if (response === 'cancel') {
                            this.$message({
                                type: 'info',
                                message: '已取消删除'
                            })
                        } else {
                            this.$message({
                                type: 'error',
                                message: '删除失败'
                            })
                        }
                    })

                }

        }
    }

</script>
<style>


</style>
