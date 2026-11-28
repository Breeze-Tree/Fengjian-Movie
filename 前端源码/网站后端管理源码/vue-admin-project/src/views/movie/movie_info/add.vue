<template>
  <div class="app-container">
    <!-- 头部标题区域 -->
    <div class="header-section">
      <h2 class="page-title">
        修改课程
      </h2>
      <el-steps
        :active="2"
        process-status="wait"
        align-center
        class="steps-container"
      >
        <el-step title="填写课程基本信息"></el-step>
        <el-step title="提交确认"></el-step>
      </el-steps>
    </div>

    <!-- 基本信息表单区域 -->
    <div class="form-section">
      <div class="form-content">
        <!-- 左侧：封面图片 -->
        <div class="cover-container">
          <img v-if="movieInfo.movieImg"
               :src="movieInfo.movieImg"
               alt="课程封面"
               class="cover-image"
               @error="handleImageError">
          <div v-else class="cover-placeholder">
            <i class="el-icon-picture-outline"></i>
            <span>暂无封面</span>
          </div>
        </div>

        <!-- 右侧：表单 -->
        <div class="form-container">
          <el-form label-width="100px"
                   :model="movieInfo"
                   :rules="formRules"
                   ref="movieForm"
                   class="movie-form">

            <!-- 第一行：课程名、评分、年代 -->
            <div class="form-row">
              <el-form-item label="课程名:" prop="movieName" class="form-item">
                <el-input v-model="movieInfo.movieName"
                          placeholder="示例：数据结构"
                          class="form-input"></el-input>
              </el-form-item>

              <el-form-item label="评分:" class="form-item">
                <el-input v-model="movieInfo.movieScore"
                          placeholder="示例：8.5"
                          class="form-input"></el-input>
              </el-form-item>

              <el-form-item label="年代:" class="form-item">
                <el-input v-model="movieInfo.movieYear"
                          placeholder="提示：2011之前填'-100'"
                          class="form-input"></el-input>
              </el-form-item>
            </div>

            <!-- 第二行：地区、类型 -->
            <div class="form-row">
              <el-form-item label="地区:" prop="movieRegion" class="form-item">
                <el-select
                  v-model="movieInfo.movieRegion"
                  placeholder="请选择地区"
                  class="form-select"
                  clearable>
                  <el-option
                    v-for="classf in classfs"
                    :key="classf.id"
                    :label="classf.classRegion"
                    :value="classf.classRegion"/>
                </el-select>
              </el-form-item>

              <el-form-item label="类型:" prop="movieType" class="form-item">
                <el-select
                  v-model="movieInfo.movieType"
                  placeholder="请选择类型"
                  class="form-select"
                  clearable>
                  <el-option
                    v-for="classf in classfs"
                    :key="classf.id"
                    :label="classf.className"
                    :value="classf.id"/>
                </el-select>
              </el-form-item>
            </div>

            <!-- 第三行：讲师 -->
            <div class="form-row-single">
              <el-form-item label="讲师:" prop="movieAuthor" class="full-width-item">
                <el-input v-model="movieInfo.movieAuthor"
                          placeholder="请填写讲师名称"
                          class="form-input-full"></el-input>
              </el-form-item>
            </div>

            <!-- 第四行：封面链接 -->
            <div class="form-row-single">
              <el-form-item label="封面:" prop="movieImg" class="full-width-item">
                <el-input v-model="movieInfo.movieImg"
                          placeholder="请填写封面图片链接"
                          class="form-input-full"></el-input>
              </el-form-item>
            </div>
            <el-form-item label="网盘1:" prop="netdisk">
              <el-input
                v-model="movieInfo.netdisk"
                placeholder="请输入网盘1链接"
                style="width: 400px;"
                clearable
              />
            </el-form-item>

            <el-form-item label="网盘2:" prop="netdisk2">
              <el-input
                v-model="movieInfo.netdisk2"
                placeholder="请输入网盘2链接"
                style="width: 400px;"
                clearable
              />
            </el-form-item>
            <!-- 第五行：简介 -->
            <div class="form-row-single">
              <el-form-item label="简介:" class="full-width-item">
                <el-input
                  type="textarea"
                  v-model="movieInfo.movieDescription"
                  :autosize="{ minRows: 3, maxRows: 6 }"
                  placeholder="请输入课程简介"
                  class="form-textarea"></el-input>
              </el-form-item>
            </div>


          </el-form>
        </div>
      </div>
    </div>

    <!-- 视频集数管理区域 -->
    <div class="video-section">
      <div class="section-header">
        <h3 class="section-title">
          <i class="el-icon-collection"></i>
          视频集数管理
        </h3>
        <el-divider></el-divider>
      </div>

      <!-- 状态提示 -->
      <el-alert
        v-if="!movieInfo.id && videoEpisodes.length > 0"
        title="提示：请先保存课程基本信息，再添加视频集数"
        type="warning"
        :closable="false"
        class="status-alert">
      </el-alert>

      <!-- 视频集数列表 -->
      <div v-if="videoEpisodes.length > 0" class="video-list-container">
        <div class="list-header">
          <h4 class="list-title">
            <i class="el-icon-video-play"></i>
            已添加的视频集数 ({{ videoEpisodes.length }}集)
          </h4>
        </div>
        <el-table :data="videoEpisodes"
                  border
                  stripe
                  class="video-table"
                  style="width: 100%">
          <el-table-column prop="episodeNumber"
                           label="集数"
                           width="80"
                           align="center"
                           header-align="center">
          </el-table-column>

          <el-table-column prop="title"
                           label="标题"
                           min-width="200">
            <template slot-scope="scope">
              <el-tooltip :content="scope.row.title"
                          placement="top">
                <span class="episode-title">
                  {{ scope.row.title.length > 25 ? scope.row.title.substring(0, 25) + '...' : scope.row.title }}
                </span>
              </el-tooltip>
            </template>
          </el-table-column>

          <el-table-column prop="url"
                           label="视频地址"
                           min-width="300">
            <template slot-scope="scope">
              <el-tooltip :content="scope.row.url"
                          placement="top">
                <a :href="scope.row.url"
                   target="_blank"
                   class="video-link">
                  <i class="el-icon-link"></i>
                  {{ scope.row.url.length > 30 ? scope.row.url.substring(0, 30) + '...' : scope.row.url }}
                </a>
              </el-tooltip>
            </template>
          </el-table-column>

          <el-table-column prop="duration"
                           label="时长"
                           width="100"
                           align="center"
                           header-align="center">
          </el-table-column>

          <el-table-column label="操作"
                           width="200"
                           align="center"
                           fixed="right">
            <template slot-scope="scope">
              <el-button
                type="warning"
                size="mini"
                @click="editEpisode(scope.row, scope.$index)"
                icon="el-icon-edit"
                title="编辑此集数"
                class="action-btn">
                编辑
              </el-button>
              <el-button
                type="danger"
                size="mini"
                @click="confirmDeleteEpisode(scope.row, scope.$index)"
                icon="el-icon-delete"
                title="删除此集数"
                class="action-btn">
                删除
              </el-button>
            </template>
          </el-table-column>
        </el-table>
      </div>

      <div v-else class="empty-video">
        <el-alert
          title="暂无视频集数"
          type="info"
          :closable="false"
          description="请点击下方按钮添加视频集数"
          class="empty-alert">
        </el-alert>
      </div>

      <!-- 添加/编辑视频集数表单 -->
      <div class="episode-form-container">
        <div class="form-header">
          <h4 class="form-title">
            <i class="el-icon-edit-outline"></i>
            {{ isEditingEpisode ? '编辑集数' : '添加新集数' }}
          </h4>
        </div>

        <el-form :model="newEpisode"
                 label-width="100px"
                 size="small"
                 class="episode-form"
                 ref="episodeForm">

          <div class="episode-form-row">
            <el-form-item label="集数标题"
                          prop="title"
                          required
                          class="episode-form-item">
              <el-input
                v-model="newEpisode.title"
                placeholder="请输入集数标题，如：第1章 算法基础"
                class="episode-input"
                clearable>
              </el-input>
            </el-form-item>
          </div>

          <div class="episode-form-row">
            <el-form-item label="视频地址"
                          prop="url"
                          required
                          class="episode-form-item">
              <el-input
                v-model="newEpisode.url"
                placeholder="请输入视频地址（URL），以http://或https://开头"
                class="episode-input"
                clearable>
              </el-input>
            </el-form-item>
          </div>

          <div class="episode-form-row">
            <el-form-item label="时长"
                          class="episode-form-item">
              <el-input
                v-model="newEpisode.duration"
                placeholder="格式：45:30 或 01:30:20"
                class="episode-input-small"
                clearable>
              </el-input>
            </el-form-item>
          </div>

          <!-- 操作按钮组 -->
          <div class="episode-button-group">
            <el-button
              v-if="!isEditingEpisode"
              type="primary"
              icon="el-icon-plus"
              @click="addVideoEpisode"
              :disabled="!newEpisode.title || !newEpisode.url"
              class="episode-action-btn">
              添加集数
            </el-button>

            <el-button
              v-else
              type="primary"
              icon="el-icon-check"
              @click="updateVideoEpisode"
              :disabled="!newEpisode.title || !newEpisode.url"
              class="episode-action-btn">
              更新集数
            </el-button>

            <el-button
              v-if="isEditingEpisode"
              type="info"
              icon="el-icon-close"
              @click="cancelEdit"
              class="episode-action-btn">
              取消编辑
            </el-button>

            <el-button
              type="danger"
              icon="el-icon-delete"
              @click="clearAllEpisodes"
              :disabled="videoEpisodes.length === 0"
              class="episode-action-btn">
              清空列表
            </el-button>
          </div>
          <!-- 主按钮组 -->
          <div class="main-button-group">
            <el-button
              type="primary"
              @click="saveMovieInfo"
              :loading="savingMovie"
              icon="el-icon-check"
              class="main-button">
              {{ savingMovie ? '保存中...' : '保存课程信息' }}
            </el-button>

            <el-button
              v-if="movieInfo.id"
              type="success"
              @click="saveVideoEpisodes"
              :disabled="videoEpisodes.length === 0 || savingVideos"
              :loading="savingVideos"
              icon="el-icon-video-camera"
              class="main-button">
              {{ savingVideos ? '保存视频中...' : '保存视频集数' }}
            </el-button>

            <el-button
              v-if="movieInfo.id"
              type="warning"
              @click="redirectToList"
              icon="el-icon-back"
              class="main-button">
              返回列表
            </el-button>
          </div>
        </el-form>
      </div>
    </div>

    <!-- 图片预览对话框 -->
    <el-dialog
      title="封面预览"
      :visible.sync="imagePreviewVisible"
      width="500px"
      class="image-preview-dialog">
      <div class="preview-content">
        <img :src="movieInfo.movieImg"
             alt="封面预览"
             class="preview-image">
      </div>
      <span slot="footer" class="dialog-footer">
        <el-button @click="imagePreviewVisible = false"
                   type="primary"
                   class="dialog-btn">
          关 闭
        </el-button>
      </span>
    </el-dialog>
  </div>
