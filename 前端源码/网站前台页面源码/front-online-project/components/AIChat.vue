<template>
  <div>
    <!-- 悬浮按钮 -->
    <button
      v-if="!isOpen"
      class="ai-floating-btn"
      @click="toggleChat"
    >
      🤖
    </button>

    <!-- 聊天窗口 -->
    <div v-if="isOpen" class="ai-chat-window">
      <!-- 标题栏 -->
      <div class="ai-chat-header">
        <div class="header-left">
          <div class="ai-icon">🤖</div>
          <div>
            <h4>AI智能助手</h4>
            <small>基于千问大模型</small>
          </div>
        </div>
        <button class="close-btn" @click="toggleChat">×</button>
      </div>

      <!-- 消息区域 -->
      <div ref="messagesRef" class="ai-chat-messages">
        <div
          v-for="(msg, index) in messages"
          :key="index"
          :class="['message', msg.sender]"
        >
          <!-- 用户消息：纯文本显示 -->
          <div v-if="msg.sender === 'user'">{{ msg.content }}</div>

          <!-- AI消息：使用v-html解析格式 -->
          <div v-else-if="msg.sender === 'ai'" v-html="formatMessage(msg.content)"></div>
        </div>
        <div v-if="isLoading" class="message ai thinking">思考中...</div>
      </div>

      <!-- 输入区域 -->
      <div class="ai-chat-input">
        <div class="input-wrapper">
          <textarea
            v-model="inputText"
            placeholder="输入您的问题，按Ctrl+Enter发送..."
            rows="2"
            @keydown.ctrl.enter="sendMessage"
            @input="autoResize"
          />
          <button class="send-btn" @click="sendMessage">→</button>
        </div>
        <div class="footer-note">免费AI助手 | 由阿里云千问驱动</div>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'AIChat',
  data() {
    return {
      isOpen: false,
      isLoading: false,
      inputText: '',
      messages: [],
      apiUrl: 'http://localhost:9001/api/ai/ask' // 你的后端地址
    }
  },
  mounted() {
    // 添加欢迎消息
    this.messages.push({
      sender: 'ai',
      content: '你好！我是AI助手，有什么可以帮您的吗？'
    })
  },
  methods: {
    // 格式化AI消息
    formatMessage(content) {
      if (!content || typeof content !== 'string') {
        return ''
      }

      let formatted = content

      // 1. 处理特殊格式：---**标题**---
      formatted = formatted.replace(/---\s*\*\*(.*?)\*\*\s*---/g, '<div class="section-title"><strong>$1</strong></div>')

      // 2. 处理普通加粗：**文本**
      formatted = formatted.replace(/\*\*(.*?)\*\*/g, '<strong>$1</strong>')

      // 3. 处理数学公式占位符
      formatted = formatted.replace(/\$([^$]+)\$/g, '<span class="math-formula">$1</span>')

      // 4. 处理分段：两个换行符转为段落
      formatted = formatted.replace(/\n\n/g, '</p><p>')

      // 5. 处理单换行符：转为<br>
      formatted = formatted.replace(/\n/g, '<br>')

      // 6. 处理步骤标记：第一步、第二步等
      formatted = formatted.replace(/(第[一二三四五六七八九十\d]+步[：:]?\s*)/g, '<div class="step-title">$1</div>')

      // 7. 确保有段落包裹
      if (!formatted.includes('<p>') && !formatted.includes('<div')) {
        formatted = '<p>' + formatted + '</p>'
      }

      // 8. 清理空的段落
      formatted = formatted.replace(/<p>\s*<\/p>/g, '')
      formatted = formatted.replace(/<p><\/p>/g, '')

      return formatted
    },

    toggleChat() {
      this.isOpen = !this.isOpen
      if (this.isOpen) {
        this.$nextTick(() => {
          this.scrollToBottom()
        })
      }
    },
    async sendMessage() {
      const question = this.inputText.trim()
      if (!question) return

      // 添加用户消息
      this.messages.push({ sender: 'user', content: question })
      this.inputText = ''
      this.isLoading = true

      try {
        // 调用后端API
        const response = await fetch(this.apiUrl, {
          method: 'POST',
          headers: { 'Content-Type': 'application/json' },
          body: JSON.stringify({ question })
        })

        const data = await response.json()

        // 添加AI回复
        this.messages.push({
          sender: 'ai',
          content: data.data || data.msg || '收到回复'
        })
      } catch (error) {
        console.error('AI请求失败:', error)
        this.messages.push({
          sender: 'ai',
          content: '抱歉，服务暂时不可用。请稍后再试。'
        })
      } finally {
        this.isLoading = false
        this.scrollToBottom()
      }
    },
    scrollToBottom() {
      this.$nextTick(() => {
        const container = this.$refs.messagesRef
        if (container) {
          container.scrollTop = container.scrollHeight
        }
      })
    },
    autoResize(event) {
      const textarea = event.target
      textarea.style.height = 'auto'
      textarea.style.height = textarea.scrollHeight + 'px'
    }
  }
}
</script>

<style scoped>
/* 悬浮按钮样式 */
.ai-floating-btn {
  position: fixed;
  bottom: 30px;
  right: 30px;
  width: 60px;
  height: 60px;
  border-radius: 50%;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
  border: none;
  font-size: 24px;
  cursor: pointer;
  box-shadow: 0 4px 20px rgba(0,0,0,0.2);
  z-index: 9999;
  transition: all 0.3s ease;
}

