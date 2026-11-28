<template>
  <!-- 添加加载判断 -->
  <div class="movie-details" v-if="fmovieInfo && fmovieInfo.movieImg">
    <!-- 课程详情 开始 -->
    <section class="container1">
      <section class="movie-details-area">
        <div class="container">
          <div class="row align-items-center position-relative">
            <div class="col-xl-3 col-lg-4">
              <div class="movie-details-img">
                <!-- 添加安全判断 -->
                <img v-if="fmovieInfo && fmovieInfo.movieImg" :src="fmovieInfo.movieImg" class="mimg" alt="电影封面">
              </div>
            </div>
            <div class="col-xl-6 col-lg-8">
              <div class="movie-details-content">
                <h2></h2>
                <div class="banner-meta">
                  <ul>
                    <li class="category">
                      <i href="#">{{ fmovieInfo ? fmovieInfo.movieName : '加载中...' }}</i>
                    </li>
                    <li class="quality" v-for="cf in movieClassfList" :key="cf.id">
                      <span><i>4K </i></span>
                      <!-- 添加安全判断 -->
                      <span>{{ fmovieInfo && fmovieInfo.movieRegion ? fmovieInfo.movieRegion : '' }}</span>
                      <i>|</i>
                      <!-- 添加安全判断 -->
                      <span><i v-if="fmovieInfo && fmovieInfo.movieType == cf.id">{{ cf.className }}</i></span>
                    </li>

                    <!-- 修改这里：添加判断 -->
                    <span class="my">
                      <i v-if="fmovieInfo && fmovieInfo.movieYear == -100">2010-更早</i>
                    </span>
                    <span class="my">
                      <i v-if="fmovieInfo && fmovieInfo.movieYear != -100">{{ fmovieInfo.movieYear }}</i>
                    </span>

                    <!-- 添加安全判断 -->
                    <li class="click-info"><span>浏览：{{ (fmovieInfo && fmovieInfo.click_num) ? fmovieInfo.click_num : 0 }}次</span></li>
                    <li class="release-time">
                      <span><i class="fa-calendar-alt">{{ fmovieInfo ? fmovieInfo.movieAuthor : '' }}</i></span>
                    </li>
                    <li class="release-time">
                      <span><i class="far">{{ fmovieInfo ? fmovieInfo.movieDescription : '' }}</i></span>
                    </li>
                  </ul>
                </div>
              </div>
            </div>
            <div>
              <span class="collect" v-on:click="collectclick()">
                <i>
                  <img
                    style="width:20px;height:20px"
                    :class="{ grayscale: isGray, png: png }"
                    src="~assets/img/DM_20230826201220_001.png"
                    alt="收藏"
                  >
                </i>
                <i>收藏</i>
              </span>
            </div>
            <div class="score" style="padding: 180px 70px;">
              <h2 style="margin-top: -155px;">
                <i style="color:aliceblue;font-size: 17px;margin-top: 100px">评分：</i>
                <!-- 添加安全判断 -->
                <span style="color: #8FD19E;font-size: 50px;">{{ fmovieInfo && fmovieInfo.movieScore ? fmovieInfo.movieScore : 0 }}</span>
              </h2>
            </div>
            <div class="video">
              <fieldset class="qBox">
                <!-- 添加安全判断 -->
                <legend>《<span class="keyword">{{ fmovieInfo ? fmovieInfo.movieName : '电影' }}</span>》在线播放&nbsp;
                  共 {{ videoEpisodes && videoEpisodes.length > 0 ? videoEpisodes.length : 0 }} 集</legend>

                <!-- 调试信息 -->
