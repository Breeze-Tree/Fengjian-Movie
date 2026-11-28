<template>
  <div class="app-container data-dashboard">
    <!-- 页面标题 -->
    <div class="page-header">
      <h2>课程数据分析看板</h2>
      <p class="sub-title">实时数据监控与分析</p>
    </div>

    <!-- 顶部概览卡片 -->
    <el-row :gutter="20" class="overview-cards">
      <el-col :span="6">
        <el-card class="stat-card" shadow="hover">
          <div class="stat-content">
            <div class="stat-icon movie-icon">
              <i class="el-icon-film"></i>
            </div>
            <div class="stat-info">
              <div class="stat-value">{{ movienum }}</div>
              <div class="stat-label">课程总数</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stat-card" shadow="hover">
          <div class="stat-content">
            <div class="stat-icon user-icon">
              <i class="el-icon-user"></i>
            </div>
            <div class="stat-info">
              <div class="stat-value">{{ usernum || 0 }}</div>
              <div class="stat-label">用户注册总数</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stat-card" shadow="hover">
          <div class="stat-content">
            <div class="stat-icon collect-icon">
              <i class="el-icon-star-on"></i>
            </div>
            <div class="stat-info">
              <div class="stat-value">{{ totalCollects}}</div>
              <div class="stat-label">总收藏数</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stat-card" shadow="hover">
          <div class="stat-content">
            <div class="stat-icon click-icon">
              <i class="el-icon-view"></i>
            </div>
            <div class="stat-info">
              <div class="stat-value">{{ totalClicks }}</div>
              <div class="stat-label">总点击量</div>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <!-- 图表区域 -->
    <el-row :gutter="20" style="margin-top: 20px;">
      <!-- 近三个月用户注册趋势 -->
      <el-col :span="24">
        <el-card class="chart-card" shadow="never">
          <div slot="header" class="clearfix">
            <span style="font-weight: bold; font-size: 16px;">近三个月用户注册趋势</span>
            <el-button
              style="float: right; padding: 3px 0"
              type="text"
              @click="refreshData"
              icon="el-icon-refresh"
              :loading="refreshLoading"
            >
              刷新
            </el-button>
          </div>
          <div id="registerChart" style="height: 300px; width: 100%;"></div>
        </el-card>
      </el-col>

      <!-- 各电影分类收藏分布 - 移到右上角 -->
      <el-col :span="12">
        <el-card class="chart-card" shadow="never" style="margin-top: 20px;">
          <div slot="header" class="clearfix">
            <span style="font-weight: bold; font-size: 16px;">各课程分类收藏分布</span>
          </div>
          <div id="collectStatChart" style="height: 300px; width: 100%;"></div>
        </el-card>
      </el-col>
<!--      </el-row>-->

    <!-- 课程分类点击分布 -->
<!--    <el-row :gutter="20" style="margin-top: 20px;">-->
      <el-col :span="12">
        <el-card class="chart-card" shadow="never" style="margin-top: 20px;">
          <div slot="header" class="clearfix">
            <span style="font-weight: bold; font-size: 16px;">课程分类点击分布（南丁格尔玫瑰图）</span>
            <el-button
              style="float: right; padding: 3px 0; margin-left: 10px;"
              type="text"
              @click="debugCategoryChart"
              icon="el-icon-s-operation"
            >
              调试
            </el-button>
          </div>
          <div id="categoryChart" style=" width: 100%;height: 297px;"></div>
        </el-card>
      </el-col>
    </el-row>

    <!-- 电影点击量对比图表 - 简化版本 -->
    <el-row :gutter="40" style="margin-top: 20px;">
      <el-col :span="24">
        <el-card class="chart-card" shadow="never" style="margin-top: 10px;">
          <div slot="header" class="clearfix">
            <span>课程点击量对比 (Top5 vs Bottom5)</span>
          </div>
          <!-- 关键：必须有固定高度 -->
          <div id="clickCompareChart" style="width: 100%; height: 360px;"></div>
        </el-card>
      </el-col>
    </el-row>






    <!-- 数据分析与建议 -->
    <div class="analysis">
      <el-card class="analysis-card" shadow="never" style="margin-top: 20px;margin-right:0px">
        <div slot="header" class="clearfix">
          <span style="font-weight: bold; font-size: 16px;">数据分析与运营建议</span>
        </div>
        <div class="analysis-content">
          <el-collapse v-model="activeAnalysis">
            <el-collapse-item title="课程点击量分析" name="1">
              <el-row :gutter="20">  <!-- gutter 是间距 -->

                <el-col :span="12">
              <div class="analysis-item">
                <h4>热门课程表现</h4>
                <p>Top5课程贡献了<span class="i">{{ analysisData.top5Percent || 0 }}%</span>的总点击量，其中《<span class="i">{{ analysisData.topMovie || '暂无数据' }}</span>》表现最佳。</p>
                <p><strong>建议：</strong>重点推广这些热门课程，增加相关推荐和专题内容。</p>
              </div>
                </el-col>

                <el-col :span="12">
              <div class="analysis-item">
                <h4>冷门课程机会</h4>
                <p>Bottom5课程点击量仅占<span class="i">{{ analysisData.bottom5Percent || 0 }}%</span>，可能存在优化空间。</p>
                <p><strong>建议：</strong>优化冷门课程的封面、标题和简介，提高曝光度。</p>
              </div>
                </el-col>

              </el-row>
            </el-collapse-item>

            <el-collapse-item title="收藏行为分析" name="2">
              <el-row :gutter="20">  <!-- gutter 是间距 -->

                <el-col :span="12">
              <div class="analysis-item">
                <h4>收藏偏好</h4>
                <p>收藏量最高的课程类型是<span class="i">{{ analysisData.topCollectType || '暂无数据' }}</span>，占比<span class="i">{{ analysisData.collectTypePercent || 0 }}</span>%。</p>
                <p><strong>建议：</strong>增加该类型课程的引进和推荐权重。</p>
              </div>
                </el-col>

                <el-col :span="12">
              <div class="analysis-item">
                <h4>收藏转化</h4>
                <p>平均收藏转化率为<span class="i">{{ analysisData.collectRate || 0 }}%</span>。</p>
                <p><strong>建议：</strong>优化课程详情页，增加收藏引导，提高转化率。</p>
              </div>
                </el-col>

              </el-row>
            </el-collapse-item>

            <el-collapse-item title="分类点击分析" name="3">
              <el-row :gutter="20">  <!-- gutter 是间距 -->

                <el-col :span="12">
              <div class="analysis-item">
                <h4>分类表现</h4>
                <p><span class="i">{{ analysisData.topCategory || '暂无数据' }}</span>分类点击量最高，<span class="i">{{ analysisData.bottomCategory || '暂无数据' }}</span>分类点击量最低。</p>
                <p><strong>建议：</strong>增加热门分类的内容生产，对冷门分类进行内容优化。</p>
              </div>
              </el-col>

              <el-col :span="12">
              <div class="analysis-item">
                <h4>增长潜力</h4>
                <p>近三个月<span class="i">{{ analysisData.registerTrend || '稳定' }}</span>，新增用户<span class="i">{{ analysisData.newUsers || 0 }}</span>人。</p>
                <p><strong>建议：</strong>根据用户增长趋势调整运营策略，提高用户留存率。</p>
              </div>
              </el-col>

              </el-row>
            </el-collapse-item>

            <el-collapse-item title="课程增加建议" name="4">
              <el-col :span="12">
              <div class="analysis-item">
                <h4>内容方向建议</h4>
                <ul>
                  <li>针对热门课程制作深度解析课程、老师访谈等</li>
                  <li>针对高点击分类制作系统化的类型课程</li>
                  <li>为新用户制作入门指南和专门针对课程</li>
                  <li>根据用户收藏偏好制作专题系列课程</li>
                  <li>结合注册趋势，在用户增长期推出限时优惠课程</li>
                </ul>
              </div>
                </el-col>
            </el-collapse-item>
          </el-collapse>
        </div>
      </el-card>
    </div>
  </div>
</template>

<script>
import * as echarts from 'echarts'
import classfApi from '@/api/movie_classf'
import collectApi from '@/api/collect'
import userApi from '@/api/movie_user'
import movieApi from '@/api/movie_info'

