<template>
    <div class="uf-c">
            <div class="uf-d">
                <!-- <img style="width: 100%; height: 50%;border-radius: 20px;margin-top: 30px;" src="~/assets/img/bg/jnjnjjjjjhhu.jpg" alt=""> -->
                <!-- <p style="word-break: break-all;">个人资料页面</p> -->
                <div class="app-container">
                    <el-form style="color: black;" label-width="120px">
                    <!-- <el-form-item label="用户排序">
                        <el-input-number v-model="user." controls-position="right" min="0"/>
                    </el-form-item> -->
                        <el-form-item class="el-i"  label="用户名:">
                        <el-input v-model="user.username" :rows="10" type="text" style="height:10px;"/>
                    </el-form-item>
                    <!-- <el-form-item class="el-i" label="密码:">
                        <el-input v-model="user.password" type="" :show-password="true"/>
                    </el-form-item> -->
                    <el-form-item class="el-i" label="座右铭：">
                        <el-input v-model="user.nickname" :rows="10" type="text"/>
                    </el-form-item>
                    <el-form-item class="el-i" label="email:">
                        <el-input v-model="user.email" :rows="10" type="email"/>
                    </el-form-item>
                    <el-form-item class="el-i" label="poem:">
                        <el-input v-model="user.poem" :rows="6" type="textarea" style="height:140px;"/>
                    </el-form-item>
                    <el-form-item class="el-i" label="poem配图:">
                        <el-input v-model="user.image" :rows="10" type="text"/>
                    </el-form-item>
                    <el-form-item class="el-i" label="头像:">
                        <el-input v-model="user.avatar" :rows="10" type="text"/>
                    </el-form-item>
                    <!-- 用户头像：TODO -->
                    <el-form-item>
                        <el-button class="elbutton" type="primary" @click="saveOrUpdate">修改</el-button>
                    </el-form-item>
                    </el-form>


                    <!-- <div>
                        console.log({{imageUrl}})
                        <img :src="imageUrl" alt="External Image" srcset="">
                    </div> -->

                </div>
            </div>
        </div>
</template>
<script>
import cookie from 'js-cookie';
import userApi from '@/api/movie'

const defaultForm = {
            id: 0,
            username: "",
            role: 0,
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
                // id: 0,
                token: '',
                loginInfo: {
                    id: 0,
                    username: '',
                    email: '',
                    nickname: '',
                    role:""
                },
                user: defaultForm
            }
        },
        created() {
            this.showInfo()
            this.getUserById(this.loginInfo.id)
            console.log(this.loginInfo.id)

        },
        methods: {
            //根据id获取用户信息
            getUserById(id){
                userApi.getUserId(id)
                    .then(response => {
                        this.user = response.data.data.byId

                        console.log('this.user'+ this.user)
                    })
            },
            //修改用户信息
            updateUser() {
                userApi.updateUserId(this.user.id,this.user)
                    .then(() => {
                        return this.$message({
                            type: 'success',
                            message: '修改成功!'
                        })
                    })
                    .then(() => {
                        this.$router.push({path: '/ucenter'})
                    }).catch(() => {
                        this.$message({
                            type: 'error',
                            message: '修改失败!'
                        })
                    })
            },
            //实现添加和修改使用同一个表单
            saveOrUpdate() {
                //判断是否是添加操作还是修改操作(判断是否有id值)

                    this.updateUser()

            },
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
        }
    }
</script>
<style scoped>
    .elbutton {
      font-size: 18px !important; /* 增大按钮文字 */
      padding: 12px 24px !important; /* 增大按钮内边距 */
    }
    .app-container{
        margin-top:40px;
    }
    .el-i{
        font-size: 20px;
        margin-bottom: 10px;
        color: black;
    }
    .uf-c{
        width: 800px;
        height: 100%;
        display: flexbox;
        margin-left: 340px;
        margin-top: -600px;
        background-color: rgba(255, 255, 255, 0.5);
        border: 1.25px solid #e7fafb;
        border-radius: 20px;
    }
    .uf-d{
        width: 600px;
        height: 100%;
        display: flexbox;
        margin-left: 100px;
        /* margin-top: 300px; */
        /* background-color: rgb(178, 253, 228); */
        /* border: 1.25px solid #e7fafb;   */
        border-radius: 20px;
    }
</style>
