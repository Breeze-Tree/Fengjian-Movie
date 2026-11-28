<template>
    <div class="uf-c">
            <div class="uf-d">
                <!-- <img style="width: 100%; height: 50%;border-radius: 20px;margin-top: 30px;" src="~/assets/img/bg/jnjnjjjjjhhu.jpg" alt=""> -->
                <!-- <p style="word-break: break-all;">个人资料页面</p> -->
                <div class="app-container">
                    <span>用户名：<i>{{ this.user.username }}</i></span><br>
                    <span>角{{'&nbsp;'}}{{'&nbsp;'}}{{'&nbsp;'}}{{'&nbsp;'}}色：<i>{{ this.user.role ==1 ? '普通会员': '管理员' }}</i></span><br>
                    <span>座右铭：<i>{{ this.user.nickname }}</i></span><br>
                    <span>邮{{'&nbsp;'}}{{'&nbsp;'}}{{'&nbsp;'}}{{'&nbsp;'}}箱：<i>{{ this.user.email }}</i></span><br>
                    <span>诗{{'&nbsp;'}}{{'&nbsp;'}}{{'&nbsp;'}}{{'&nbsp;'}}歌：<i>{{ this.user.poem }}</i></span><br>
                </div>
                    <el-form label-width="120px">
                    <!-- 用户头像：TODO -->
                    <el-form-item>
                        <el-button  type="primary" @click="saveOrUpdate">修改个人信息</el-button>
                    </el-form-item>
                    </el-form>


                    <!-- <div>
                        console.log({{imageUrl}})
                        <img :src="imageUrl" alt="External Image" srcset="">
                    </div> -->

            </div>
        </div>
</template>
<script>
import cookie from 'js-cookie';
import userApi from '@/api/movie'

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
            },
            saveOrUpdate() {
                this.$router.push({path: '/ucenter/update'})
            }
        }
    }
</script>
<style scoped>
    .app-container{
        display: flexbox;
        margin-top: 150px;
        margin-left: 100px;
    }
    i{
        /* color: white ; */
    }
    span{
        display: flex;
        font-size: 12px;
        color: black;
        align-items: center;
        margin-bottom: 10px;
    }
    .uf-c{
        width: 800px;
        height: 100%;
        display: flexbox;
        font-size: 20px;
        margin-left: 320px;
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
