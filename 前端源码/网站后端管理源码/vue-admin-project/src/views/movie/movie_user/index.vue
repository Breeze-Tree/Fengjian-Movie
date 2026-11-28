<template>
    <div class="app-container">
            <!--查询表单-->
        <el-form :inline="true" class="demo-form-inline">
        <el-form-item>
            <el-input v-model="searchObj.username" placeholder="用户名"/>
        </el-form-item>
        <el-form-item>
            <el-input v-model="searchObj.nickname" placeholder="昵称"/>
        </el-form-item>
        <el-form-item>
            <el-select v-model="searchObj.role" clearable placeholder="用户角色">
            <el-option :value="1" label="普通用户"/>
            <el-option :value="2" label="管理员"/>
            </el-select>
        </el-form-item>
        <el-form-item label="注册时间">
            <el-date-picker
            v-model="searchObj.begin_registerDate"
            type="datetime"
            placeholder="选择注册时间"
            value-format="yyyy-MM-dd HH:mm:ss"
            default-time="00:00:00"
            />
        </el-form-item>
        <el-form-item>
            <el-date-picker
            v-model="searchObj.end_registerDate"
            type="datetime"
            placeholder="选择截止时间"
            value-format="yyyy-MM-dd HH:mm:ss"
            default-time="00:00:00"
            />
        </el-form-item>
        <el-button type="primary" icon="el-icon-search" @click="getListUser()">查询</el-button>
        <el-button type="default" @click="resetData()">清空</el-button>
        </el-form>
       <!-- 表格 -->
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
            <el-table-column prop="username" label="用户名" width="100" />
<!--            <el-table-column label="头衔" width="80">-->
<!--                <template slot-scope="scope">-->
<!--                {{ scope.row.role==1?'普通用户':'管理员' }}-->
<!--                </template>-->
<!--            </el-table-column>-->

          <el-table-column label="头衔" width="80">
            <template slot-scope="scope">
              <span v-if="scope.row.deleted === 1" style="color:#F56C6C;font-weight:bold">禁用账户</span>
              <span v-else>{{ scope.row.role === 1 ? '普通用户' : '管理员' }}</span>
            </template>
          </el-table-column>
<!--            <el-table-column prop="password" label="密码" width="160"/>-->
            <el-table-column prop="nickname" label="座右铭" width="100" />
            <el-table-column prop="avatar" label="头像" width="70" />
            <el-table-column prop="email" label="email" width="155" />
            <el-table-column prop="poem" label="poem" width="80" />
            <el-table-column prop="image" label="座右铭配图" width="100" />
            <!-- <el-table-column prop="phone" label="电话" wdith="100" /> -->
            <el-table-column prop="registerDate" label="注册时间" width="180"/>
            <el-table-column label="操作" width="180" align="center">
                <template slot-scope="scope">
                <router-link :to="'/movie_user/edit/'+scope.row.id">
                    <el-button type="primary" size="mini" icon="el-icon-edit">修改</el-button>
                </router-link>
                <el-button type="danger" size="mini" icon="el-icon-delete" @click="removeDataById(scope.row.id)">删除</el-button>
                </template>
            </el-table-column>
        </el-table>
            <!-- 分页 -->
            <el-pagination
                :current-page="page"
                :page-size="limit"
                :total="total"
                style="padding: 30px 0; text-align: center;"
                layout="total, prev, pager, next, jumper"
                @current-change="getListUser"
            />


                </div>

</template>

<script>
    import movie_user from '@/api/movie_user'

    export default {



        //定义变量和初始值
        data() {
            return {
                listLoading: true,  //是否显示loading信息
                list: null, //每页数据list集合
                total: 0,   //总记录数
                page: 1,    //当前页
                limit: 5,   //每页记录数
                searchObj: {},   //条件封装对象



            }
        },

        //在页面渲染前调用具体的某个方法
        created() {
            this.getListUser()
        },
        //写具体的方法调用
        methods: {

            getListUser(page=1) {
                this.page = page
                this.listLoading = true
                movie_user.getMovieUserPageList(this.page,this.limit,this.searchObj)
                    .then(response => {
                        //每页数据
                        this.list = response.data.items
                        //总记录数
                        this.total = response.data.total
                        this.listLoading = false
                    })     //请求成功（返回码为20000），执行then()里面的操作，否则执行catch()
                    .catch(response => {
                        console.log(response)
                    })

            },
            //清空查询条件，并重新查询所有用户
            resetData () {
                this.searchObj = {}
                this.getListUser()
            },
          // //禁用账户标红
          // rowClass({ row }) {
          //   return row.delete === 1 ? 'disable-row' : '';
          // },

            //删除用户方法
            removeDataById(id) {

                this.$confirm('此操作将永久删除该用户, 是否继续?', '提示', {
                    confirmButtonText: '确定',
                    cancelButtonText: '取消',
                    type: 'warning'
                    }).then(() => {
                        movie_user.deleteUserId(id),
                        this.getListUser(),
                        this.$message({
                        type: 'success',
                        message: '删除成功!'
                    })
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