export default {
  data() {
    return {
      movienum: 0,
      usernum: 0,
      refreshLoading: false,
      collectStatData: [],  // 新增：存储分类收藏统计
      collectStatChart: null,

      clickTotal:0,//总点击数
      // 新增：用于存储所有电影数据
      allMovies: [],
      // 添加收藏相关数据
      collectDataList: [],  // 存储所有收藏数据
      collectCount: 0,      // 总收藏数
      listLoading: false,
      list: {}, //每页数据list集合
      total: 0,   //总记录数
      page: 1,    //当前页
      limit: 5,   //每页记录数
      movieid: -1,
      isGray: true, // 控制图片是否为灰度
      png: true ,// 控制图片是否显示png样式
      show1: false,
      show2: false,
      show3: false,
      netdisk1: false,
      netdisk2: false,
      collectList: {
        id: null,
        mid:0,
        uid: 0

      },
      movieList: [],  //查询n条电影列表
      movieClassfList: [],  //分类集合
      fmovieInfo: {
        id: 0,
        movieImg: '',
        movieName: "",
        movieRegion: "",
        movieDescription: "",
        delted: 1,
        movieType: null,
        click_num: 0,
      },
      loginInfo: {
        id: "",
        username: '',
        email: '',
        nickname: '',
        role:""
      },
      searchObj: {

      },
      clickLoading: false,
      currentClickNum: 0,
      user: {
        username: "",
        role: "",
        password: "",
        nickname: "",
        email: "",
        deleted: 0,
        poem:"",
        image: "",
        avater: ""  //头像
      },



      activeAnalysis: ['1', '2', '3', '4'],
      overviewData: {
      movieCount: 0,
        userCount: 0,
        collectCount: 0,
        totalClickCount: 0
      },
      analysisData: {
        topMovie: '',
        top5Percent: 0,
        bottom5Percent: 0,
        topCollectType: '',
        collectTypePercent: 0,
        collectRate: 0,
        topCategory: '',
        bottomCategory: '',
        registerTrend: '',
        newUsers: 0
      },
      registerData: {
        months: [],
        counts: []
      },
      collectData: [],
      clickTop5: [],
      clickBottom5: [],
      categoryData: [],
      registerChart: null,
      collectChart: null,
      clickCompareChart: null,
      categoryChart: null,

    }
  },
  mounted() {
    console.log('mounted 钩子执行');

    // 确保容器存在
    this.$nextTick(() => {
      // 1. 先测试API结构
      this.testDataStructure().then(() => {
        // 2. 获取数据
        this.fetchAllMovieInfo();
        this.fetchRegisterTrend();
        this.fetchCollectStatByType();

        // 3. 延迟获取分类点击数据，确保其他数据已获取
        setTimeout(() => {
          this.fetchCategoryClickData();
        }, 1000);

        this.fetchClickCompareData();

          this.calculateAnalysisData();  // 这个应该在 fetchClickCompareData 完成后调用

      });
    });

    // 监听窗口大小变化
    window.addEventListener('resize', this.resizeCharts);
  },

// 添加 resizeCharts 方法
  resizeCharts() {
    if (this.categoryChart) {
      this.categoryChart.resize()
    }
    if (this.registerChart) {
      this.registerChart.resize()
    }
    if (this.collectStatChart) {
      this.collectStatChart.resize()
    }
    if (this.clickCompareChart) {
      this.clickCompareChart.resize()
    }
  },

// 清理图表实例
  beforeDestroy() {
    if (this.categoryChart) {
      this.categoryChart.dispose()
      this.categoryChart = null
    }
    if (this.registerChart) {
      this.registerChart.dispose()
      this.registerChart = null
    }
    if (this.collectStatChart) {
      this.collectStatChart.dispose()
      this.collectStatChart = null
    }
    if (this.clickCompareChart) {
      this.clickCompareChart.dispose()
      this.clickCompareChart = null
    }
    window.removeEventListener('resize', this.resizeCharts)

  },
created () {

  this.init()

  console.log('created 钩子执行')

  // this.showInfo()
  // this.initClassf()
  // this.getNmovie()

  const queryString = window.location.search
  const urlParams = new URLSearchParams(queryString)
  const idParam = urlParams.get('str')

  if (!idParam) {
    window.location.href = "http://localhost:3000"
  } else {
    // this.getUserById(idParam)
    this.getAllMovieCount()
  }
  console.log(idParam)
  this.testDataStructure()
  // this.calculateTopMovieAnalysis();

 },
computed: {
  totalClicks() {
    if (!this.movieList || this.movieList.length === 0) {
      return 0
    }

    let total = 0
    for (let i = 0; i < this.movieList.length; i++) {
      const movie = this.movieList[i]

      // 检查各种可能的字段名
      const clickNum = movie.click_num || movie.clicknum || movie.clickNum || movie.clickNum_ || movie.click_num_

      if (clickNum !== undefined && clickNum !== null) {
        total += Number(clickNum) || 0
      }
    }
    console.log('计算总点击量:', total)
    return total
  },

  // 计算总收藏数
  totalCollects() {
    console.log('计算总收藏数，当前数据长度:', this.collectDataList.length)
    return this.collectDataList.length
  }
},
  methods: {
    init(){

      this.getAllMovieCount()
      this.getAllUserCount()
      this.fetchAllCollectInfo()
      this.fetchRegisterTrend()

      // this.fetchCategoryClickData();
      // 延迟调用收藏统计，避免同时请求过多
      setTimeout(() => {
        this.fetchCollectStatByType()
      }, 500)
      // 延迟调用，确保DOM已加载
      // setTimeout(() => {
      //   this.fetchClickCompareData();
      // }, 1000);
    },


// 注册趋势数据分析方法
    analyzeRegisterTrend() {
      console.log('=== 开始注册趋势数据分析 ===')

      if (!this.registerData || !this.registerData.months || this.registerData.months.length === 0) {
        console.warn('⚠️ 没有注册趋势数据，跳过分析')
        return
      }

      const months = this.registerData.months
      const counts = this.registerData.counts

      console.log('分析数据:', { months, counts })

      // 1. 计算总注册用户数
      const totalUsers = counts.reduce((sum, count) => sum + (count || 0), 0)
      this.analysisData.totalUsers = totalUsers

      // 2. 计算月度平均值
      const avgUsers = months.length > 0 ? Math.round(totalUsers / months.length) : 0
      this.analysisData.avgMonthlyUsers = avgUsers

      // 3. 识别最高和最低注册月份
      let maxCount = 0
      let maxMonth = ''
      let minCount = counts.length > 0 ? counts[0] : 0
      let minMonth = ''

      counts.forEach((count, index) => {
        if (count > maxCount) {
          maxCount = count
          maxMonth = months[index] || `第${index + 1}月`
        }
        if (count < minCount) {
          minCount = count
          minMonth = months[index] || `第${index + 1}月`
        }
      })

      this.analysisData.maxRegisterMonth = maxMonth
      this.analysisData.maxRegisterCount = maxCount
      this.analysisData.minRegisterMonth = minMonth
      this.analysisData.minRegisterCount = minCount

      // 4. 计算增长率趋势
      if (counts.length >= 2) {
        const growthRates = []
        for (let i = 1; i < counts.length; i++) {
          const previous = counts[i - 1] || 1
          const current = counts[i] || 0
          const growthRate = previous > 0 ? ((current - previous) / previous * 100).toFixed(2) : 0
          growthRates.push(growthRate)
        }

        this.analysisData.growthRates = growthRates

        // 判断整体趋势
        const firstMonthCount = counts[0] || 0
        const lastMonthCount = counts[counts.length - 1] || 0

        if (lastMonthCount > firstMonthCount) {
          this.analysisData.registerTrend = '上升'
          this.analysisData.trendStrength = '强势'
        } else if (lastMonthCount < firstMonthCount) {
          this.analysisData.registerTrend = '下降'
          this.analysisData.trendStrength = '注意'
        } else {
          this.analysisData.registerTrend = '稳定'
          this.analysisData.trendStrength = '正常'
        }

        // 计算平均增长率
        if (growthRates.length > 0) {
          const totalGrowth = growthRates.reduce((sum, rate) => sum + parseFloat(rate), 0)
          this.analysisData.avgGrowthRate = (totalGrowth / growthRates.length).toFixed(2)
        }
      } else {
        this.analysisData.registerTrend = '数据不足'
        this.analysisData.trendStrength = '未知'
      }

      // 5. 识别季节性模式
      this.identifySeasonalPattern(months, counts)

      // 6. 计算预测
      this.predictNextMonthGrowth()

      // 7. 更新分析建议
      this.updateRegisterTrendAdvice()

      console.log('注册趋势分析完成:', this.analysisData)
      this.$message.success('注册趋势分析已更新')
    },

// 识别季节性模式
    identifySeasonalPattern(months, counts) {
      console.log('=== 识别季节性模式 ===')

      if (months.length < 3) {
        console.log('数据量不足，无法识别季节性模式')
        this.analysisData.seasonalPattern = '数据量不足'
        return
      }

      // 简单的模式识别
      const patterns = []
      const currentDate = new Date()
      const currentYear = currentDate.getFullYear()

      // 检查是否是年末/年初的高峰期
      const winterMonths = ['12月', '1月', '2月']
      const summerMonths = ['6月', '7月', '8月']

      let winterTotal = 0
      let summerTotal = 0
      let otherTotal = 0

      months.forEach((month, index) => {
        if (winterMonths.some(wm => month.includes(wm))) {
          winterTotal += counts[index] || 0
        } else if (summerMonths.some(sm => month.includes(sm))) {
          summerTotal += counts[index] || 0
        } else {
          otherTotal += counts[index] || 0
        }
      })

      if (winterTotal > summerTotal && winterTotal > otherTotal) {
        this.analysisData.seasonalPattern = '冬季高峰'
        this.analysisData.seasonalReason = '通常在年末年初有较高注册量'
      } else if (summerTotal > winterTotal && summerTotal > otherTotal) {
        this.analysisData.seasonalPattern = '夏季高峰'
        this.analysisData.seasonalReason = '暑期可能有更多用户注册'
      } else {
        this.analysisData.seasonalPattern = '无明显季节性'
        this.analysisData.seasonalReason = '注册量分布相对均匀'
      }

      console.log('季节性模式识别:', this.analysisData.seasonalPattern)
    },

// 预测下月增长
    predictNextMonthGrowth() {
      console.log('=== 预测下月增长 ===')

      if (!this.registerData.counts || this.registerData.counts.length < 2) {
        console.log('数据不足，无法预测')
        this.analysisData.nextMonthPrediction = '数据不足'
        this.analysisData.predictionConfidence = '低'
        return
      }

      const counts = this.registerData.counts
      const lastThree = counts.slice(-3)

      // 简单移动平均预测
      const lastValue = counts[counts.length - 1] || 0
      const secondLastValue = counts[counts.length - 2] || 0

      let predictedGrowth
      let confidence

      if (lastThree.length === 3) {
        const avgOfLastThree = Math.round((lastThree[0] + lastThree[1] + lastThree[2]) / 3)
        predictedGrowth = Math.round(avgOfLastThree * 1.1) // 乐观预测，增长10%
        confidence = '中'
      } else {
        predictedGrowth = Math.round(lastValue * 1.05) // 保守预测，增长5%
        confidence = '低'
      }

      this.analysisData.nextMonthPrediction = predictedGrowth
      this.analysisData.predictionConfidence = confidence

      console.log('预测结果:', {
        predictedGrowth,
        confidence,
        lastMonthActual: lastValue
      })
    },

// 更新注册趋势建议
    updateRegisterTrendAdvice() {
      console.log('=== 更新注册趋势建议 ===')

      const trend = this.analysisData.registerTrend
      const strength = this.analysisData.trendStrength
      const totalUsers = this.analysisData.totalUsers || 0
      const avgGrowth = parseFloat(this.analysisData.avgGrowthRate) || 0

      let advice = []
      let priority = '中'

      // 基于趋势的分析建议
      if (trend === '上升' && strength === '强势') {
        advice.push('注册趋势良好，继续保持当前策略')
        advice.push('考虑增加服务器资源，为更多用户做准备')
        advice.push('可推出会员计划，将新用户转化为付费用户')
        priority = '高'
      } else if (trend === '上升') {
        advice.push('注册量在缓慢增长，需优化获客渠道')
        advice.push('检查用户来源，重点投资高ROI渠道')
        priority = '中'
      } else if (trend === '下降') {
        advice.push('注册量下降，需立即采取措施')
        advice.push('检查网站/APP性能，确保注册流程顺畅')
        advice.push('考虑开展促销活动吸引新用户')
        priority = '紧急'
      } else if (trend === '稳定') {
        advice.push('注册量稳定，可尝试拓展新用户群体')
        advice.push('优化现有功能，提高用户留存率')
        priority = '低'
      }

      // 基于用户基数的建议
      if (totalUsers < 100) {
        advice.push('用户基数较小，重点放在拉新')
      } else if (totalUsers < 1000) {
        advice.push('有一定用户基础，可开始培养核心用户')
      } else {
        advice.push('用户基数较大，重点优化用户生命周期价值')
      }

      // 基于增长率的建议
      if (avgGrowth > 20) {
        advice.push('增长率较高，可考虑快速扩张')
      } else if (avgGrowth > 0) {
        advice.push('保持稳定增长，注意控制成本')
      } else if (avgGrowth < 0) {
        advice.push('负增长，需立即调整策略')
      }

      this.analysisData.registerAdvice = advice
      this.analysisData.registerAdvicePriority = priority

      console.log('注册建议已更新:', { advice, priority })
    },



    // 计算并更新分析数据
    calculateAnalysisData() {
      console.log('=== 开始计算分析数据 ===');

      // 1. 计算分类点击分析
      this.calculateCategoryClickAnalysis();

      // 2. 计算Top5电影分析
      this.calculateTopMovieAnalysis();

      // 3. 计算收藏行为分析
      this.calculateCollectAnalysis();

      // 4. 计算注册趋势分析
      this.calculateRegisterTrendAnalysis();

      console.log('分析数据更新完成:', this.analysisData);
    },

    // 计算分类点击分析
    calculateCategoryClickAnalysis() {
      if (!this.categoryData || this.categoryData.length === 0) {
        console.log('没有分类点击数据，使用默认值');
        this.analysisData.topCategory = '暂无数据';
        this.analysisData.bottomCategory = '暂无数据';
        return;
      }

      // 找到点击量最高和最低的分类
      const sortedData = [...this.categoryData].sort((a, b) => b.value - a.value);

      if (sortedData.length > 0) {
        // 最高点击分类
        const topItem = sortedData[0];
        this.analysisData.topCategory = topItem.name;

        // 最低点击分类
        const bottomItem = sortedData[sortedData.length - 1];
        this.analysisData.bottomCategory = bottomItem.name;

        // 计算前3个分类占总点击量的百分比
        const totalClicks = this.categoryData.reduce((sum, item) => sum + item.value, 0);
        const top3Clicks = sortedData.slice(0, 3).reduce((sum, item) => sum + item.value, 0);

        if (totalClicks > 0) {
          this.analysisData.top3CategoryPercent = Math.round((top3Clicks / totalClicks) * 100);
        }
      }

      console.log('分类点击分析结果:', {
        topCategory: this.analysisData.topCategory,
        bottomCategory: this.analysisData.bottomCategory
      });
    },

    calculateTopMovieAnalysis() {
      console.log('=== 开始计算Top5电影分析 ===');
      console.log('clickTop5 原始:', this.clickTop5);
      console.log('clickBottom5 原始:', this.clickBottom5);
      console.log('totalClicks:', this.totalClicks);

      // 处理 Vue 响应式数据
      let clickTop5 = [];
      let clickBottom5 = [];

      try {
        // 深拷贝响应式数据
        if (this.clickTop5 && this.clickTop5.length > 0) {
          clickTop5 = JSON.parse(JSON.stringify(this.clickTop5));
        }
        if (this.clickBottom5 && this.clickBottom5.length > 0) {
          clickBottom5 = JSON.parse(JSON.stringify(this.clickBottom5));
        }
      } catch (error) {
        console.error('深拷贝数据失败:', error);
        // 如果深拷贝失败，尝试浅拷贝
        clickTop5 = [...(this.clickTop5 || [])];
        clickBottom5 = [...(this.clickBottom5 || [])];
      }

      console.log('处理后的 clickTop5:', clickTop5);
      console.log('处理后的 clickBottom5:', clickBottom5);
      console.log('处理后的 clickTop5 长度:', clickTop5.length);
      console.log('处理后的 clickBottom5 长度:', clickBottom5.length);

      // 检查是否有数据
      if (!clickTop5 || clickTop5.length === 0) {
        console.log('没有Top5数据，使用默认值');
        this.analysisData.topMovie = '暂无数据';
        this.analysisData.top5Percent = 0;
        this.analysisData.bottom5Percent = 0;
        return;
      }

      // 找出点击量最高的电影
      if (clickTop5.length > 0) {
        const topMovie = clickTop5[0];
        console.log('找到Top电影:', topMovie);
        this.analysisData.topMovie = topMovie.movieName || '未命名电影';
      }

      // 计算总点击量（如果还没计算）
      let totalClicks = this.totalClicks || 0;
      if (totalClicks === 0 && this.allMovies && this.allMovies.length > 0) {
        console.log('重新计算总点击量');
        totalClicks = this.allMovies.reduce((sum, movie) =>
          sum + (Number(movie.click_num) || 0), 0);
        this.totalClicks = totalClicks;
      }

      if (totalClicks === 0) {
        totalClicks = 1; // 避免除以0
      }

      console.log('计算使用的总点击量:', totalClicks);

      // 计算Top5和Bottom5的点击量总和
      let top5Clicks = 0;
      if (clickTop5.length > 0) {
        clickTop5.forEach((movie, index) => {
          const clicks = Number(movie.click_num) || 0;
          top5Clicks += clicks;
          console.log(`Top5第${index + 1}部: ${movie.movieName} - ${clicks} 点击`);
        });
      }

      let bottom5Clicks = 0;
      if (clickBottom5.length > 0) {
        clickBottom5.forEach((movie, index) => {
          const clicks = Number(movie.click_num) || 0;
          bottom5Clicks += clicks;
          console.log(`Bottom5第${index + 1}部: ${movie.movieName} - ${clicks} 点击`);
        });
      }

      console.log('Top5总点击量:', top5Clicks);
      console.log('Bottom5总点击量:', bottom5Clicks);

      // 计算百分比
      this.analysisData.top5Percent = Math.round((top5Clicks / totalClicks) * 100);
      this.analysisData.bottom5Percent = Math.round((bottom5Clicks / totalClicks) * 100);

      // 确保百分比不会超过100%
      this.analysisData.top5Percent = Math.min(this.analysisData.top5Percent, 100);
      this.analysisData.bottom5Percent = Math.min(this.analysisData.bottom5Percent, 100);

      console.log('Top5电影分析结果:', {
        topMovie: this.analysisData.topMovie,
        top5Percent: this.analysisData.top5Percent + '%',
        bottom5Percent: this.analysisData.bottom5Percent + '%',
        top5Clicks: top5Clicks,
        bottom5Clicks: bottom5Clicks,
        totalClicks: totalClicks
      });

      // 强制更新视图
      this.$forceUpdate();
    },

    // 计算收藏行为分析
    calculateCollectAnalysis() {
      if (!this.collectStatData || this.collectStatData.length === 0) {
        console.log('没有收藏数据，使用默认值');
        this.analysisData.topCollectType = '暂无数据';
        this.analysisData.collectTypePercent = 0;
        this.analysisData.collectRate = 0;
        return;
      }

      // 找到收藏量最高的分类
      const sortedCollect = [...this.collectStatData].sort((a, b) => b.value - a.value);

      if (sortedCollect.length > 0) {
        const topCollect = sortedCollect[0];
        this.analysisData.topCollectType = topCollect.name;

        // 计算最高收藏分类占比
        const totalCollects = this.collectStatData.reduce((sum, item) => sum + item.value, 0);
        if (totalCollects > 0) {
          this.analysisData.collectTypePercent = Math.round((topCollect.value / totalCollects) * 100);
        }
      }

      // 计算收藏转化率（总收藏数/总点击量）
      const totalCollects = this.totalCollects || 0;
      const totalClicks = this.totalClicks || 1;
      this.analysisData.collectRate = ((totalCollects / totalClicks) * 100).toFixed(2);

      console.log('收藏分析结果:', {
        topCollectType: this.analysisData.topCollectType,
        collectTypePercent: this.analysisData.collectTypePercent,
        collectRate: this.analysisData.collectRate
      });
    },

    // 计算注册趋势分析
    calculateRegisterTrendAnalysis() {
      if (!this.registerData || !this.registerData.counts || this.registerData.counts.length === 0) {
        console.log('没有注册数据，使用默认值');
        this.analysisData.registerTrend = '暂无数据';
        this.analysisData.newUsers = 0;
        return;
      }

      const counts = this.registerData.counts;

      // 计算新增用户总数
      this.analysisData.newUsers = counts.reduce((sum, count) => sum + count, 0);

      // 判断趋势
      if (counts.length >= 2) {
        const lastMonth = counts[counts.length - 1];
        const firstMonth = counts[0];

        if (lastMonth > firstMonth) {
          this.analysisData.registerTrend = '上升';
        } else if (lastMonth < firstMonth) {
          this.analysisData.registerTrend = '下降';
        } else {
          this.analysisData.registerTrend = '稳定';
        }
      } else {
        this.analysisData.registerTrend = '稳定';
      }

      console.log('注册趋势分析结果:', {
        registerTrend: this.analysisData.registerTrend,
        newUsers: this.analysisData.newUsers
      });
    },

    // 注册趋势数据分析方法
    analyzeRegisterTrend() {
      console.log('=== 开始注册趋势数据分析 ===')

      if (!this.registerData || !this.registerData.months || this.registerData.months.length === 0) {
        console.warn('⚠️ 没有注册趋势数据，跳过分析')
        return
      }

      const months = this.registerData.months
      const counts = this.registerData.counts

      console.log('分析数据:', { months, counts })

      // 1. 计算总注册用户数
      const totalUsers = counts.reduce((sum, count) => sum + (count || 0), 0)
      this.analysisData.totalUsers = totalUsers

      // 2. 计算月度平均值
      const avgUsers = months.length > 0 ? Math.round(totalUsers / months.length) : 0
      this.analysisData.avgMonthlyUsers = avgUsers

      // 3. 识别最高和最低注册月份
      let maxCount = 0
      let maxMonth = ''
      let minCount = counts.length > 0 ? counts[0] : 0
      let minMonth = ''

      counts.forEach((count, index) => {
        if (count > maxCount) {
          maxCount = count
          maxMonth = months[index] || `第${index + 1}月`
        }
        if (count < minCount) {
          minCount = count
          minMonth = months[index] || `第${index + 1}月`
        }
      })

      this.analysisData.maxRegisterMonth = maxMonth
      this.analysisData.maxRegisterCount = maxCount
      this.analysisData.minRegisterMonth = minMonth
      this.analysisData.minRegisterCount = minCount

      // 4. 计算增长率趋势
      if (counts.length >= 2) {
        const growthRates = []
        for (let i = 1; i < counts.length; i++) {
          const previous = counts[i - 1] || 1
          const current = counts[i] || 0
          const growthRate = previous > 0 ? ((current - previous) / previous * 100).toFixed(2) : 0
          growthRates.push(growthRate)
        }

        this.analysisData.growthRates = growthRates

        // 判断整体趋势
        const firstMonthCount = counts[0] || 0
        const lastMonthCount = counts[counts.length - 1] || 0

        if (lastMonthCount > firstMonthCount) {
          this.analysisData.registerTrend = '上升'
          this.analysisData.trendStrength = '强势'
        } else if (lastMonthCount < firstMonthCount) {
          this.analysisData.registerTrend = '下降'
          this.analysisData.trendStrength = '注意'
        } else {
          this.analysisData.registerTrend = '稳定'
          this.analysisData.trendStrength = '正常'
        }

        // 计算平均增长率
        if (growthRates.length > 0) {
          const totalGrowth = growthRates.reduce((sum, rate) => sum + parseFloat(rate), 0)
          this.analysisData.avgGrowthRate = (totalGrowth / growthRates.length).toFixed(2)
        }
      } else {
        this.analysisData.registerTrend = '数据不足'
        this.analysisData.trendStrength = '未知'
      }

      // 5. 识别季节性模式
      this.identifySeasonalPattern(months, counts)

      // 6. 计算预测
      this.predictNextMonthGrowth()

      // 7. 更新分析建议
      this.updateRegisterTrendAdvice()

      console.log('注册趋势分析完成:', this.analysisData)
      this.$message.success('注册趋势分析已更新')
    },

// 识别季节性模式
    identifySeasonalPattern(months, counts) {
      console.log('=== 识别季节性模式 ===')

      if (months.length < 3) {
        console.log('数据量不足，无法识别季节性模式')
        this.analysisData.seasonalPattern = '数据量不足'
        return
      }

      // 简单的模式识别
      const patterns = []
      const currentDate = new Date()
      const currentYear = currentDate.getFullYear()

      // 检查是否是年末/年初的高峰期
      const winterMonths = ['12月', '1月', '2月']
      const summerMonths = ['6月', '7月', '8月']

      let winterTotal = 0
      let summerTotal = 0
      let otherTotal = 0

      months.forEach((month, index) => {
        if (winterMonths.some(wm => month.includes(wm))) {
          winterTotal += counts[index] || 0
        } else if (summerMonths.some(sm => month.includes(sm))) {
          summerTotal += counts[index] || 0
        } else {
          otherTotal += counts[index] || 0
        }
      })

      if (winterTotal > summerTotal && winterTotal > otherTotal) {
        this.analysisData.seasonalPattern = '冬季高峰'
        this.analysisData.seasonalReason = '通常在年末年初有较高注册量'
      } else if (summerTotal > winterTotal && summerTotal > otherTotal) {
        this.analysisData.seasonalPattern = '夏季高峰'
        this.analysisData.seasonalReason = '暑期可能有更多用户注册'
      } else {
        this.analysisData.seasonalPattern = '无明显季节性'
        this.analysisData.seasonalReason = '注册量分布相对均匀'
      }

      console.log('季节性模式识别:', this.analysisData.seasonalPattern)
    },

// 预测下月增长
    predictNextMonthGrowth() {
      console.log('=== 预测下月增长 ===')

      if (!this.registerData.counts || this.registerData.counts.length < 2) {
        console.log('数据不足，无法预测')
        this.analysisData.nextMonthPrediction = '数据不足'
        this.analysisData.predictionConfidence = '低'
        return
      }

      const counts = this.registerData.counts
      const lastThree = counts.slice(-3)

      // 简单移动平均预测
      const lastValue = counts[counts.length - 1] || 0
      const secondLastValue = counts[counts.length - 2] || 0

      let predictedGrowth
      let confidence

      if (lastThree.length === 3) {
        const avgOfLastThree = Math.round((lastThree[0] + lastThree[1] + lastThree[2]) / 3)
        predictedGrowth = Math.round(avgOfLastThree * 1.1) // 乐观预测，增长10%
        confidence = '中'
      } else {
        predictedGrowth = Math.round(lastValue * 1.05) // 保守预测，增长5%
        confidence = '低'
      }

      this.analysisData.nextMonthPrediction = predictedGrowth
      this.analysisData.predictionConfidence = confidence

      console.log('预测结果:', {
        predictedGrowth,
        confidence,
        lastMonthActual: lastValue
      })
    },

// 更新注册趋势建议
    updateRegisterTrendAdvice() {
      console.log('=== 更新注册趋势建议 ===')

      const trend = this.analysisData.registerTrend
      const strength = this.analysisData.trendStrength
      const totalUsers = this.analysisData.totalUsers || 0
      const avgGrowth = parseFloat(this.analysisData.avgGrowthRate) || 0

      let advice = []
      let priority = '中'

      // 基于趋势的分析建议
      if (trend === '上升' && strength === '强势') {
        advice.push('注册趋势良好，继续保持当前策略')
        advice.push('考虑增加服务器资源，为更多用户做准备')
        advice.push('可推出会员计划，将新用户转化为付费用户')
        priority = '高'
      } else if (trend === '上升') {
        advice.push('注册量在缓慢增长，需优化获客渠道')
        advice.push('检查用户来源，重点投资高ROI渠道')
        priority = '中'
      } else if (trend === '下降') {
        advice.push('注册量下降，需立即采取措施')
        advice.push('检查网站/APP性能，确保注册流程顺畅')
        advice.push('考虑开展促销活动吸引新用户')
        priority = '紧急'
      } else if (trend === '稳定') {
        advice.push('注册量稳定，可尝试拓展新用户群体')
        advice.push('优化现有功能，提高用户留存率')
        priority = '低'
      }

      // 基于用户基数的建议
      if (totalUsers < 100) {
        advice.push('用户基数较小，重点放在拉新')
      } else if (totalUsers < 1000) {
        advice.push('有一定用户基础，可开始培养核心用户')
      } else {
        advice.push('用户基数较大，重点优化用户生命周期价值')
      }

      // 基于增长率的建议
      if (avgGrowth > 20) {
        advice.push('增长率较高，可考虑快速扩张')
      } else if (avgGrowth > 0) {
        advice.push('保持稳定增长，注意控制成本')
      } else if (avgGrowth < 0) {
        advice.push('负增长，需立即调整策略')
      }

      this.analysisData.registerAdvice = advice
      this.analysisData.registerAdvicePriority = priority

      console.log('注册建议已更新:', { advice, priority })
    },

    //获取所有电影总数
    getAllMovieCount(){
      movieApi.getAllMovieCount()
        .then(response =>{
          this.movienum = response.data.movieCount
        })
    },

    //获取所有用户总数
    getAllUserCount(){
      userApi.getAllUserCount()
        .then(response =>{
          this.usernum = response.data.userCount
        })
    },
    // 查询所有电影信息
    fetchAllMovieInfo() {
      console.log('开始调用 movieApi.getAllMovieInfoList()')

      movieApi.getAllMovieInfoList()
        .then(response => {
          console.log('接口响应:', response)
          console.log('接口数据:', response.data)

          // 根据实际返回的数据结构调整
          let movieData = []

          if (response.data) {
            console.log('响应结构分析:')
            console.log('- code:', response.data.code)
            console.log('- data:', response.data.data)
            console.log('- items:', response.data.items)

            // 尝试不同的数据结构
            if (response.data.code === 20000 && response.data.data && response.data.data.items) {
              // 结构: { code: 20000, data: { items: [...] } }
              movieData = response.data.data.items
              console.log('使用结构: {code, data: {items}}')
            }
            else if (response.data.data && response.data.data.items) {
              // 结构: { data: { items: [...] } }
              movieData = response.data.data.items
              console.log('使用结构: {data: {items}}')
            }
            else if (response.data.items) {
              // 结构: { items: [...] }
              movieData = response.data.items
              console.log('使用结构: {items}')
            }
            else if (Array.isArray(response.data)) {
              // 结构: 直接返回数组
              movieData = response.data
              console.log('使用结构: 直接数组')
            }
            else if (response.data.data && Array.isArray(response.data.data)) {
              // 结构: { data: [...] }
              movieData = response.data.data
              console.log('使用结构: {data: [...]}')
            }
            else {
              console.log('未知结构，返回空数组')
              movieData = []
            }
          }

          this.movieList = movieData
          console.log('获取到的电影数量:', this.movieList.length)

          if (this.movieList.length > 0) {
            console.log('第一项电影数据:', this.movieList[0])
          }
        })
        .catch(error => {
          console.error('获取电影信息失败:', error)
          this.movieList = []
        })
    },// 测试数据结构
    // 改进测试方法
    async testDataStructure() {
      console.log('=== 测试API数据结构 ===');

      try {
        // 测试分类API
        const classfRes = await movieApi.getAllClassfList();
        console.log('分类API响应:', classfRes);

        // 提取分类数据
        let classfList = [];
        if (classfRes && classfRes.data) {
          if (Array.isArray(classfRes.data)) {
            classfList = classfRes.data;
          } else if (classfRes.data.data && Array.isArray(classfRes.data.data)) {
            classfList = classfRes.data.data;
          } else if (classfRes.data.items && Array.isArray(classfRes.data.items)) {
            classfList = classfRes.data.items;
          }
        }

        console.log('分类数据结构:');
        if (classfList.length > 0) {
          const sampleClassf = classfList[0];
          console.log('分类示例:', sampleClassf);
          console.log('分类字段:', Object.keys(sampleClassf));
          console.log('分类ID:', sampleClassf.id);
          console.log('分类名称:', sampleClassf.className || sampleClassf.class_name || sampleClassf.name);
        }

        // 测试电影API
        const movieRes = await movieApi.getAllMovieInfoList();
        console.log('电影API响应:', movieRes);

        // 提取电影数据
        let movieList = [];
        if (movieRes && movieRes.data) {
          if (Array.isArray(movieRes.data)) {
            movieList = movieRes.data;
          } else if (movieRes.data.data && Array.isArray(movieRes.data.data)) {
            movieList = movieRes.data.data;
          } else if (movieRes.data.items && Array.isArray(movieRes.data.items)) {
            movieList = movieRes.data.items;
          }
        }

        console.log('电影数据结构:');
        if (movieList.length > 0) {
          const sampleMovie = movieList[0];
          console.log('电影示例:', sampleMovie);
          console.log('电影字段:', Object.keys(sampleMovie));
          console.log('电影ID:', sampleMovie.id);
          console.log('电影名称:', sampleMovie.movieName);
          console.log('电影分类(movieType):', sampleMovie.movieType, '类型:', typeof sampleMovie.movieType);
          console.log('电影点击量(click_num):', sampleMovie.click_num, '类型:', typeof sampleMovie.click_num);
        }

        this.$message.success('API测试完成，请查看控制台');
      } catch (error) {
        console.error('API测试失败:', error);
        this.$message.error('API测试失败');
      }
    },
    // 替换现有的 renderCategoryChart 方法
    renderCategoryChart() {
      console.log('=== 开始渲染课程分类点击分布图 ===');

      const chartDom = document.getElementById('categoryChart');
      if (!chartDom) {
        console.log('图表容器不存在，等待重试...');
        setTimeout(() => {
          this.renderCategoryChart();
        }, 100);
        return;
      }

      console.log('1. 图表容器: ', chartDom);
      console.log('2. 图表容器尺寸: ', chartDom.clientWidth, 'x', chartDom.clientHeight);
      console.log('3. 当前数据: ', this.categoryData);
      console.log('4. 数据条数: ', this.categoryData ? this.categoryData.length : 0);

      if (this.categoryChart) {
        this.categoryChart.dispose();
      }

      this.categoryChart = echarts.init(chartDom);
      console.log('5. 图表实例: ', this.categoryChart);

      // 检查数据是否有效
      if (!Array.isArray(this.categoryData) || this.categoryData.length === 0) {
        console.log('6. 分类点击数据为空，显示无数据提示');

        this.categoryChart.setOption({
          title: {
            text: '暂无课程分类点击数据',
            subtext: '请确保数据库中有课程和分类数据，并且课程有分类字段',
            left: 'center',
            top: 'center',
            textStyle: {
              color: '#999',
              fontSize: 16
            },
            subtextStyle: {
              color: '#ccc',
              fontSize: 12
            }
          }
        });

        return;
      }

      console.log('7. 开始渲染图表，有效数据条数:', this.categoryData.length);

      // 南丁格尔玫瑰图配置
      const option = {
        title: {
          text: '课程分类点击分布',
          subtext: '',
          left: 'center',
          textStyle: {
            fontSize: 16,
            fontWeight: 'bold',
            color: '#333'
          },
          subtextStyle: {
            fontSize: 12,
            color: '#666'
          }
        },
        tooltip: {
          trigger: 'item',
          formatter: function(params) {
            return `${params.name}<br/>点击量: ${params.value}次<br/>占比: ${params.percent}%`;
          }
        },
        legend: {
          type: 'scroll',
          orient: 'vertical',
          right: 10,
          top: 20,
          bottom: 20,
          textStyle: {
            fontSize: 12
          },
          data: this.categoryData.map(item => item.name)
        },
        series: [
          {
            name: '点击量',
            type: 'pie',
            radius: ['20%', '55%'],
            center: ['40%', '50%'],
            roseType: 'area',
            itemStyle: {
              borderRadius: 8,
              borderColor: '#fff',
              borderWidth: 2
            },
            label: {
              show: true,
              formatter: '{b}: {c}次',
              fontSize: 12
            },
            labelLine: {
              length: 10,
              length2: 10
            },
            emphasis: {
              itemStyle: {
                shadowBlur: 10,
                shadowOffsetX: 0,
                shadowColor: 'rgba(0, 0, 0, 0.5)'
              }
            },
            data: this.categoryData.sort((a, b) => b.value - a.value)
          }
        ],
        color: [
          '#5470c6', '#91cc75', '#fac858', '#ee6666', '#73c0de',
          '#3ba272', '#fc8452', '#9a60b4', '#ea7ccc', '#60c0dd',
          '#1890ff', '#f5222d', '#fa541c', '#fa8c16', '#a0d911',
          '#13c2c2', '#722ed1', '#eb2f96', '#faad14', '#52c41a'
        ]
      };

      this.categoryChart.setOption(option);
      console.log('8. 电影分类点击分布图渲染完成');
    },
    // 改进调试方法
    debugCategoryChart() {
      console.log('=== 电影分类图表调试信息 ===');
      console.log('1. 当前 categoryData:', this.categoryData);
      console.log('2. 数据条数:', this.categoryData.length);
      console.log('3. 数据类型:', typeof this.categoryData);
      console.log('4. 是否数组:', Array.isArray(this.categoryData));

      // 手动调用API测试
      this.testDataStructure();

      // 重新获取并渲染数据
      this.fetchCategoryClickData();

      this.$message.info('已重新获取分类点击数据');
    },
    // 获取电影分类收藏统计
    async fetchCollectStatByType() {
      console.log('开始获取电影分类收藏统计')

      try {
        const response = await collectApi.getCollectStatByType()

        if (!response || !response.data) {
          throw new Error('响应数据为空')
        }

        const resData = response.data
        console.log('接口响应:', resData)

        // 安全获取items数组
        let items = []

        if (resData.data && resData.data.items && Array.isArray(resData.data.items)) {
          items = resData.data.items
        } else if (resData.items && Array.isArray(resData.items)) {
          items = resData.items
        } else if (Array.isArray(resData)) {
          items = resData
        }

        console.log('获取到的数据项:', items)

        if (items.length > 0) {
          this.collectStatData = []

          for (let i = 0; i < items.length; i++) {
            const item = items[i]
            if (item) {
              this.collectStatData.push({
                name: item.typeName || item.className || item.name || '未分类',
                value: Number(item.count) || 0
              })
            }
          }

          console.log('处理后的图表数据:', this.collectStatData)

          // 数据处理完成后
          this.calculateAnalysisData();


          setTimeout(() => {
            this.renderCollectStatChart()
          }, 100)

          this.$message.success('获取到收藏统计数据')
        } else {
          console.log('无数据，使用模拟数据')
          this.useMockCollectStatData()
        }
      } catch (error) {
        console.error('获取收藏统计失败:', error)
        this.useMockCollectStatData()
      }
    },
    renderCollectStatChart() {
      console.log('开始渲染图表，数据:', this.collectStatData)

      const chartDom = document.getElementById('collectStatChart')
      if (!chartDom) {
        console.log('图表容器不存在，等待重试...')
        setTimeout(() => {
          this.renderCollectStatChart()
        }, 100)
        return
      }

      if (this.collectStatChart) {
        this.collectStatChart.dispose()
      }

      this.collectStatChart = echarts.init(chartDom)

      // 检查数据是否有效
      if (!Array.isArray(this.collectStatData) || this.collectStatData.length === 0) {
        this.collectStatChart.setOption({
          title: {
            text: '暂无数据',
            left: 'center',
            top: 'center',
            textStyle: { color: '#999' }
          }
        })
        return
      }

      // 准备颜色方案
      const colors = [
        '#5470c6', '#91cc75', '#fac858', '#ee6666',
        '#73c0de', '#3ba272', '#fc8452', '#9a60b4',
        '#ea7ccc', '#60c0dd'
      ]

      const option = {
        title: {
          text: '各课程分类收藏分布',
          left: 'center',
          textStyle: {
            fontSize: 16,
            fontWeight: 'bold',
            color: '#333'
          }
        },
        tooltip: {
          trigger: 'item',
          formatter: '{a}<br/>{b}: {c} ({d}%)',
          backgroundColor: 'rgba(0,0,0,0.7)',
          textStyle: { color: '#fff' }
        },
        legend: {
          type: 'scroll',
          orient: 'horizontal',        // 水平排列
          bottom: 20,                  // 距离底部 20px
          left: 'center',              // 水平居中
          textStyle: {
            fontSize: 12,
            color: '#666'
          },
          itemWidth: 12,               // 图例标记宽度
          itemHeight: 12,              // 图例标记高度
          itemGap: 20                  // 图例项间距
        },
        color: colors,                 // 使用自定义颜色数组
        series: [{
          name: '收藏数量',
          type: 'pie',
          radius: ['20%', '45%'],      // 环形图：内半径 40%，外半径 70%
          center: ['50%', '45%'],      // 中心位置
          data: this.collectStatData,
          label: {
            show: true,
            formatter: '{b}\n{c} ({d}%)',  // 换行显示
            fontSize: 12,
            color: '#333',
            position: 'outside',           // 标签放在外部
          },
          labelLine: {
            show: true,
            length: 15,                   // 第一段引导线长度
            length2: 20,                  // 第二段引导线长度
            smooth: 0.2                   // 轻微弯曲
          },
          itemStyle: {
            borderRadius: 8,              // 扇形圆角
            borderColor: '#fff',          // 边框颜色
            borderWidth: 7,              // 边框宽度
            padAngle: 5,
          },
          emphasis: {                     // hover 高亮效果
            scale: true,
            scaleSize: 8,                 // hover 时放大尺寸
            itemStyle: {
              shadowBlur: 10,
              shadowOffsetX: 0,
              shadowColor: 'rgba(0, 0, 0, 0.3)'
            }
          },
        }]
      }

      this.collectStatChart.setOption(option)
      console.log('图表渲染完成')
    },
    useMockCategoryData() {
      console.log('使用模拟分类数据');
      this.categoryData = [
        { name: '动作', value: 1200 },
        { name: '喜剧', value: 900 },
        { name: '爱情', value: 700 },
        { name: '科幻', value: 600 },
        { name: '恐怖', value: 300 },
        { name: '悬疑', value: 250 },
        { name: '动画', value: 200 },
        { name: '剧情', value: 150 },
        { name: '纪录片', value: 100 },
        { name: '惊悚', value: 80 }
      ];

      this.$nextTick(() => {
        this.renderCategoryChart();
      });
    },
// 使用模拟数据
    useMockCollectStatData() {
      console.log('使用模拟分类收藏数据')
      this.collectStatData = [
        { name: '计算机网络', value: 3 },
        { name: '数据结构', value: 3 },
        { name: '其他', value: 2 },
        { name: '计算机导论', value: 1 },
        { name: 'Python', value: 1 }
      ]

      console.log('模拟数据:', this.collectStatData)

      setTimeout(() => {
        this.renderCollectStatChart()
      }, 100)
    },
// 最简单的解决方案
    fetchAllCollectInfo() {
      console.log('获取收藏数据...')

      collectApi.getAllCollectInfoList()
        .then(response => {
          console.log('接口返回:', response.data)

          // 直接使用 items
          this.collectDataList = response.data.items || []

          console.log('收藏数量:', this.collectDataList.length)
          console.log('总收藏数计算:', this.totalCollects)
        })
        .catch(error => {
          console.error('错误:', error)
          this.collectDataList = []
        })
    },
    // 获取近三个月用户注册趋势
    fetchRegisterTrend() {
      console.log('=== 开始获取注册趋势 ===')
      console.log('使用userApi调用...')
      console.log('userApi:', userApi)
      console.log('userApi.getRegisterTrend:', userApi.getRegisterTrend)

      // 检查userApi是否存在
      if (!userApi) {
        console.error('❌ userApi不存在')
        this.useMockRegisterData()
        return
      }

      if (!userApi.getRegisterTrend) {
        console.error('❌ userApi.getRegisterTrend方法不存在')
        this.useMockRegisterData()
        return
      }

      userApi.getRegisterTrend()
        .then(response => {
          console.log('✅ userApi调用成功')
          console.log('完整响应:', response)
          console.log('响应数据:', response.data)
          console.log('JSON结构:')
          console.log(JSON.stringify(response.data, null, 2))

          this.processRegisterTrendResponse(response.data)

          // 调用数据分析方法
          this.analyzeRegisterTrend()

        })
        .catch(error => {
          console.error('❌ userApi调用失败:', error)
          console.error('错误详情:', error.response)
          this.useMockRegisterData()
        })
    },
// 处理注册趋势响应
    processRegisterTrendResponse(resData) {
      console.log('处理注册趋势响应:', resData)

      if (!resData) {
        console.log('❌ 响应数据为空')
        this.useMockRegisterData()
        return
      }

      console.log('响应数据结构:')
      console.log('- code:', resData.code)
      console.log('- success:', resData.success)
      console.log('- message:', resData.message)
      console.log('- 是否有data:', !!resData.data)
      console.log('- 是否有items:', !!resData.items)
      console.log('- 是否有list:', !!resData.list)

      // 提取数据
      let trendItems = []

      if (resData.code === 20000 || resData.success === true) {
        console.log('✅ 接口返回成功状态')

        // 结构1: {code: 20000, data: {items: [...]}}
        if (resData.data && resData.data.items) {
          trendItems = resData.data.items
          console.log('✅ 使用结构: {code, data: {items}}')
        }
        // 结构2: {code: 20000, items: [...]}
        else if (resData.items) {
          trendItems = resData.items
          console.log('✅ 使用结构: {code, items}')
        }
        // 结构3: {code: 20000, data: [...]}
        else if (resData.data && Array.isArray(resData.data)) {
          trendItems = resData.data
          console.log('✅ 使用结构: {code, data}')
        }
      } else if (Array.isArray(resData)) {
        // 直接返回数组
        trendItems = resData
        console.log('✅ 使用结构: 直接数组')
      }

      console.log('提取的数据项:', trendItems)
      console.log('数据项数量:', trendItems.length)

      if (trendItems.length > 0) {
        console.log('✅ 成功获取到真实数据')

        const months = []
        const counts = []

        trendItems.forEach((item, index) => {
          console.log(`第${index + 1}条: month=${item.month}, count=${item.count}`)
          months.push(item.month || '')
          counts.push(item.count || 0)
        })

        this.registerData = {
          months: months,
          counts: counts,
          isMock: false
        }

        console.log('处理后的真实数据:', this.registerData)
        this.renderRegisterChart()
        this.$message.success('获取到真实注册趋势数据')
      } else {
        console.log('❌ 没有数据，使用模拟数据')
        this.useMockRegisterData()
      }
    },

// 使用模拟数据
    useMockRegisterData() {
      console.log('使用模拟注册数据（后端接口可能不存在）')
      const now = new Date()
      const months = []
      const counts = []

      for (let i = 2; i >= 0; i--) {
        const date = new Date(now.getFullYear(), now.getMonth() - i, 1)
        const monthStr = date.getFullYear() + '年' + (date.getMonth() + 1) + '月'
        months.push(monthStr)
        counts.push(Math.floor(Math.random() * 50) + 20)
      }

      this.registerData = {
        months: months,
        counts: counts,
        isMock: true
      }

      console.log('模拟数据:', this.registerData)
      this.renderRegisterChart()
    },

// 处理注册趋势响应
    processRegisterTrendResponse(resData) {
      console.log('处理注册趋势响应:', resData)

      if (!resData) {
        console.log('❌ 响应数据为空')
        this.useMockRegisterData()
        return
      }

      console.log('响应数据结构:')
      console.log('- code:', resData.code)
      console.log('- success:', resData.success)
      console.log('- message:', resData.message)
      console.log('- 是否有data:', !!resData.data)
      console.log('- 是否有items:', !!resData.items)
      console.log('- 是否有list:', !!resData.list)

      // 提取数据
      let trendItems = []

      if (resData.code === 20000 || resData.success === true) {
        console.log('✅ 接口返回成功状态')

        // 结构1: {code: 20000, data: {items: [...]}}
        if (resData.data && resData.data.items) {
          trendItems = resData.data.items
          console.log('✅ 使用结构: {code, data: {items}}')
        }
        // 结构2: {code: 20000, items: [...]}
        else if (resData.items) {
          trendItems = resData.items
          console.log('✅ 使用结构: {code, items}')
        }
        // 结构3: {code: 20000, data: [...]}
        else if (resData.data && Array.isArray(resData.data)) {
          trendItems = resData.data
          console.log('✅ 使用结构: {code, data}')
        }
      } else if (Array.isArray(resData)) {
        // 直接返回数组
        trendItems = resData
        console.log('✅ 使用结构: 直接数组')
      }

      console.log('提取的数据项:', trendItems)
      console.log('数据项数量:', trendItems.length)

      if (trendItems.length > 0) {
        console.log('✅ 成功获取到真实数据')

        const months = []
        const counts = []

        trendItems.forEach((item, index) => {
          console.log(`第${index + 1}条: month=${item.month}, count=${item.count}`)
          months.push(item.month || '')
          counts.push(item.count || 0)
        })

        this.registerData = {
          months: months,
          counts: counts,
          isMock: false
        }

        console.log('处理后的真实数据:', this.registerData)
        this.renderRegisterChart()
        this.$message.success('获取到真实注册趋势数据')
      } else {
        console.log('❌ 没有数据，使用模拟数据')
        this.useMockRegisterData()
      }
    },

// 使用模拟数据
    useMockRegisterData() {
      console.log('使用模拟注册数据（后端接口可能不存在）')
      const now = new Date()
      const months = []
      const counts = []

      for (let i = 2; i >= 0; i--) {
        const date = new Date(now.getFullYear(), now.getMonth() - i, 1)
        const monthStr = date.getFullYear() + '年' + (date.getMonth() + 1) + '月'
        months.push(monthStr)
        counts.push(Math.floor(Math.random() * 50) + 20)
      }

      this.registerData = {
        months: months,
        counts: counts,
        isMock: true
      }

      console.log('模拟数据:', this.registerData)
      this.renderRegisterChart()
    },

// 测试接口连通性
    testAPIConnectivity() {
      console.log('测试接口连通性...')

      // 先测试一个已知可用的接口
      this.$axios.get('/filmservice/user-info/getAllUserCount')
        .then(response => {
          console.log('✅ 用户总数接口测试成功，状态码:', response.status)
          console.log('数据:', response.data)

          // 用户总数接口正常，再测试注册趋势接口
          this.callRegisterTrendAPI()
        })
        .catch(error => {
          console.error('❌ 用户总数接口测试失败:', error)
          console.error('网络可能有问题，使用模拟数据')
          this.useMockRegisterData()
        })
    },

// 调用注册趋势接口
    callRegisterTrendAPI() {
      console.log('调用注册趋势接口...')

      this.$axios.get('/filmservice/user-info/registerTrend')
        .then(response => {
          console.log('✅ 注册趋势接口调用成功')
          console.log('状态码:', response.status)
          console.log('响应数据:', response.data)
          console.log('完整响应:', response)

          this.processRegisterTrendResponse(response.data)
        })
        .catch(error => {
          console.error('❌ 注册趋势接口调用失败:')
          console.error('错误对象:', error)

          if (error.response) {
            console.error('响应状态:', error.response.status)
            console.error('响应数据:', error.response.data)

            if (error.response.status === 404) {
              console.error('❌ 接口不存在 (404)')
              this.$message.error('注册趋势接口不存在，请检查后端')
            } else if (error.response.status === 500) {
              console.error('❌ 服务器内部错误 (500)')
              this.$message.error('服务器内部错误')
            }
          } else if (error.request) {
            console.error('❌ 没有收到响应')
            this.$message.error('网络错误，无法连接到服务器')
          } else {
            console.error('❌ 请求配置错误')
            this.$message.error('请求配置错误')
          }

          this.useMockRegisterData()
        })
        .finally(() => {
          console.log('=== 结束注册趋势接口调用 ===')
        })
    },

// 处理注册趋势响应
    processRegisterTrendResponse(resData) {
      console.log('处理注册趋势响应:', resData)

      if (!resData) {
        console.log('❌ 响应数据为空')
        this.useMockRegisterData()
        return
      }

      console.log('响应数据结构:')
      console.log('- code:', resData.code)
      console.log('- success:', resData.success)
      console.log('- message:', resData.message)
      console.log('- 是否有data:', !!resData.data)
      console.log('- 是否有items:', !!resData.items)

      // 提取数据
      let trendItems = []

      if (resData.code === 20000 || resData.success === true) {
        // 结构1: {code: 20000, data: {items: [...]}}
        if (resData.data && resData.data.items) {
          trendItems = resData.data.items
          console.log('✅ 使用结构: {code, data: {items}}')
        }
        // 结构2: {code: 20000, items: [...]}
        else if (resData.items) {
          trendItems = resData.items
          console.log('✅ 使用结构: {code, items}')
        }
        // 结构3: {code: 20000, data: [...]}
        else if (resData.data && Array.isArray(resData.data)) {
          trendItems = resData.data
          console.log('✅ 使用结构: {code, data}')
        }
      } else if (Array.isArray(resData)) {
        // 直接返回数组
        trendItems = resData
        console.log('✅ 使用结构: 直接数组')
      }

      console.log('提取的数据项:', trendItems)
      console.log('数据项数量:', trendItems.length)

      if (trendItems.length > 0) {
        const months = []
        const counts = []

        trendItems.forEach((item, index) => {
          console.log(`第${index + 1}条:`, item)
          months.push(item.month || '')
          counts.push(item.count || 0)
        })

        this.registerData = {
          months: months,
          counts: counts,
          isMock: false
        }

        console.log('处理后的数据:', this.registerData)
        this.renderRegisterChart()
        this.$message.success('获取到注册趋势数据')
      } else {
        console.log('❌ 没有数据')
        this.useMockRegisterData()
      }
    },

// 使用模拟数据（修改为不自动调用）
    useMockRegisterData() {
      console.log('使用模拟注册数据（请检查后端接口）')
      const now = new Date()
      const months = []
      const counts = []

      for (let i = 2; i >= 0; i--) {
        const date = new Date(now.getFullYear(), now.getMonth() - i, 1)
        const monthStr = date.getFullYear() + '年' + (date.getMonth() + 1) + '月'
        months.push(monthStr)
        counts.push(0)  // 全部设为0，这样可以看出是模拟数据
      }

      this.registerData = {
        months: months,
        counts: counts
      }

      console.log('模拟数据（数量全为0）:', this.registerData)
      this.renderRegisterChart()
      this.$message.warning('使用模拟数据，请检查后端接口')
    },

// 如果接口失败，使用模拟数据
    useMockRegisterData() {
      console.log('使用模拟注册数据')
      const now = new Date()
      const months = []
      const counts = []

      for (let i = 2; i >= 0; i--) {
        const date = new Date(now.getFullYear(), now.getMonth() - i, 1)
        const monthStr = date.getFullYear() + '年' + (date.getMonth() + 1) + '月'
        months.push(monthStr)
        counts.push(Math.floor(Math.random() * 50) + 20) // 随机生成20-70的数据
      }

      this.registerData = {
        months: months,
        counts: counts
      }

      this.$nextTick(() => {
        this.renderRegisterChart()
      })
    },


// 辅助方法：在对象中查找数组
    findArrayInObject(obj) {
      if (!obj) return []

      // 如果是数组直接返回
      if (Array.isArray(obj)) {
        return obj
      }

      // 如果是对象，递归查找
      if (typeof obj === 'object') {
        for (let key in obj) {
          // 如果这个值本身就是数组
          if (Array.isArray(obj[key])) {
            console.log(`✅ 找到数组字段: ${key}`)
            return obj[key]
          }

          // 如果这个值是对象，递归查找
          if (obj[key] && typeof obj[key] === 'object') {
            const result = this.findArrayInObject(obj[key])
            if (result.length > 0) {
              return result
            }
          }
        }
      }

      return []
    },

    async initData() {
      try {
        await this.fetchOverviewData()
        await this.fetchRegisterData()
        await this.fetchCollectData()
        await this.fetchClickCompareData()
        await this.fetchCategoryClickData()

        this.$nextTick(() => {
          this.initCharts()
        })
      } catch (error) {
        console.error('初始化数据失败:', error)
        this.$message.error('数据加载失败，请检查网络连接')
      }
    },

    async fetchOverviewData() {
      try {
        // 1. 获取电影总数
        const movieRes = await movieApi.getAllMovieCount()
        console.log('电影总数接口响应:', movieRes)
        this.overviewData.movieCount = movieRes.data.data.movieCount || 0

        // 2. 获取用户总数
        const userRes = await userApi.getAllUserCount()
        console.log('用户总数接口响应:', userRes)
        this.overviewData.userCount = userRes.data.data.userCount || 0

        // 3. 获取收藏总数
        const collectRes = await collectApi.getMovieCollectPageList(1, 1000, {})
        console.log('收藏数据接口响应:', collectRes)
        this.overviewData.collectCount = collectRes.data.data.total || 0

        // 4. 获取总点击量
        const moviesRes = await movieApi.getAllMovieInfoList()
        console.log('电影列表接口响应:', moviesRes)
        const movies = moviesRes.data.data.items || []
        this.overviewData.totalClickCount = movies.reduce((sum, movie) => {
          return sum + (movie.click_num || 0)
        }, 0)
      } catch (error) {
        console.error('获取概览数据失败:', error)
        this.overviewData = {
          movieCount: 0,
          userCount: 0,
          collectCount: 0,
          totalClickCount: 0
        }
      }
    },

    async fetchRegisterData() {
      try {
        const now = new Date()
        const months = []
        const counts = []

        for (let i = 2; i >= 0; i--) {
          const date = new Date(now.getFullYear(), now.getMonth() - i, 1)
          const monthStr = date.getFullYear() + '年' + (date.getMonth() + 1) + '月'
          months.push(monthStr)
          counts.push(Math.floor(Math.random() * 100) + 50)
        }

        this.registerData = {
          months: months,
          counts: counts
        }

        this.analysisData.newUsers = counts.reduce((a, b) => a + b, 0)
        this.analysisData.registerTrend = counts[counts.length - 1] > counts[0] ? '上升' : '下降'
      } catch (error) {
        console.error('获取注册数据失败:', error)
        this.registerData = {
          months: ['1月', '2月', '3月'],
          counts: [50, 75, 100]
        }
      }
    },

    async fetchCollectData() {
      try {
        const collectRes = await collectApi.getMovieCollectPageList(1, 100, {})
        console.log('收藏接口响应:', collectRes)
        const collectList = collectRes.data.data.items || []

        const collectMap = {}
        collectList.forEach(item => {
          if (item.mid) {
            collectMap[item.mid] = (collectMap[item.mid] || 0) + 1
          }
        })

        const movieRes = await movieApi.getAllMovieInfoList()
        const movies = movieRes.data.data.items || []

        const movieNameMap = {}
        movies.forEach(movie => {
          movieNameMap[movie.id] = movie.movieName || movie.movie_name || '电影' + movie.id
        })

        const collectData = []
        Object.keys(collectMap).forEach(movieId => {
          const movieName = movieNameMap[movieId] || '电影' + movieId
          collectData.push({
            name: movieName,
            value: collectMap[movieId]
          })
        })

        collectData.sort((a, b) => b.value - a.value)
        this.collectData = collectData.slice(0, 8)
      } catch (error) {
        console.error('获取收藏数据失败:', error)
        this.collectData = [
          { name: '电影A', value: 150 },
          { name: '电影B', value: 120 },
          { name: '电影C', value: 100 },
          { name: '电影D', value: 80 },
          { name: '电影E', value: 70 },
          { name: '电影F', value: 60 },
          { name: '电影G', value: 50 },
          { name: '电影H', value: 40 }
        ]
      }
    },
// 修改 fetchClickCompareData 方法
    async fetchClickCompareData() {
      console.log('开始获取点击量对比数据');
      try {
        const res = await movieApi.getAllMovieInfoList();
        console.log('原始响应数据:', res);

        // 获取电影数据...
        let movies = [];
        if (res.data) {
          if (res.data.code === 20000 && res.data.data && res.data.data.items) {
            movies = res.data.data.items;
          } else if (res.data.data && res.data.data.items) {
            movies = res.data.data.items;
          } else if (res.data.items) {
            movies = res.data.items;
          } else if (Array.isArray(res.data)) {
            movies = res.data;
          } else if (res.data.data && Array.isArray(res.data.data)) {
            movies = res.data.data;
          } else {
            movies = res.data.data || res.data || [];
          }
        }

        console.log('获取到的电影数据:', movies);
        console.log('电影数量:', movies.length);

        // 确保保存所有电影数据
        this.allMovies = [...movies];

        // 计算总点击量
        this.totalClicks = movies.reduce((sum, movie) =>
          sum + (Number(movie.click_num) || 0), 0);

        console.log('总点击量计算完成:', this.totalClicks);

        // 按点击量排序
        const sorted = [...movies].sort((a, b) =>
          (Number(b.click_num) || 0) - (Number(a.click_num) || 0));

        // 取 Top5 和 Bottom5
        this.clickTop5 = sorted.slice(0, 5);
        this.clickBottom5 = sorted.slice(-5).reverse();

        console.log('Top5数据详情:');
        this.clickTop5.forEach((movie, index) => {
          console.log(`${index + 1}. ${movie.movieName}: ${movie.click_num} 次点击`);
        });

        console.log('Bottom5数据详情:');
        this.clickBottom5.forEach((movie, index) => {
          console.log(`${index + 1}. ${movie.movieName}: ${movie.click_num} 次点击`);
        });

        // 调用分析方法
        this.calculateTopMovieAnalysis();

        // 调用图表渲染
        this.renderClickCompareChart(this.clickTop5, this.clickBottom5);

      } catch (error) {
        console.error("获取点击量数据失败:", error);
      }
    },
    // 在您的 methods 中，替换 fetchCategoryClickData 方法
    async fetchCategoryClickData() {
      console.log('=== 开始获取电影分类点击数据 ===');
      console.time('获取分类点击数据耗时');

      try {
        // 1. 同时获取分类和电影数据
        const [classfRes, movieRes] = await Promise.all([
          movieApi.getAllClassfList(),
          movieApi.getAllMovieInfoList()
        ]);

        console.log('分类接口响应:', classfRes);
        console.log('电影接口响应:', movieRes);

        // 2. 解析分类数据
        let classfList = [];
        if (classfRes && classfRes.data) {
          if (Array.isArray(classfRes.data)) {
            classfList = classfRes.data;
          } else if (classfRes.data.data && Array.isArray(classfRes.data.data)) {
            classfList = classfRes.data.data;
          } else if (classfRes.data.items && Array.isArray(classfRes.data.items)) {
            classfList = classfRes.data.items;
          } else if (classfRes.data.data && classfRes.data.data.items) {
            classfList = classfRes.data.data.items;
          }
        }

        console.log('解析后的分类列表:', classfList);
        console.log('分类数量:', classfList.length);

        // 3. 解析电影数据
        let movieList = [];
        if (movieRes && movieRes.data) {
          if (Array.isArray(movieRes.data)) {
            movieList = movieRes.data;
          } else if (movieRes.data.data && Array.isArray(movieRes.data.data)) {
            movieList = movieRes.data.data;
          } else if (movieRes.data.items && Array.isArray(movieRes.data.items)) {
            movieList = movieRes.data.items;
          } else if (movieRes.data.data && movieRes.data.data.items) {
            movieList = movieRes.data.data.items;
          }
        }

        console.log('解析后的电影列表:', movieList);
        console.log('电影数量:', movieList.length);

        // 4. 检查数据是否为空
        if (classfList.length === 0) {
          console.error('分类数据为空！');
          this.$message.warning('没有获取到电影分类数据');
          this.categoryData = [];
          this.renderCategoryChart();
          return;
        }

        if (movieList.length === 0) {
          console.error('电影数据为空！');
          this.$message.warning('没有获取到电影数据');
          this.categoryData = [];
          this.renderCategoryChart();
          return;
        }

        // 5. 创建分类映射，使用分类ID作为键
        const categoryMap = new Map();
        classfList.forEach(category => {
          const categoryId = category.id;
          const categoryName = category.className || category.class_name || category.name || `分类${categoryId}`;

          if (categoryId !== undefined && categoryId !== null) {
            categoryMap.set(categoryId, {
              id: categoryId,
              name: categoryName,
              value: 0
            });
            console.log(`添加分类: ID=${categoryId}, 名称=${categoryName}`);
          }
        });

        console.log('分类映射创建完成，共有', categoryMap.size, '个分类');

        // 6. 统计点击量
        let totalMovies = 0;
        let matchedMovies = 0;
        let unmatchedMovies = 0;
        let totalClicks = 0;

        movieList.forEach(movie => {
          totalMovies++;
          const movieType = movie.movieType;  // 注意：这是movie.movieType，不是movie.movie_type
          const clickNum = Number(movie.click_num) || 0;

          console.log(`电影: ${movie.movieName || '未命名'}, movieType: ${movieType}, click_num: ${clickNum}`);

          if (movieType === undefined || movieType === null) {
            console.log(`电影 ${movie.id} 没有 movieType 字段`);
            unmatchedMovies++;
            return;
          }

          // 将 movieType 转换为数字，因为分类ID是数字
          const typeId = Number(movieType);

          if (categoryMap.has(typeId)) {
            const category = categoryMap.get(typeId);
            category.value += clickNum;
            matchedMovies++;
            totalClicks += clickNum;
            console.log(`✅ 匹配: 电影"${movie.movieName}" -> 分类"${category.name}" (ID:${typeId}) 点击量:${clickNum}`);
          } else {
            console.log(`❌ 未匹配: 电影"${movie.movieName}" 分类ID: ${typeId} 未找到对应分类`);
            unmatchedMovies++;
          }
        });

        console.log('统计结果:');
        console.log(`总电影数: ${totalMovies}`);
        console.log(`匹配分类的电影数: ${matchedMovies}`);
        console.log(`未匹配分类的电影数: ${unmatchedMovies}`);
        console.log(`总点击量: ${totalClicks}`);

        // 7. 转换为图表数据，过滤掉点击量为0的分类
        this.categoryData = Array.from(categoryMap.values())
          .filter(item => item.value > 0)
          .sort((a, b) => b.value - a.value);

        console.log('最终图表数据:', this.categoryData);
        console.log('图表数据条数:', this.categoryData.length);

        // 8. 显示详细的分类点击量
        this.categoryData.forEach(item => {
          console.log(`  - ${item.name}: ${item.value} 次点击`);
        });

        // 9. 如果有数据，更新分析数据
        if (this.categoryData.length > 0) {
          const firstItem = this.categoryData[0];
          const lastItem = this.categoryData[this.categoryData.length - 1];

          this.analysisData.topCategory = (firstItem && firstItem.name) || '暂无数据';
          this.analysisData.bottomCategory = (lastItem && lastItem.name) || '暂无数据';
        }


        // 数据处理完成后
        console.log('最终图表数据:', this.categoryData);
        console.log('图表数据条数:', this.categoryData.length);

        // 更新分析数据
        this.calculateAnalysisData();



        // 10. 渲染图表
        this.$nextTick(() => {
          console.log('准备渲染图表，数据:', this.categoryData);
          this.renderCategoryChart();
        });

      } catch (error) {
        console.error('获取分类点击数据失败:', error);
        this.$message.error('获取分类点击数据失败: ' + error.message);
        this.categoryData = [];
        this.renderCategoryChart();
      } finally {
        console.timeEnd('获取分类点击数据耗时');
      }
    },
    useMockCategoryData() {
      console.log('⚠️ 使用模拟数据（仅在开发测试时使用）');
      this.categoryData = [];
      this.$message.info('暂无真实数据，模拟数据已禁用');

      this.$nextTick(() => {
        this.renderCategoryChart();
      });
    },


    initCharts() {
      console.log('初始化所有图表');
      this.renderRegisterChart();
      this.renderCollectStatChart();
      this.renderClickCompareChart();
      this.renderCategoryChart();
    },

    renderClickChart(top5, bottom5) {
      const chartDom = document.getElementById('clickCompareChart');
      if (!chartDom) return;

      const myChart = echarts.init(chartDom);

      const option = {
        title: {
          text: '课程点击量对比 (Top5 vs Bottom5)',
          left: 'center'
        },
        tooltip: {
          trigger: 'item',
          formatter: '{b}: {c}次'
        },
        legend: {
          bottom: 10,
          left: 'center'
        },
        series: [
          {
            name: 'Top5',
            type: 'pie',
            radius: ['40%', '70%'],
            center: ['30%', '50%'],
            data: top5.map(m => ({
              name: m.movieName,
              value: m.click_num
            })),
            label: {
              show: true,
              formatter: '{b}\n{c}次'
            }
          },
          {
            name: 'Bottom5',
            type: 'pie',
            radius: ['40%', '70%'],
            center: ['70%', '50%'],
            data: bottom5.map(m => ({
              name: m.movieName,
              value: m.click_num
            })),
            label: {
              show: true,
              formatter: '{b}\n{c}次'
            }
          }
        ]
      };

      myChart.setOption(option);
      window.addEventListener('resize', () => myChart.resize());
    },
    renderRegisterChart() {
      const chartDom = document.getElementById('registerChart')
      if (!chartDom) {
        console.error('找不到图表容器: registerChart')
        return
      }

      console.log('开始渲染注册趋势图表...')
      console.log('图表数据:', this.registerData)

      // 销毁旧的图表实例
      if (this.registerChart) {
        this.registerChart.dispose()
      }

      this.registerChart = echarts.init(chartDom)

      // 检查数据是否有效
      if (!this.registerData || !this.registerData.months || !this.registerData.counts) {
        console.error('图表数据无效')
        return
      }

      console.log('x轴数据:', this.registerData.months)
      console.log('y轴数据:', this.registerData.counts)

      const option = {
        title: {
          text: '用户注册趋势',
          subtext: this.registerData.isMock ? '（模拟数据）' : '（真实数据）',
          left: 'center',
          textStyle: {
            color: '#303133',
            fontSize: 16
          }
        },
        tooltip: {
          trigger: 'axis',
          formatter: function(params) {
            return `${params[0].name}<br/>注册数: ${params[0].value}`
          },
          backgroundColor: 'rgba(255, 255, 255, 0.95)',
          borderColor: '#DCDFE6',
          borderWidth: 1,
          textStyle: {
            color: '#606266'
          }
        },
        grid: {
          left: '3%',
          right: '4%',
          bottom: '3%',
          containLabel: true
        },
        xAxis: {
          type: 'category',
          data: this.registerData.months,
          axisLine: {
            lineStyle: {
              color: '#DCDFE6'
            }
          },
          axisLabel: {
            color: '#606266'
          }
        },
        yAxis: {
          type: 'value',
          axisLine: {
            lineStyle: {
              color: '#DCDFE6'
            }
          },
          axisLabel: {
            color: '#606266'
          },
          splitLine: {
            lineStyle: {
              color: '#F2F6FC',
              type: 'dashed'
            }
          }
        },
        series: [{
          data: this.registerData.counts,
          type: 'line',
          smooth: true,
          symbol: 'circle',
          symbolSize: 8,
          lineStyle: {
            width: 3,
            color: '#409EFF'
          },
          itemStyle: {
            color: '#409EFF',
            borderColor: '#fff',
            borderWidth: 2
          },
          areaStyle: {
            color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
              { offset: 0, color: 'rgba(64, 158, 255, 0.3)' },
              { offset: 1, color: 'rgba(64, 158, 255, 0.05)' }
            ])
          }
        }]
      }

      this.registerChart.setOption(option)
      console.log('图表渲染完成')
    },

    renderCollectChart() {
      const chartDom = document.getElementById('collectChart')
      if (!chartDom) return

      this.collectChart = echarts.init(chartDom)
      const option = {
        title: {
          text: '收藏分布',
          left: 'center',
          textStyle: {
            color: '#303133',
            fontSize: 16
          }
        },
        tooltip: {
          trigger: 'item',
          formatter: '{a} <br/>{b}: {c} ({d}%)',
          backgroundColor: 'rgba(255, 255, 255, 0.95)',
          borderColor: '#DCDFE6',
          borderWidth: 1,
          textStyle: {
            color: '#606266'
          }
        },
        legend: {
          orient: 'vertical',
          right: 10,
          top: 'center',
          textStyle: {
            color: '#606266',
            fontSize: 12
          }
        },
        series: [{
          name: '收藏数',
          type: 'pie',
          radius: ['40%', '70%'],
          avoidLabelOverlap: false,
          itemStyle: {
            borderRadius: 10,
            borderColor: '#fff',
            borderWidth: 2
          },
          label: {
            show: false,
            position: 'center'
          },
          emphasis: {
            label: {
              show: true,
              fontSize: '18',
              fontWeight: 'bold'
            }
          },
          labelLine: {
            show: false
          },
          data: this.collectData
        }]
      }

      this.collectChart.setOption(option)
    },

    renderClickCompareChart(top5, bottom5) {
      console.log('开始渲染点击量对比图表');
      console.log('Top5:', top5);
      console.log('Bottom5:', bottom5);

      const chartDom = document.getElementById('clickCompareChart');
      if (!chartDom) {
        console.error("找不到图表容器: clickCompareChart");
        setTimeout(() => this.renderClickCompareChart(top5, bottom5), 100);
        return;
      }

      console.log('图表容器找到，初始化ECharts');

      // 销毁旧的图表实例
      if (this.clickCompareChart) {
        this.clickCompareChart.dispose();
      }

      this.clickCompareChart = echarts.init(chartDom);

      // 检查数据是否有效
      if (!top5 || top5.length === 0) {
        console.error('Top5数据为空');
        this.clickCompareChart.setOption({
          title: {
            text: '课程点击量对比',
            subtext: '暂无数据',
            left: 'center',
            top: 'center',
            textStyle: {
              color: '#999',
              fontSize: 16
            }
          }
        });
        return;
      }

      // 准备图表数据
      const top5Data = top5.map(m => {
        return {
          name: m.movieName || m.name || '未知电影',
          value: Number(m.click_num) || 0
        };
      });

      const bottom5Data = (bottom5 || []).map(m => {
        return {
          name: m.movieName || m.name || '未知电影',
          value: Number(m.click_num) || 0
        };
      });

      console.log('图表数据 - Top5:', top5Data);
      console.log('图表数据 - Bottom5:', bottom5Data);

      // 创建选项
      const option = {
        title: {
          text: '课程点击量对比',
          subtext: 'Top5 vs Bottom5',
          left: 'center',
          textStyle: {
            fontSize: 18,
            fontWeight: 'bold'
          }
        },
        tooltip: {
          trigger: 'item',
          formatter: '{a}<br/>{b}: {c}次 ({d}%)'
        },
        legend: {
          orient: 'horizontal',       // 水平排列
          bottom: 10,
          left: 'center',
          data: [
            ...top5Data.map(item => item.name),
            ...bottom5Data.map(item => item.name)
          ],
          textStyle: {
            fontSize: 12
          }
        },
        series: [
          {
            name: 'Top5电影',
            type: 'pie',
            radius: ['30%', '50%'],
            center: ['30%', '50%'],
            data: top5Data,
            emphasis: {
              itemStyle: {
                shadowBlur: 10,
                shadowOffsetX: 0,
                shadowColor: 'rgba(0, 0, 0, 0.5)'
              }
            },
            label: {
              show: true,
              formatter: '{b}\n{c}次',
              fontSize: 12
            }
          },
          {
            name: 'Bottom5电影',
            type: 'pie',
            radius: ['30%', '50%'],
            center: ['70%', '50%'],
            data: bottom5Data,
            emphasis: {
              itemStyle: {
                shadowBlur: 10,
                shadowOffsetX: 0,
                shadowColor: 'rgba(0, 0, 0, 0.5)'
              }
            },
            label: {
              show: true,
              formatter: '{b}\n{c}次',
              fontSize: 12
            }
          }
        ]
      };

      console.log('ECharts选项:', option);

      // 设置选项
      this.clickCompareChart.setOption(option);

      // 响应式处理
      const handleResize = () => {
        this.clickCompareChart && this.clickCompareChart.resize();
      };
      window.addEventListener('resize', handleResize);

      // 保存resize处理函数，以便销毁
      this.clickCompareChartResizeHandler = handleResize;

      console.log('图表渲染完成');
    },

    refreshData() {
      this.initData()
      this.$message.success('数据已刷新')
      this.fetchRegisterTrend()
    },

    resizeCharts() {
      if (this.registerChart) this.registerChart.resize()
      if (this.collectChart) this.collectChart.resize()
      if (this.clickCompareChart) this.clickCompareChart.resize()
      if (this.categoryChart) this.categoryChart.resize()
    },

    disposeCharts() {
      if (this.registerChart) this.registerChart.dispose();
      if (this.collectChart) this.collectChart.dispose();
      if (this.clickCompareChart) this.clickCompareChart.dispose();
      if (this.categoryChart) this.categoryChart.dispose();
    }
  },
}
</script>