.ai-floating-btn:hover {
  transform: scale(1.1) rotate(5deg);
  box-shadow: 0 6px 25px rgba(0,0,0,0.3);
}

/* 聊天窗口样式 */
.ai-chat-window {
  position: fixed;
  bottom: 100px;
  right: 30px;
  width: 380px;
  height: 550px;
  background: white;
  border-radius: 15px;
  box-shadow: 0 10px 40px rgba(0,0,0,0.2);
  z-index: 9998;
  overflow: hidden;
  display: flex;
  flex-direction: column;
  font-family: Arial, sans-serif;
}

/* 标题栏样式 */
.ai-chat-header {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
  padding: 15px 20px;
  display: flex;
  justify-content: space-between;
  align-items: center;
  border-radius: 15px 15px 0 0;
}

.header-left {
  display: flex;
  align-items: center;
  gap: 10px;
}

.ai-icon {
  width: 32px;
  height: 32px;
  background: white;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 18px;
}

.header-left h4 {
  margin: 0;
  font-size: 16px;
  font-weight: 600;
}

.header-left small {
  opacity: 0.8;
  font-size: 12px;
}

.close-btn {
  background: rgba(255,255,255,0.2);
  border: none;
  color: white;
  width: 30px;
  height: 30px;
  border-radius: 50%;
  cursor: pointer;
  font-size: 18px;
  display: flex;
  align-items: center;
  justify-content: center;
  transition: background 0.3s;
}

.close-btn:hover {
  background: rgba(255,255,255,0.3);
}

/* 消息区域样式 */
.ai-chat-messages {
  flex: 1;
  padding: 20px;
  overflow-y: auto;
  background: #f8f9fa;
  display: flex;
  flex-direction: column;
  gap: 15px;
}

/* 消息基础样式 */
.message {
  max-width: 85%;
  padding: 12px 16px;
  border-radius: 18px;
  word-wrap: break-word;
  word-break: break-word;
  line-height: 1.6; /* 增加行高，更易读 */
  font-size: 14px;
  animation: fadeIn 0.3s ease;
}

/* 用户消息样式 */
.message.user {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
  align-self: flex-end;
  border-bottom-right-radius: 4px;
  margin-left: auto;
}

/* AI消息样式 */
.message.ai {
  background: white;
  color: #333;
  border: 1px solid #e0e0e0;
  align-self: flex-start;
  border-bottom-left-radius: 4px;
  text-align: left;
  margin-right: auto;
}

/* 思考中样式 */
.message.ai.thinking {
  opacity: 0.7;
  font-style: italic;
  background: #f0f0f0;
  border: 1px dashed #ccc;
}

/* 输入区域样式 */
.ai-chat-input {
  padding: 20px;
  border-top: 1px solid #eee;
  background: white;
}

.input-wrapper {
  position: relative;
}

.input-wrapper textarea {
  width: 100%;
  padding: 12px 50px 12px 15px;
  border: 1px solid #ddd;
  border-radius: 25px;
  font-size: 14px;
  resize: none;
  outline: none;
  font-family: inherit;
  box-sizing: border-box;
  transition: border-color 0.3s;
  line-height: 1.5;
}

.input-wrapper textarea:focus {
  border-color: #667eea;
  box-shadow: 0 0 0 2px rgba(102, 126, 234, 0.1);
}

.send-btn {
  position: absolute;
  right: 8px;
  top: 50%;
  transform: translateY(-50%);
  width: 36px;
  height: 36px;
  border-radius: 50%;
  background: #667eea;
  color: white;
  border: none;
  cursor: pointer;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 16px;
  transition: all 0.3s;
}

.send-btn:hover {
  background: #5a6fd8;
  transform: translateY(-50%) scale(1.05);
}

.footer-note {
  margin-top: 10px;
  font-size: 12px;
  color: #666;
  text-align: center;
}

/* 动画 */
@keyframes fadeIn {
  from {
    opacity: 0;
    transform: translateY(10px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}
</style>

<style>
/* 全局样式，用于AI消息内部格式化 */
.message.ai p {
  margin: 8px 0;
  padding: 0;
  line-height: 1.6;
}

.message.ai p:first-child {
  margin-top: 0;
}

.message.ai p:last-child {
  margin-bottom: 0;
}

.message.ai .section-title {
  background: #f8f9fa;
  border-left: 4px solid #667eea;
  padding: 8px 12px;
  margin: 12px 0;
  border-radius: 0 4px 4px 0;
  font-weight: 600;
  color: #333;
}

.message.ai .section-title strong {
  color: #2c3e50;
}

.message.ai .step-title {
  font-weight: 600;
  color: #667eea;
  margin: 10px 0 5px 0;
  padding-left: 8px;
  border-left: 3px solid #667eea;
}

.message.ai strong {
  color: #2c3e50;
  font-weight: 600;
  background: linear-gradient(transparent 60%, rgba(102, 126, 234, 0.1) 40%);
  padding: 0 2px;
}

.message.ai br {
  content: '';
  display: block;
  margin: 6px 0;
}

.message.ai .math-formula {
  font-family: 'Courier New', monospace;
  background: #f5f5f5;
  padding: 2px 6px;
  border-radius: 4px;
  border: 1px solid #ddd;
  color: #e74c3c;
  font-weight: 500;
}
</style>