</template>

<script>
import Vue from 'vue'
import ElementUI from 'element-ui'
import movie_info from '@/api/movie_info'
Vue.use(ElementUI)

export default {
  name: 'MovieEdit',
  data() {
    return {
      savingMovie: false,
      savingVideos: false,
      movieInfo: {
        id: null,
        movieImg: "",
        movieName: "",
        movieType: "",
        movieRegion: "",
        movieDescription: "",
        movieScore: "",
        movieYear: "",
        movieAuthor: "",
        deleted: 0,
        netdisk:"",
        netdisk2:""
      },
      classfs: [],
      videoEpisodes: [],
      newEpisode: {
        title: '',
        url: '',
        duration: '',
        episodeNumber: 0
      },
      isEditingEpisode: false,
      editingIndex: -1,
      imagePreviewVisible: false,

      formRules: {
        movieName: [
          { required: true, message: '请输入课程名称', trigger: 'blur' },
          { min: 2, max: 50, message: '长度在 2 到 50 个字符', trigger: 'blur' }
        ],
        movieType: [
          { required: true, message: '请选择课程类型', trigger: 'change' }
        ],
        movieRegion: [
          { required: true, message: '请选择地区', trigger: 'change' }
        ],
        movieAuthor: [
          { required: true, message: '请输入讲师名称', trigger: 'blur' },
          { min: 2, max: 20, message: '长度在 2 到 20 个字符', trigger: 'blur' }
        ],
        movieImg: [
          { required: true, message: '请输入封面链接', trigger: 'blur' }
        ]
      }
    }
  },
  created() {
    console.log('MovieEdit 页面创建')
    this.init()
    this.getClassfList()
  },
  methods: {
    // 获取所有课程分类
    getClassfList() {
      movie_info.getAllClassfList()
        .then(response => {
          if (response.data && response.data.items) {
            this.classfs = response.data.items
            console.log('获取课程分类列表成功:', this.classfs.length)
          } else {
            console.warn('获取课程分类列表返回数据格式异常:', response)
            this.classfs = []
          }
        })
        .catch(error => {
          console.error('获取课程分类失败:', error)
          this.$message.error('获取课程分类失败')
          this.classfs = []
        })
    },

    // 根据id查询课程信息
    getIdMovie(id) {
      movie_info.getMovieInfoById(id)
        .then(response => {
          if (response.data && response.data.mInfo) {
            this.movieInfo = response.data.mInfo
            console.log('获取课程信息成功:', this.movieInfo)

            // 加载视频集数
            this.loadVideoEpisodes(id)
          } else {
            this.$message.error('获取课程信息失败：数据格式错误')
          }
        })
        .catch(error => {
          console.error('获取课程信息失败:', error)
          this.$message.error('获取课程信息失败')
        })
    },

    // 初始化数据
    init() {
      if (this.$route.params && this.$route.params.id) {
        const id = this.$route.params.id
        console.log('修改模式，课程ID:', id)
        this.getIdMovie(id)
        document.title = '修改课程信息'
      } else {
        console.log('添加模式，初始化空数据')
        this.movieInfo = {
          id: null,
          movieImg: "",
          movieName: "",
          movieType: "",
          movieRegion: "",
          movieDescription: "",
          movieScore: "",
          movieYear: "",
          movieAuthor: "",
          deleted: 0
        }
        this.videoEpisodes = []
        document.title = '修改课程信息'
      }
    },

    // 加载视频集数
    loadVideoEpisodes(movieId) {
      if (!movieId) return

      movie_info.getVideoEpisodes(movieId)
        .then(response => {
          if (response.data && Array.isArray(response.data.episodes)) {
            this.videoEpisodes = response.data.episodes
            console.log('获取视频集数成功:', this.videoEpisodes.length)
          } else {
            this.videoEpisodes = []
            console.log('无视频集数数据')
          }
        })
        .catch(error => {
          console.error('获取视频集数失败:', error)
          this.videoEpisodes = []
        })
    },

    // 添加视频集数
    addVideoEpisode() {
      if (!this.newEpisode.title || !this.newEpisode.url) {
        this.$message.error('请填写标题和视频地址')
        return
      }

      this.videoEpisodes.push({
        title: this.newEpisode.title,
        url: this.newEpisode.url,
        duration: this.newEpisode.duration || '',
        episodeNumber: this.videoEpisodes.length + 1
      })

      this.newEpisode = {
        title: '',
        url: '',
        duration: '',
        episodeNumber: 0
      }

      this.$message.success('已添加到列表')
    },

    // 编辑集数
    editEpisode(episode, index) {
      this.isEditingEpisode = true
      this.editingIndex = index
      this.newEpisode = { ...episode }
      this.$message.info(`正在编辑第${episode.episodeNumber}集`)
    },

    // 更新集数
    updateVideoEpisode() {
      if (!this.newEpisode.title || !this.newEpisode.url) {
        this.$message.error('请填写标题和视频地址')
        return
      }

      if (this.editingIndex < 0 || this.editingIndex >= this.videoEpisodes.length) {
        this.$message.error('编辑索引无效')
        this.cancelEdit()
        return
      }

      this.videoEpisodes[this.editingIndex] = {
        ...this.videoEpisodes[this.editingIndex],
        title: this.newEpisode.title,
        url: this.newEpisode.url,
        duration: this.newEpisode.duration || ''
      }

      this.$message.success(`已更新第${this.videoEpisodes[this.editingIndex].episodeNumber}集`)
      this.cancelEdit()
    },

    // 取消编辑
    cancelEdit() {
      this.isEditingEpisode = false
      this.editingIndex = -1
      this.newEpisode = { title: '', url: '', duration: '', episodeNumber: 0 }
    },

    // 保存视频集数
    saveVideoEpisodes() {
      if (this.videoEpisodes.length === 0) {
        this.$message.warning('没有视频集数可以保存')
        return
      }

      if (!this.movieInfo.id) {
        this.$message.error('请先保存课程基本信息')
        return
      }

      this.$confirm('确定要保存所有视频集数到数据库吗？', '保存确认', {
        confirmButtonText: '确定保存',
        cancelButtonText: '取消',
        type: 'warning',
        closeOnClickModal: false
      }).then(() => {
        this.savingVideos = true

        movie_info.saveVideoEpisodes(this.movieInfo.id, this.videoEpisodes)
          .then(response => {
            if (response.data && response.data.success) {
              this.$message.success('视频集数保存成功')
              console.log('视频集数保存成功:', response.data)
            } else {
              this.$message.error(response.data ? response.data.message : '保存失败，返回数据异常')
            }
          })
          .catch(error => {
            console.error('保存视频集数失败:', error)
            this.$message.error('保存视频集数失败: ' + error.message)
          })
          .finally(() => {
            this.savingVideos = false
          })
      }).catch(() => {
        this.$message.info('已取消保存')
      })
    },

    // 确认删除集数
    confirmDeleteEpisode(episode, index) {
      this.$confirm(
        `确定要删除第${episode.episodeNumber}集 "${episode.title}" 吗？`,
        '删除确认',
        {
          confirmButtonText: '确定删除',
          cancelButtonText: '取消',
          type: 'warning',
          confirmButtonClass: 'el-button--danger',
          closeOnClickModal: false
        }
      ).then(() => {
        this.videoEpisodes.splice(index, 1)
        this.resetNumbers()
        this.$message.success(`已删除第${episode.episodeNumber}集`)
      }).catch(() => {
        this.$message.info('已取消删除')
      })
    },

    // 清空所有集数
    clearAllEpisodes() {
      this.$confirm('确定要清空所有视频集数吗？这将删除所有已添加的集数。', '清空确认', {
        confirmButtonText: '确定清空',
        cancelButtonText: '取消',
        type: 'warning',
        confirmButtonClass: 'el-button--danger',
        closeOnClickModal: false
      }).then(() => {
        this.videoEpisodes = []
        this.$message.success('已清空所有集数')
      }).catch(() => {
        this.$message.info('已取消清空')
      })
    },

    // 重新编号
    resetNumbers() {
      this.videoEpisodes.forEach((item, index) => {
        item.episodeNumber = index + 1
      })
    },

    // 保存课程信息
    saveMovieInfo() {
      this.$refs.movieForm.validate((valid) => {
        if (valid) {
          this.savingMovie = true
          this.updateMovie()
        } else {
          this.$message.error('请填写完整的课程信息')
          return false
        }
      })
    },
// 更新课程
    updateMovie() {
      console.log('开始更新课程，ID:', this.movieInfo.id)
      console.log('更新数据:', JSON.stringify(this.movieInfo, null, 2))

      movie_info.updateMovie(this.movieInfo.id, this.movieInfo)
        .then(response => {
          console.log('更新响应:', response)

          // 简化成功判断逻辑
          if (response && response.success === true && response.code === 20000) {
            console.log('更新成功')
            this.$message.success(response.message || '课程信息更新成功')
            this.savingMovie = false

            // 可选：自动刷新页面数据
            this.init()
          } else {
            console.log('更新失败，响应:', response)
            const errorMsg = response ? (response.message || '更新失败') : '更新失败'
            this.$message.error('更新失败: ' + errorMsg)
            this.savingMovie = false
          }
        })
        .catch(error => {
          console.error('更新课程失败:', error)

          let errorMsg = '更新课程失败'
          if (error.response) {
            console.error('错误响应:', error.response)

            if (error.response.status === 500) {
              errorMsg = '服务器内部错误(500)，请检查后端日志'
            } else if (error.response.data && error.response.data.message) {
              errorMsg = error.response.data.message
            }
          } else if (error.message) {
            errorMsg = error.message
          }

          this.$message.error(errorMsg)
          this.savingMovie = false
        })
    },

    // 图片加载失败处理
    handleImageError(event) {
      event.target.style.display = 'none'
      const parent = event.target.parentElement
      const fallback = document.createElement('div')
      fallback.className = 'cover-placeholder'
      fallback.innerHTML = '<i class="el-icon-picture-outline"></i><span>图片加载失败</span>'
      parent.appendChild(fallback)
    },

    // 预览图片
    previewImage() {
      if (this.movieInfo.movieImg) {
        this.imagePreviewVisible = true
      }
    },

    // 跳转到列表页面
    redirectToList() {
      this.$router.push({ path: '/movie_info/list' })
    }
  }
}
</script>