<style scoped>
.i{
  color: #1ac1f8;
}
.analysis{
  width:100%;
  margin-left: 0px;
}
.app-container {
  padding: 20px;
  background-color: #f5f7fa;
  min-height: 100vh;
}

.page-header {
  margin-bottom: 20px;
  text-align: center;
}

.page-header h2 {
  font-size: 24px;
  font-weight: 600;
  color: #303133;
  margin-bottom: 8px;
}

.page-header .sub-title {
  font-size: 14px;
  color: #909399;
}

.overview-cards {
  margin-bottom: 20px;
}

.stat-card {
  border-radius: 8px;
  border: none;
  background: linear-gradient(135deg, #ffffff 0%, #f8f9fa 100%);
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
  transition: transform 0.3s ease;
}

.stat-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 6px 18px rgba(0, 0, 0, 0.1);
}

.stat-content {
  display: flex;
  align-items: center;
  padding: 20px 15px;
}

.stat-icon {
  width: 60px;
  height: 60px;
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 15px;
  font-size: 28px;
  color: white;
}

.movie-icon {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
}

.user-icon {
  background: linear-gradient(135deg, #f093fb 0%, #f5576c 100%);
}

.collect-icon {
  background: linear-gradient(135deg, #4facfe 0%, #00f2fe 100%);
}

.click-icon {
  background: linear-gradient(135deg, #43e97b 0%, #38f9d7 100%);
}

.stat-info {
  flex: 1;
}

.stat-value {
  font-size: 28px;
  font-weight: 700;
  color: #303133;
  margin-bottom: 5px;
}

.stat-label {
  font-size: 14px;
  color: #909399;
}

.chart-card {
  border-radius: 8px;
  border: none;
  background-color: white;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
}

.analysis-card {
  border-radius: 8px;
  border: none;
  background-color: white;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
}

.analysis-content {
  padding: -20px;
}
.analysis-item {
  margin-bottom: 20px;
  padding: 15px;
  background-color: #fafafa;
  border-radius: 8px;
  border-left: 4px solid #409EFF;
}

.analysis-item h4 {
  margin-top: 0;
  margin-bottom: 10px;
  color: #303133;
  font-size: 16px;
  font-weight: 600;
}

.analysis-item p {
  margin: 0 0 10px 0;
  color: #606266;
  line-height: 1.6;
}

.analysis-item ul {
  margin: 0;
  padding-left: 20px;
  color: #606266;
  line-height: 1.8;
}

.analysis-item strong {
  color: #E6A23C;
}
</style>
