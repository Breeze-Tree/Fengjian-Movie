<template>
    <div class="uf-c">
            <div class="uf-d">
                <!-- <img style="width: 100%; height: 50%;border-radius: 20px;margin-top: 30px;" src="~/assets/img/bg/jnjnjjjjjhhu.jpg" alt=""> -->
                <!-- <p style="word-break: break-all;">个人资料页面</p> -->
                <div class="app-container">
                    <el-form style="color: white;" label-width="120px">
                    <!-- <el-form-item label="用户排序">
                        <el-input-number v-model="user." controls-position="right" min="0"/>
                    </el-form-item> -->
                        <el-form-item class="el-i"  label="原密码:">
                        <el-input v-model="upPasswork.oldPasswork" :rows="10" type="text" style="height:10px;"/>
                    </el-form-item>
                    <el-form-item class="el-i" label="新密码:">
                        <el-input v-model="upPasswork.newPasswork" type="text" :show-password="true"/>
                    </el-form-item>
                    <el-form-item class="el-i" label="确认新密码:">
                        <el-input v-model="upPasswork.reNewPasswork" type="text" :show-password="true"/>
                    </el-form-item>
                    <!-- v-model="user.password" -->
                    <!-- 用户头像：TODO -->
                    <el-form-item>
                        <el-button  type="primary" @click="saveOrUpdate">修改</el-button>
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
                upPasswork:{
                    oldPasswork: "",
                    newPasswork: "",
                    reNewPasswork: ""
                }
                ,
                token: '',
                loginInfo: {
                    id: 0,
                    username: "",
                    role: 0,
                    password: "",
                    nickname: "",
                    email: "",
                    deleted: 0,
                    poem:"",
                    image: "",
                    avater: ""
                },
                user: defaultForm
            }
        },
        created() {
            this.showInfo()
            this.getUserById(this.loginInfo.id)
            console.log('id'+this.loginInfo.id)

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
                    this.$router.push({path: '/login'})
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
                if(this.upPasswork.oldPasswork == this.user.password){
                    if(this.upPasswork.newPasswork == this.upPasswork.reNewPasswork){
                        this.user.password = this.upPasswork.newPasswork
                        this.updateUser()
                    }else{
                        this.$message({
                            type: 'error',
                            message: '确认密码与新密码不一致，请重新填写!'
                        })
                    }
                }else{
                    this.$message({
                            type: 'error',
                            message: '原密码错误，请重新填写!'
                        })
                }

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
    .app-container{
        margin-top:40px;
    }
    .el-i{
        margin-bottom: 10px;
        color: black;
    }
    .uf-c{
        width: 800px;
        height: 100%;
        display: flexbox;
        margin-left: 320px;
        margin-top: -600px;
        background-color: rgba(255, 255, 255, 0.5);
        border: 1.25px solid #e7fafb;
        border-radius: 20px;
    }
    .uf-d{
        width: 600px;
        height: 100%;
        font-size: 20px;
        display: flexbox;
        margin-left: 100px;
        margin-top: 200px;
        /* background-color: rgb(178, 253, 228); */
        /* border: 1.25px solid #e7fafb;   */
        border-radius: 20px;
    }
</style>