<style scoped>
.app-container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 20px;
  background-color: #f5f7fa;
  min-height: 100vh;
}

/* 头部样式 */
.header-section {
  background: #fff;
  padding: 20px;
  border-radius: 8px;
  margin-bottom: 20px;
  box-shadow: 0 2px 12px 0 rgba(0,0,0,0.1);
}

.page-title {
  text-align: center;
  color: #303133;
  margin-bottom: 20px;
  font-weight: 500;
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 10px;
  font-size: 24px;
}

.steps-container {
  margin: 0 auto;
  max-width: 800px;
}

/* 表单区域 */
.form-section {
  background: #fff;
  border-radius: 8px;
  padding: 30px;
  margin-bottom: 20px;
  box-shadow: 0 2px 12px 0 rgba(0,0,0,0.1);
}

.form-content {
  display: flex;
  gap: 40px;
}

.cover-container {
  flex: 0 0 300px;
  height: 400px;
  border: 1px solid #ebeef5;
  border-radius: 8px;
  overflow: hidden;
  background: #f8f9fa;
  display: flex;
  align-items: center;
  justify-content: center;
}

.cover-image {
  width: 100%;
  height: 100%;
  object-fit: cover;
  transition: transform 0.3s ease;
}

.cover-image:hover {
  transform: scale(1.05);
}

