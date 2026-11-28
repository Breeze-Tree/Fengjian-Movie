<template>
    <div class="app-container">
        <div id="four">
          <div id="one">
                <img v-if="bannerInfo.imageUrl" :src="bannerInfo.imageUrl" alt=""
                     style="width: 904.85px; height: 704.85px;">
          </div>
            <div id="two">
                <el-form label-width="120px">
                  <el-form-item label="片名:">
                    <el-input v-model="bannerInfo.title" placeholder="示例：C语言速成" style="width: 300px;"/>
                  </el-form-item>

                  <el-form-item label="课程id:">
                    <el-input v-model="bannerInfo.sort" :autosize="{ minRows: 2, maxRows: 6 }" placeholder="对应的课程id号" style="width: 300px;"/>
                  </el-form-item>

                    <el-form-item label="封面链接:">
                        <el-input v-model="bannerInfo.imageUrl" controls-position="right" placeholder="请填写封面链接" style="width: 300px;"/>
                    </el-form-item>


                    <el-form-item>
                        <el-button :disabled="saveBtnDisabled" type="primary" @click="next">保存修改</el-button>
                    </el-form-item>
                </el-form>
            </div>
        </div>
    </div>
</template>

<script>

import bannerAPI from '@/api/banner'
    export default {

        data() {
            return {
            saveBtnDisabled: false, // 保存按钮是否禁用
            bannerInfo:{
                imageUrl: "",
                title: "",
                deleted: 1
            },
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
            // console.log('add created')
            // this.getClassfList()
        },
        methods: {
            //判断路由是否有id
            init(){
                if(this.$route.params && this.$route.params.id){
                    //根据id 查询进行数据回显
                    const id = this.$route.params.id
                    //根据id查询
                    console.log(id)
                    this.getIdBanner(id)
                }else{
                    //没有，则清空表单
                    this.bannerInfo = {}
                }
            },

            toggleFloat() {
                this.isFloat = !this.isFloat;
                //使用nextTick方法或者setTimeout延迟重绘
                this.$nextTick(() => {
                    window.setTimeout(() => {
                    window.dispatchEvent(new Event('resize'));
                    }, 0);
                });
            },
            next() {
                console.log(this.bannerInfo.id)
                if(!this.bannerInfo.id){
                    //添加
                    this.bannerInfo.deleted = 0
                    this.addBanner()
                }else {
                    //修改
                    this.updateBanner()
                    this.toggleFloat()
                }

            },
            addBanner(){
                if(this.bannerInfo.title=="" || this.bannerInfo.title=="" || this.bannerInfo.imageUrl=="" || this.bannerInfo.imageUrl==null || this.bannerInfo.sort == null || this.bannerInfo.sort == ""){
                    this.$message({
                                    type: 'error',
                                    message: 'banner片名或轮播图片链接信息未填写!'
                                })
                }else{
                    bannerAPI.addBannerInfo(this.bannerInfo)
                        .then(response => {
                            // const nid = response.data.newid
                            this.$message({
                                        type: 'success',
                                        message: '添加成功!'
                                    })
                            this.$router.push({ path: '/banner/bannerlist/'})
                        })
                        .catch(() => {
                            this.$message({
                                        type: 'error',
                                        message: '添加失败!'
                                    })
                        })
                }
            },
            //根据id查询电影信息
            getIdBanner(id){
                bannerAPI.getBannerInfoById(id)
                    .then(response => {
                        console.log('getIdMovie')
                        this.bannerInfo = response.data.item
                        console.log('this.bannerInfo:'+this.bannerInfo)

                    })
            },
            updateBanner(){
                if(this.bannerInfo.title==null || this.bannerInfo.title=="" || this.bannerInfo.imageUrl=="" || this.bannerInfo.imageUrl==null || this.bannerInfo.sort == null || this.bannerInfo.sort == ""){
                    this.$message({
                                    type: 'error',
                                    message: 'banner片名或轮播图片链接信息未填写!'
                                })
                }else{
                    bannerAPI.updateBannerInfoById(this.bannerInfo)
                        .then(() =>{
                            return this.$message({
                                type: 'success',
                                message: '修改成功!'
                            })

                        })
                        .then(() => {
                            this.$router.push({path: '/banner/bannerlist/'})
                        })
                        .catch(() => {
                            this.$message({
                                type: 'error',
                                message: '修改失败!'
                            })
                        })
                }
        }

        }
    }
</script>
<style scoped>
    #one{
      align-items: center;
      height: 730px;
        /*float: left;*/
        /*margin-left: 160px;*/
    }
    #two{
        /* float: right;
        transform: translateY(-450px); */
        /*margin-right: -400px;*/
        align: center;
        margin-top: -300px;
    }

    #four{
        display: flex;
        flex-direction: column;
        align-items: center;
        width: 100%;
        height: 750px;
        /*margin: center;*/
        overflow: hidden;
    }
    img{
        min-width: 100%;
        /*align-items: center;*/
        max-height: 50%;

    }

</style>
