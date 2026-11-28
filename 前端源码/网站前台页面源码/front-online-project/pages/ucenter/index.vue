<template>
    <div class="uf-c">
            <div class="uf-d">
                <img style="width: 100%; height: 50%;border-radius: 20px;margin-top: 30px;" :src="this.loginInfo.image" alt="">
                <p style="white-space: pre-wrap;margin-top: 60px;font-size:20px;text-align: center;">{{ trimmedPoem }}</p>

            </div>
        </div>
</template>
<script>
import cookie from 'js-cookie';

    export default {
        data() {
            return {
                token: '',
                loginInfo: {
                id: "",
                username: '',
                email: '',
                nickname: '',
                role:""
                }
            }
        },
        computed: {
            trimmedPoem() {
                if (this.loginInfo.poem) {
                    return this.loginInfo.poem.replace(/\\n/g,'\n').trim()
                } else {
                    return ''
                }
            }
        },
        created() {


            this.showInfo()

        },
        methods: {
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
        display: flexbox;
        margin-left: 100px;
        /* margin-top: 300px; */
        /* background-color: rgb(178, 253, 228); */
        /* border: 1.25px solid #e7fafb;   */
        border-radius: 20px;
    }
</style>