.cover-placeholder {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  color: #c0c4cc;
  font-size: 16px;
  width: 100%;
  height: 100%;
}

.cover-placeholder i {
  font-size: 60px;
  margin-bottom: 10px;
}

.form-container {
  flex: 1;
}

.movie-form {
  width: 100%;
}

/* 表单布局 */
.form-row {
  display: flex;
  gap: 20px;
  margin-bottom: 20px;
}

.form-row-single {
  margin-bottom: 20px;
}

.form-item {
  flex: 1;
  margin-bottom: 0;
}

.full-width-item {
  width: 100%;
}

.form-input, .form-select {
  width: 100%;
}

.form-input-full {
  width: 100%;
}

.form-textarea {
  width: 100%;
}

/* 按钮组 */
.main-button-group {
  display: flex;
  gap: 15px;
  margin-top: 30px;
  padding-top: 20px;
  border-top: 1px solid #ebeef5;
}

.main-button {
  flex: 1;
  padding: 12px 0;
  font-size: 16px;
  transition: all 0.3s ease;
}

.main-button:hover {
  transform: translateY(-2px);
  box-shadow: 0 4px 12px rgba(0,0,0,0.15);
}

/* 视频区域 */
.video-section {
  background: #fff;
  border-radius: 8px;
  padding: 30px;
  box-shadow: 0 2px 12px 0 rgba(0,0,0,0.1);
}