<!--                <div style="color: #ff6b6b; font-size: 12px; margin-bottom: 5px;">-->
<!--&lt;!&ndash;                  视频集数: {{ videoEpisodes && videoEpisodes.length > 0 ? videoEpisodes.length : 0 }} 集&ndash;&gt;-->
<!--                  <span v-if="debugMode" style="color: #ccc; font-size: 10px;">-->
<!--                    (解析状态: {{ dataStatus }})-->
<!--                  </span>-->
<!--                </div>-->

                <!-- 动态渲染集数按钮 -->
                <div v-if="videoEpisodes && videoEpisodes.length > 0" class="episode-buttons">
                  <div v-for="(episode, index) in videoEpisodes" :key="index" class="video-btn">
                    <el-button
                      :class="{v1: currentEpisodeIndex === index}"
                      style="margin-top: -28px;margin-left: 3px;background-color: transparent;border: 1px dashed #fbfdfd;;width: 50px;height: 30px;"
                      @click="handleEpisodeClick(index, episode.url)"
                    >
                      <span class="video5">{{ episode.name || `第${index + 1}集` }}</span>
                    </el-button>
                  </div>
                </div>
                <div v-else-if="loading">
                  <!-- 加载中 -->
                  <span style="color: #ccc;">加载视频列表中...</span>
                </div>
                <div v-else>
                  <!-- 没有集数时显示提示 -->
                  <span style="color: #ccc;">暂无在线播放资源</span>
                </div>

                <el-collapse-transition>
                  <div v-show="showVideoFlag && currentVideoUrl">
                    <div class="transition-box">
                      <div class="video-container">
                      <iframe
                        width="740" height="414"
                        frameborder="0"
                        :src="currentVideoUrl"
                        scrolling="no"
                        referrerpolicy="unsafe-url"
                        allowfullscreen="allowfullscreen"
                        @load="onIframeLoad"
                        loading="lazy"
                        sandbox="allow-same-origin allow-scripts allow-popups allow-forms"
                        style="background-color: #000;"
                        ref="wyIframe"
                      >
                        <p>您的浏览器不支持iframe标签，请升级浏览器或通过其他方式观看</p>
                      </iframe>
                      <div v-if="currentEpisodeIndex !== null && videoEpisodes[currentEpisodeIndex]"
                           style="color: white; padding: 10px;">
                        正在播放: {{ videoEpisodes[currentEpisodeIndex].name || `第${currentEpisodeIndex + 1}集` }}
                      </div>
                        </div>
                    </div>
                  </div>
                </el-collapse-transition>
              </fieldset>

              <fieldset class="qBox2">
                <!-- 添加安全判断 -->
                <legend>《<span class="keyword">{{ fmovieInfo ? fmovieInfo.movieName : '电影' }}</span>》网盘资源&nbsp;</legend>
                <div class="video-3">
                  <el-button @click="showNetdisk(1)" :class="{n1: netdisk1 === true}" style="margin-top: -18px;margin-left: 5px;background-color: transparent;border: 0px dashed #fbfdfd;;width: 50px;height: 20px;">资源1</el-button>
                </div>
                <div class="video-1">
                  <el-button @click="showNetdisk(2)" :class="{n1: netdisk2 == true}" style="margin-top: -18px;margin-left: 2px;background-color: transparent;border: 0px dashed #fbfdfd;;width: 50px;height: 20px;">资源2</el-button>
                </div>

                <el-collapse-transition>
                  <div v-show="netdisk1">
                    <div class="transition-box2">
                      <div class="netdiskfont">
                      <i style="width: 350px; height:60px;">{{ fmovieInfo ? fmovieInfo.movieName : '' }}</i><br>
                      <!-- 添加安全判断 -->
                      <a v-if="fmovieInfo && fmovieInfo.netdisk" :href="fmovieInfo.netdisk">{{ fmovieInfo.netdisk }}</a>
                      <span v-else style="color: #ccc;">暂无资源</span>
                      </div>
                    </div>
                  </div>
                </el-collapse-transition>

                <el-collapse-transition>
                  <div v-show="netdisk2">
                    <div class="transition-box2">
                      <div class="netdiskfont">
                      <i style="width: 350px; height:60px;">{{ fmovieInfo ? fmovieInfo.movieName : '' }}</i><br>
                      <!-- 添加安全判断 -->
                      <a v-if="fmovieInfo && fmovieInfo.netdisk2" :href="fmovieInfo.netdisk2">{{ fmovieInfo.netdisk2 }}</a>
                      <span v-else style="color: #ccc;">暂无资源</span>
                      </div>
                    </div>
                  </div>
                </el-collapse-transition>
              </fieldset>

              <div class="movie-container">
                <div class="seem">
                  <div class="sp">
                    <span>推</span>
                    <span>|</span>
                    <span>荐</span>
                  </div>
                </div>
                <div class="ssd" v-for="ml in movieList" :key="ml.id">
                  <img @click="handleImageClick(ml.id)" class="smovie" :src="ml.movieImg" alt="推荐电影">
                </div>
              </div>
            </div>
          </div>
        </div>
      </section>
    </section>
  </div>
  <!-- 加载状态 -->
  <div v-else class="loading-container">
    <div class="loading-text">正在加载电影信息...</div>
  </div>
