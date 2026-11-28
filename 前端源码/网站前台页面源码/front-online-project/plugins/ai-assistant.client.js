// 只在客户端运行
import Vue from 'vue'

// 导入组件
import AIChat from '@/components/AIChat.vue'

// 创建全局组件
Vue.component('AIChat', AIChat)

// 或者添加到Vue原型
Vue.prototype.$aiChat = {
  show() {
    // 控制显示逻辑
  },
  hide() {
    // 控制隐藏逻辑
  }
}