.section-header {
  margin-bottom: 30px;
}

.section-title {
  color: #303133;
  font-size: 20px;
  font-weight: 500;
  display: flex;
  align-items: center;
  gap: 10px;
  margin-bottom: 15px;
}

.status-alert {
  margin-bottom: 20px;
}

/* 视频列表 */
.video-list-container {
  margin-bottom: 30px;
}

.list-header {
  margin-bottom: 15px;
}

.list-title {
  color: #409eff;
  font-size: 18px;
  font-weight: 500;
  display: flex;
  align-items: center;
  gap: 8px;
}

.video-table {
  margin-top: 10px;
  transition: all 0.3s ease;
}

.video-table >>> .el-table__body tr:hover > td {
  background-color: #f5f7fa;
}

.episode-title {
  color: #606266;
  cursor: default;
  font-weight: 500;
}

.video-link {
  color: #409eff;
  text-decoration: none;
  display: flex;
  align-items: center;
  gap: 5px;
  transition: all 0.3s ease;
}

.video-link:hover {
  color: #66b1ff;
  text-decoration: underline;
  transform: translateX(3px);
}

.action-btn {
  padding: 7px 15px;
  font-size: 12px;
  transition: all 0.2s ease;
}

.action-btn:hover {
  transform: translateY(-1px);
}

