<template>
      <div class="app-container">
        <el-form label-width="120px">
          <!-- <el-form-item label="用户排序">
            <el-input-number v-model="user." controls-position="right" min="0"/>
          </el-form-item> -->
            <el-form-item label="用户名:">
            <el-input v-model="user.username" :rows="10" type="text"/>
          </el-form-item>
          <el-form-item label="角色:">
            <el-select v-model="user.role" clearable placeholder="请选择">
              <!--
                数据类型一定要和取出的json中的一致，否则没法回填
                因此，这里value使用动态绑定的值，保证其数据类型是number
              -->
              <el-option :value="1" label="普通用户"/>
              <el-option :value="2" label="管理员"/>
            </el-select>
          </el-form-item>
          <el-form-item label="密码:">
            <el-input v-model="user.password" type="" :show-password="true"/>
          </el-form-item>
          <el-form-item label="座右铭：">
            <el-input v-model="user.nickname" :rows="10" type="text"/>
          </el-form-item>
          <el-form-item label="email:">
            <el-input v-model="user.email" :rows="10" type="email"/>
          </el-form-item>
          <el-form-item label="poem:">
            <el-input v-model="user.poem" :rows="10" type="textarea"/>
          </el-form-item>
          <el-form-item label="poem配图:">
            <el-input v-model="user.image" :rows="10" type="text"/>
          </el-form-item>
          <el-form-item label="头像:">
            <el-input v-model="user.avatar" :rows="10" type="text"/>
          </el-form-item>
          <!-- 用户头像：TODO -->
          <el-form-item>
            <el-button  type="primary" @click="saveOrUpdate">保存</el-button>
          </el-form-item>
        </el-form>


        <!-- <div>
            console.log({{imageUrl}})
            <img :src="imageUrl" alt="External Image" srcset="">
        </div> -->

                </div>
    </template>

<script>
    import movie_user from '@/api/movie_user'
    const defaultForm = {
            username: "",
            role: "",
            password: "",
            nickname: "",
            email: "",
            deleted: 0,
            poem:"",
            image: "",
            avater: ""  //头像
    }
    export default {

        data() {
            return {
                user: defaultForm,

            }
        },
        watch: {
            $route(to, from) {
                console.log('watch $route')
                this.init()
            }
        },
        created() {
            this.init()
        },
        methods: {
            init() {
                //在页面加载前，判断是否是添加操作还是修改操作(判断是否有id值)
                //有id值，调用修改方法，若无，调用添加方法
                //从路由获取值
                if(this.$route.params && this.$route.params.id){
                const id = this.$route.params.id
                    //调用修改方法
                    this.getUserById(id)
                }else{
                    //添加操作，清空表单
                    this.user = {...defaultForm}
                }
            },
            //实现添加和修改使用同一个表单
            saveOrUpdate() {
                //判断是否是添加操作还是修改操作(判断是否有id值)
                if(!this.user.id) {
                    this.saveUser()
                }else{
                    this.updateUser()
                }

            },
            saveUser() {
                //调用后台接口方法
                movie_user.saveUser(this.user)
                    .then(() =>{
                        //请求后，添加后，提示用户
                        return this.$message({
                            type: 'success',
                            message: '保存成功!'
                        })
                    })
                    .then(() =>{
                        //返回列表页面
                        this.$router.push({path: '/movie_user/list'})
                    })
                    .catch(() =>{
                        this.$message({
                            type: 'error',
                            message: '添加失败!'
                        })
                    })
            },
            //根据用户id查询用户信息
            getUserById(id) {
                movie_user.getUserId(id)
                    .then(response => {
                        this.user = response.data.byId
                    })
            },
            //修改用户信息
            updateUser() {
                movie_user.updateUserId(this.user.id,this.user)
                    .then(() => {
                        return this.$message({
                            type: 'success',
                            message: '修改成功!'
                        })
                    })
                    .then(() => {
                        this.$router.push({path: '/movie_user/list'})
                    }).catch(() => {
                        this.$message({
                            type: 'error',
                            message: '修改失败!'
                        })
                    })
            }
        },
    }
</script>
<style scoped>
  .el-carousel__item h3 {
    color: #475669;
    font-size: 14px;
    opacity: 0.75;
    line-height: 200px;
    margin: 0;
  }
  img{
    width: 665px;
    height: 400px;
  }
  .el-carousel__item:nth-child(2n) {
    background-color: #99a9bf;
  }

  .el-carousel__item:nth-child(2n+1) {
    background-color: #d3dce6;
  }
</style>