</template>

<script>
import cookie from 'js-cookie'
import frontMovie from '@/api/movie'
import collectAPI from '@/api/collect'

export default {
  data() {
    return {
      loading: false,  // 新增加载状态
      videoEpisodes: [],  // 视频集数数组
      currentEpisodeIndex: null,  // 当前选中的集数索引，null表示没有选中
      currentVideoUrl: '', // 当前播放的视频链接
      showVideoFlag: false, // 是否显示视频播放器
      listLoading: false,
      list: {}, // 每页数据list集合
      total: 0,  // 总记录数
      page: 1,   // 当前页
      limit: 5,  // 每页记录数
      movieid: -1,
      isCollected: false, // 当前收藏状态
      isGray: true, // 控制图片是否为灰度
      // png: true, // 控制图片是否显示png样式
      show1: false,
      show2: false,
      show3: false,
      netdisk1: false,
      netdisk2: false,
      collectList: {
        id: null,
        mid: 0,
        uid: 0
      },
      movieList: [],  // 查询n条电影列表
      movieClassfList: [],  // 分类集合
      fmovieInfo: null, // 电影信息
      loginInfo: {
        id: "",
        username: '',
        email: '',
        nickname: '',
        role: ""
      },
      searchObj: {},
      clickLoading: false,
      currentClickNum: 0,
      debugMode: true,  // 调试模式
      dataStatus: '未加载'  // 数据加载状态
    }
  },
  mounted() {
    // 页面加载完成后的初始化
  },
  created() {
    this.showInfo()
    this.initClassf()
    this.getNmovie()
    this.init()
  },
  methods: {
    onIframeLoad() {
      console.log('iframe加载完成')
      // 滚动到视频位置
      this.$refs.wyIframe?.scrollIntoView({ behavior: 'smooth', block: 'nearest' })
    },

    // 查询分类
    initClassf() {
      frontMovie.getAllClassf()
        .then(response => {
          this.movieClassfList = response.data.data.items
          console.log('分类列表:', this.movieClassfList)
        })
    },

    // 分页切换
    gotoPage(page) {
      frontMovie.getMovieList(page, 24, this.searchObj)
        .then(response => {
          this.movieList = response.data.data
        })
    },

    // 查询n-m条电影信息
    getNmovie() {
      let a = 0;
      let b = 0;
      if (this.$route.params.id > 3) {
        a = this.$route.params.id - 3
        b = this.$route.params.id - 1
      } else {
        a = 11
        b = 13
      }

      frontMovie.getBetweenMovie(a, b)
        .then(response => {
          this.movieList = response.data.data.list
        })
    },

    // 根据id查询电影信息
    getFrontMovie(id) {
      frontMovie.getFrontMovieInfo(id)
        .then(response => {
          this.fmovieInfo = response.data.data.mInfo
          console.log('获取电影信息成功:', this.fmovieInfo)

          // 尝试从电影信息中解析视频集数
          this.parseVideoEpisodesFromMovieInfo()
        })
    },

    // 从电影信息中解析视频集数 - 修复版本
    parseVideoEpisodesFromMovieInfo() {
      if (!this.fmovieInfo) {
        console.log('❌ 电影信息为空')
        this.dataStatus = '电影信息为空'
        return
      }

      console.log('开始解析电影信息中的videoEpisodes字段:', this.fmovieInfo)

      // ✅ 修复：使用正确的字段名 videoEpisodes（驼峰），不是 video_episodes（下划线）
      let episodesField = null

      // 检查所有可能的字段名
      if (this.fmovieInfo.videoEpisodes) {
        episodesField = this.fmovieInfo.videoEpisodes
        console.log('✅ 找到 videoEpisodes 字段（驼峰）:', episodesField)
      } else if (this.fmovieInfo.video_episodes) {
        episodesField = this.fmovieInfo.video_episodes
        console.log('✅ 找到 video_episodes 字段（下划线）:', episodesField)
      } else if (this.fmovieInfo.videoEpisodeList) {
        episodesField = this.fmovieInfo.videoEpisodeList
        console.log('✅ 找到 videoEpisodeList 字段:', episodesField)
      }

      if (episodesField) {
        console.log('🔍 找到视频集数字段，数据类型:', typeof episodesField)
        console.log('字段内容:', episodesField)

        try {
          let episodesData = episodesField

          // 如果字段是字符串，尝试解析为JSON
          if (typeof episodesData === 'string') {
            console.log('🔍 videoEpisodes是字符串，尝试解析JSON')
            try {
              episodesData = JSON.parse(episodesData)
              console.log('✅ JSON解析成功:', episodesData)
            } catch (parseError) {
              console.error('❌ JSON解析失败:', parseError)
              console.error('解析的字符串:', episodesData)
              this.dataStatus = 'JSON解析失败'
              return
            }
          }

          // 确保解析后是数组
          if (Array.isArray(episodesData)) {
            console.log('✅ episodesData是数组，长度:', episodesData.length)
            console.log('数组内容:', episodesData)

            // 根据您的控制台数据，episodesData 应该是这样的结构：
            // [{title:"1",url:"https://player.youku.com/embed/XNDk5ODg0OTIzMg",duration:"15：00",episodeNumber:1}, ...]

            const formattedEpisodes = episodesData.map((episode, index) => {
              // 处理您的数据结构
              const title = episode.title || `第${index + 1}集`
              const url = episode.url || episode.link || episode.videoUrl || ''
              const episodeNumber = episode.episodeNumber || (index + 1)

              return {
                id: episodeNumber,
                name: title,
                url: url
              }
            }).filter(episode => {
              // 确保有有效的URL
              if (!episode.url) {
                console.warn(`跳过第${episode.id}集，没有URL`, episode)
                return false
              }
              return true
            })

            console.log('✅ 格式化后的视频集数:', formattedEpisodes)
            this.videoEpisodes = formattedEpisodes
            this.dataStatus = `解析成功，共${formattedEpisodes.length}集`

            // 如果有视频集数，默认显示第一个
            if (formattedEpisodes.length > 0) {
              console.log('✅ 有视频集数，默认显示第一个')
              this.currentEpisodeIndex = 0
              this.currentVideoUrl = formattedEpisodes[0].url
              this.showVideoFlag = false
              console.log('默认视频URL:', this.currentVideoUrl)
            } else {
              console.log('❌ 格式化后没有有效的视频集数')
              this.dataStatus = '没有有效的视频集数'
            }

          } else {
            console.warn('❌ videoEpisodes不是数组格式:', episodesData)
            this.dataStatus = 'videoEpisodes不是数组格式'

            // 如果不是数组，可能是其他格式，尝试转换
            if (typeof episodesData === 'object' && episodesData !== null) {
              console.log('尝试处理对象格式:', episodesData)
              try {
                const episodesArray = Object.entries(episodesData).map(([key, value]) => {
                  return {
                    id: value.id || parseInt(key) || 1,
                    name: value.title || value.name || `第${key}集`,
                    url: value.url || value.link || ''
                  }
                })
                this.videoEpisodes = episodesArray.filter(ep => ep.url)
                this.dataStatus = `解析成功(对象格式)，共${this.videoEpisodes.length}集`
              } catch (e) {
                console.error('处理对象格式失败:', e)
              }
            }
          }
        } catch (error) {
          console.error('❌ 解析videoEpisodes时发生错误:', error)
          this.dataStatus = '解析错误: ' + error.message
        }
      } else {
        console.warn('❌ 电影信息中没有找到videoEpisodes相关字段')
        console.log('可用的字段:', Object.keys(this.fmovieInfo))
        this.dataStatus = '无videoEpisodes字段'
      }
    },

    // 初始化方法
    init() {
      // 获取路由id值
      if (this.$route.params && this.$route.params.id) {
        const id = this.$route.params.id
        console.log('电影ID:', id)

        // 第一步：获取电影基本信息
        this.getFrontMovie(id)

        // 第二步：增加电影点击量
        this.incrementMovieClick(id)

        // 第三步：调用更新点击量的接口
        this.updateMovieClickCount(id)

        // 其他逻辑
        this.collectList.uid = this.loginInfo.id
        this.collectList.mid = this.$route.params.id
        this.searchObj.mid = this.collectList.mid
        this.searchObj.uid = this.collectList.uid
        this.getListCollect(1)
      }
    },

    // 处理集数点击 - 修复的折叠逻辑
    handleEpisodeClick(episodeIndex, url) {
      console.log('点击事件 - 第' + episodeIndex + '集，URL:', url)
      console.log('当前选中的集数索引:', this.currentEpisodeIndex)
      console.log('当前显示状态:', this.showVideoFlag)
      console.log('当前视频URL:', this.currentVideoUrl)

      // 如果点击的是当前正在播放的集数
      if (this.currentEpisodeIndex === episodeIndex) {
        // 当前集数正在播放，则折叠
        if (this.showVideoFlag) {
          console.log('🔽 折叠播放框（当前正在播放）')
          this.showVideoFlag = false
          // 不清空currentVideoUrl，以便下次点击时重新展开
        }
        // 当前集数已折叠，则展开
        else {
          console.log('🔼 展开播放框（已折叠的集数）')
          this.showVideoFlag = true
          this.currentVideoUrl = url
        }
      }
      // 点击的是其他集数
      else {
        console.log('▶️ 切换到新集数：' + episodeIndex)
        this.currentEpisodeIndex = episodeIndex
        this.currentVideoUrl = url
        this.showVideoFlag = true

        // 滚动到视频位置
        setTimeout(() => {
          const iframe = document.querySelector('iframe')
          if (iframe) {
            iframe.scrollIntoView({ behavior: 'smooth', block: 'center' })
          }
        }, 300)
      }
    },

    // 更新电影分类点击量
    async updateMovieClickCount(id) {
      try {
        console.log('开始更新电影点击量，电影ID:', id)
        const response = await frontMovie.getMovieDetail(id)

        if (response.data && response.data.code === 20000) {
          console.log('√ 电影分类点击量更新成功')
        } else {
          console.warn('电影分类点击量更新失败:', response.data?.message || '未知错误')
        }
      } catch (error) {
        console.error('更新电影分类点击量异常:', error)
      }
    },

    // 增加电影点击量
    async incrementMovieClick(id) {
      if (!id) {
        console.warn('电影ID无效，跳过点击量更新')
        return
      }

      try {
        console.log('开始增加电影点击量，电影ID:', id)
        this.clickLoading = true

        const response = await frontMovie.incrementClickNum(id)
        console.log('点击量接口响应:', response)

        if (response.data && response.data.code === 20000) {
          console.log('√ 电影点击量增加成功')
          this.currentClickNum = response.data.data?.clickNum || 0
          this.$message.success('欢迎观看本影片！')
        } else {
          console.warn('电影点击量增加失败:', response.data?.message || '未知错误')
        }
      } catch (error) {
        console.error('增加电影点击量异常:', error)
      } finally {
        this.clickLoading = false
      }
    },

    handleImageClick(id) {
      this.$router.push({ path: '/movie/' + id })
    },

    showNetdisk(n) {
      if (n == 1) {
        this.netdisk1 = !this.netdisk1
        this.netdisk2 = false
        window.scrollTo(0, 160);
      } else if (n == 2) {
        this.netdisk2 = !this.netdisk2
        this.netdisk1 = false
        window.scrollTo(0, 160);
      }
    },

    // 收藏功能
    collectclick() {
      if (this.isGray) {
        this.isGray = !this.isGray; // 切换图片颜色状态
        // 获取路由id值
        if (this.$route.params && this.$route.params.id) {
          this.saveCollect()
          console.log(this.loginInfo)
        }
      } else {
        this.removeDataById(this.list[0].id)
      }
      console.log(this.isGray)
    },

    // 添加收藏信息
    saveCollect() {
      // 调用后台接口方法
      collectAPI.saveCollect(this.collectList)
        .then(() => {
          return this.$message({
            type: 'success',
            message: '收藏成功!'
          })
        })
        .then(() => {
          this.getListCollect(1)
        })
        .catch(() => {
          this.$message({
            type: 'error',
            message: '添加失败!'
          })
        })
    },

    // 从token中获取信息
    showInfo() {
      var userStr = cookie.get('fjzy_ucenter')
      if (userStr) {
        this.loginInfo = JSON.parse(userStr)
      } else {
        this.$router.push({ path: '/login' })
      }
    },

    // 删除收藏方法
    removeDataById(id) {
      this.$confirm('此操作将永久取消该收藏, 是否继续?', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        collectAPI.deleteCollect(id)
        this.isGray = true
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
    },

    // 分页查询
    getListCollect(page) {
      this.page = page
      this.listLoading = true
      collectAPI.getMovieCollectPageList(this.page, this.limit, this.searchObj)
        .then(response => {
          this.list = response.data.data.items
          for (let i = 0; i < this.list.length; i++) {
            if (this.list[i]) {
              this.isGray = false
            }
          }
          this.total = response.data.data.total
          this.listLoading = false
        })
        .catch(response => {
          console.log(response)
        })
    }
  }
};
</script>

<style scoped>
.container1{
  margin-left: 140px;
}
.video-btn {
  display: inline-block;
  height:20px;
  align-items: center;
  margin-bottom: 10px;
}

.episode-buttons {
  display: flex;
  flex-wrap: wrap;
  gap: 5px;
  /*height: 50px;*/
  margin-top: 10px;
}
.qBox{
  height: 100px;
  width: 360px;
}
.qBox2{
  height: 70px;
}
.v1 {
  background-color: #8FD19E !important;
  color: white !important;
  border: 1px solid #8FD19E !important;
}
.grayscale {
  filter: grayscale(100%);
}
.row{
  margin-left: -120px;
}
.png{
  filter: grayscale(0%);
}
.collect{
  display: flex;
  font-size:15px;
  flex-direction: row;
  position: absolute;
  width: 70px;
  height: 20px;
  margin-top: -190px;
  margin-left:820px;
}
.collect i{
  color: white;
}
.ss-mask{
  width: 75px;
}
.sss{
  display: inline-block;
  margin-top: -245px;
  margin-left: 250px;
  width: 100px;
}
.s{
  border: 1.25px solid #e7fafb;
  border-radius: 12px;
  text-align: center;
  width: 90px;
  height: 20px;
  font-size: 15px;
}
.movie-container {
  /* display: flex; */
  /*margin-top: 25px;*/
  margin-left: -50px;
}
.ssd{
  display: inline-block;
  width: 20px;
  margin-top: -245px;
  margin-left: 240px;
}
.smovie{
  margin: center;
  margin-top: 100px;
  padding-top: 0px;
  width: 200px;
  height: 270px;
}
.sp{
  width: 200px;
  height: 50px;
  margin-left: 320px;
  margin-top: 90px;
}
.seem{
  margin-top: 390px;
  margin-left:180px;
  font-size: 25px;
  text-align: center;
  width: 1000px;
  height: 200px;
  color: white;
}

.fa-calendar-alt{
  position: absolute;
  margin-top: 130px;
  width: 800px;
  height: auto;
}
.my{
  position: absolute;
  width: 70px;
  height: 20px;
  margin-top: 110px;
  margin-left: 220px;
}
.far {
  position: absolute;
  margin-top: 120px;
  margin-bottom: 20px;
  width: 600px;
  height: auto;
}
.video{
  height: 500px;
  margin-top: 20px;
  line-height: 10px;
}
.quality{
  position: absolute;
  margin-top: 90px;
  width: 800px;
  height: 100px;
}
.quality span{
  font-weight: normal;
  padding-right: 3px;

  height: 30px;
}
.ii{
  position: absolute;
  margin-top: 200px;
  margin-left: -50px;
  font-size: 25px;
  z-index: 999;
  color: white;
}
.movie-details{
  width:100%;
  height:1300px;
  background-image: url('~/assets/img/movie_details_bg.jpg')
}
.movie-details-img {
  width: 300px;
  height: 400px;
}
.mimg{
  max-width: 410px;
  max-height: 540px;
  margin-top: 100px;
  margin-left: 100px;
}
.mdf{
  width:100%;
  height:100%;
  background-color: aliceblue;
}
.banner-meta{
  position: absolute;

  font-size: 15px;
  margin-left: 500px;
  margin-top: -300px;
  color: #ffffff;
}
.category{
  position: absolute;
  padding-bottom: 20px;
  width: 800px;
  height: auto;
  color: #ffffff;
  font-size: 50px;
}
li{
  padding : 20px ;
}
.score{
  position: absolute;
  margin-top: -226px;
  margin-left: 900px;
}
fieldset {
  padding: 13px 13px 13px 13px;
  margin: 0px 2px;
  margin-top: -50px;
  margin-left: 513px;
  border-radius: 15px;
  margin-bottom: 80px;
  border: 1px dashed white;
  width: 360px;
  height: 55px;
  color: white;
}
legend {
  padding: 2px;
  border: 0;
  width: auto;
}
.v1 {
  background-color: #262626;
  height: 50px;
  color: #feffff;
}
.n1 {
  background-color: #262626;
  color: #feffff;
}
.video5{

}
.keyword{
  font-size: 13px;
}
.video-3{
  color: white;
  width: 90px;
  height: 5px;
  position: absolute;
  margin-top: 0px;
  margin-left: 4px;
  border: 1px dashed #fbfdfd;
  border-radius: 13px;
  background-color: transparent;
  padding: 5px 3px 19px 5px ;
}
.video-1{
  color: white;
  width: 90px;
  height: 5px;
  position: absolute;
  margin-top: 0px;
  margin-left: 111px;
  border: 1px dashed #fbfdfd;
  border-radius: 13px;
  background-color: transparent;
  padding: 5px 8px 19px 8px ;
}
.video-2{
  color: white;
  width: 90px;
  height: 5px;
  position: absolute;
  margin-top: -12px;
  margin-left: 230px;
  border: 1px dashed #fbfdfd;
  border-radius: 13px;
  background-color: transparent;
  padding: 5px 8px 19px 8px ;
}
.transition-box {
  margin-bottom: 10px;
  width: 743px;
  height: 432px;
  /*overflow: hidden; !* 关键：隐藏超出部分 *!*/
  border: 1px dashed #fbfdfd;
  border-radius: 4px;
  text-align: center;
  color: #fff;
  padding: 0px 20px;
  box-sizing: border-box;
  margin-right: 23px;
  margin-top: 19px;
  background-color: #1d3552;
  z-index: 999;
}
.netdiskfont{
  margin-top: 20px;
}
.transition-box2 {
  margin-bottom: 10px;
  width: 350px;
  height: 60px;
  border: 1px dashed #fbfdfd;
  border-radius: 4px;
  text-align: center;
  color: #fff;
  padding: 0px 20px;
  box-sizing: border-box;
  margin-right: 23px;
  margin-top: 49px;
  z-index: 999;
}
a{
  color: white;
}
iframe{
  position: absolute;
  margin-left: -381px;
  z-index: 999;
  overflow-x: hidden !important;
  width: 100%; /* iframe的原始宽度设为100% */
  height: 100%; /* iframe的原始高度设为100% */
  border: none;
  /* 关键：通过transform进行放大和位移 */
  transform: scale(1.05) translate(-4%, -32%); /* ！！！需要您手动调整这两个值！！！ */
  transform-origin: 0 0; /* 缩放的原点设为左上角 */
}
.click-info {
  position: absolute;
  margin-top: 145px;
  right: -253px;
  color: white;
  padding: 5px 10px;
  border-radius: 15px;
  font-size: 15px;
  display: flex;
  align-items: center;
  gap: 5px;
}
.click-info i {
  font-size: 14px;
}
/* 外层容器：定义最终显示的区域（即您希望播放器显示的大小和位置） */
.video-container {
  width: 743px; /* 最终显示区域的宽度，可调整 */
  height: 600px; /* 最终显示区域的高度，按16:9比例设置 */
  overflow: hidden; /* 关键：隐藏超出部分 */
  /*overflow-x: hidden !important;*/
  /*border: 1px solid #ccc; !* 可选：边框，便于观察 *!*/
  /*margin: 0 auto; !* 居中 *!*/
  margin-left: -20px;
  position: relative;
}

/* 内层iframe：嵌入整个B站页面，并进行缩放和位移 */

</style>