.empty-video {
  margin-bottom: 30px;
}

.empty-alert {
  background-color: #f4f4f5;
  border-color: #e9e9eb;
  transition: all 0.3s ease;
}

.empty-alert:hover {
  box-shadow: 0 2px 8px rgba(0,0,0,0.1);
}

/* 视频集数表单 */
.episode-form-container {
  background: #f8f9fa;
  border-radius: 8px;
  padding: 20px;
  border: 1px solid #ebeef5;
  transition: all 0.3s ease;
}

.episode-form-container:hover {
  box-shadow: 0 2px 8px rgba(0,0,0,0.08);
}

.form-header {
  margin-bottom: 20px;
}

.form-title {
  color: #303133;
  font-size: 18px;
  font-weight: 500;
  display: flex;
  align-items: center;
  gap: 8px;
  margin: 0;
}

.episode-form-row {
  margin-bottom: 20px;
}

.episode-form-item {
  margin-bottom: 0;
}

.episode-input {
  width: 100%;
  transition: all 0.3s ease;
}

.episode-input:hover {
  border-color: #409eff;
}

.episode-input-small {
  width: 200px;
  transition: all 0.3s ease;
}

.episode-input-small:hover {
  border-color: #409eff;
}

.episode-button-group {
  display: flex;
  gap: 15px;
  margin-top: 20px;
  padding-top: 20px;
  border-top: 1px solid #dcdfe6;
}

.episode-action-btn {
  flex: 1;
  padding: 10px 0;
  transition: all 0.3s ease;
}

.episode-action-btn:hover {
  transform: translateY(-2px);
  box-shadow: 0 4px 12px rgba(0,0,0,0.1);
}

/* 对话框样式 */
.image-preview-dialog >>> .el-dialog {
  border-radius: 8px;
  overflow: hidden;
  box-shadow: 0 4px 20px rgba(0,0,0,0.15);
}

.preview-content {
  text-align: center;
  padding: 20px;
}

.preview-image {
  max-width: 100%;
  max-height: 400px;
  border-radius: 8px;
  box-shadow: 0 4px 12px rgba(0,0,0,0.1);
  transition: transform 0.3s ease;
}

.preview-image:hover {
  transform: scale(1.02);
}

.dialog-footer {
  display: flex;
  justify-content: center;
}

.dialog-btn {
  width: 120px;
  padding: 10px 0;
  transition: all 0.3s ease;
}

.dialog-btn:hover {
  transform: translateY(-2px);
  box-shadow: 0 4px 12px rgba(0,0,0,0.1);
}

/* 动画效果 */
@keyframes fadeIn {
  from {
    opacity: 0;
    transform: translateY(20px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}

.form-section, .video-section {
  animation: fadeIn 0.5s ease-out;
}

/* 响应式调整 */
@media (max-width: 992px) {
  .form-content {
    flex-direction: column;
  }

  .cover-container {
    width: 100%;
    height: 350px;
  }

  .form-row {
    flex-direction: column;
  }

  .main-button-group {
    flex-direction: column;
  }

  .episode-button-group {
    flex-direction: column;
  }
}

@media (max-width: 768px) {
  .app-container {
    padding: 10px;
  }

  .form-section,
  .video-section {
    padding: 20px;
  }

  .cover-container {
    height: 300px;
  }

  .page-title {
    font-size: 20px;
  }
}
</style>
