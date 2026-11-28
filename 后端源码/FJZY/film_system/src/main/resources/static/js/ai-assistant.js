/**
 * AI助手悬浮按钮
 * 使用方法：在页面body结束前添加 <script src="/js/ai-assistant.js"></script>
 */
(function() {
    'use strict';

    class AIAssistant {
        constructor(options = {}) {
            this.options = Object.assign({
                position: 'bottom-right',
                buttonText: '🤖',
                buttonColor: 'linear-gradient(135deg, #667eea 0%, #764ba2 100%)',
                zIndex: 9999,
                apiUrl: '/api/ai/ask',
                autoShow: false
            }, options);

            this.isOpen = false;
            this.chatHistory = [];
            this.init();
        }

        init() {
            this.createFloatingButton();
            this.createChatWindow();
            this.bindEvents();

            if (this.options.autoShow) {
                setTimeout(() => this.openChat(), 1000);
            }
        }

        createFloatingButton() {
            this.button = document.createElement('button');
            this.button.id = 'ai-floating-btn';
            this.button.innerHTML = this.options.buttonText;
            this.button.setAttribute('aria-label', 'AI助手');
            this.button.setAttribute('title', 'AI智能助手');

            Object.assign(this.button.style, {
                position: 'fixed',
                width: '60px',
                height: '60px',
                borderRadius: '50%',
                background: this.options.buttonColor,
                color: 'white',
                border: 'none',
                fontSize: '24px',
                cursor: 'pointer',
                boxShadow: '0 4px 20px rgba(0,0,0,0.2)',
                zIndex: this.options.zIndex,
                transition: 'all 0.3s ease',
                display: 'flex',
                alignItems: 'center',
                justifyContent: 'center',
                outline: 'none'
            });

            this.updatePosition();

            this.button.addEventListener('mouseenter', () => {
                this.button.style.transform = 'scale(1.1) rotate(5deg)';
                this.button.style.boxShadow = '0 6px 25px rgba(0,0,0,0.3)';
            });

            this.button.addEventListener('mouseleave', () => {
                this.button.style.transform = 'scale(1) rotate(0deg)';
                this.button.style.boxShadow = '0 4px 20px rgba(0,0,0,0.2)';
            });

            this.button.addEventListener('click', () => this.toggleChat());
            document.body.appendChild(this.button);
        }

        updatePosition() {
            const style = this.button.style;
            switch (this.options.position) {
                case 'bottom-left':
                    Object.assign(style, { bottom: '30px', left: '30px', right: 'auto', top: 'auto' });
                    break;
                case 'top-right':
                    Object.assign(style, { top: '30px', right: '30px', bottom: 'auto', left: 'auto' });
                    break;
                case 'top-left':
                    Object.assign(style, { top: '30px', left: '30px', right: 'auto', bottom: 'auto' });
                    break;
                default:
                    Object.assign(style, { bottom: '30px', right: '30px', left: 'auto', top: 'auto' });
            }
        }

        createChatWindow() {
            this.chatWindow = document.createElement('div');
            this.chatWindow.id = 'ai-chat-window';
            this.chatWindow.setAttribute('aria-label', 'AI对话窗口');

            Object.assign(this.chatWindow.style, {
                position: 'fixed',
                width: '380px',
                height: '550px',
                background: 'white',
                borderRadius: '15px',
                boxShadow: '0 10px 40px rgba(0,0,0,0.2)',
                display: 'none',
                flexDirection: 'column',
                zIndex: this.options.zIndex - 1,
                overflow: 'hidden',
                fontFamily: 'Arial, sans-serif'
            });

            this.updateChatWindowPosition();

            this.chatWindow.innerHTML = `
                <div class="ai-chat-header" style="
                    background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); 
                    color: white; 
                    padding: 15px 20px; 
                    display: flex; 
                    justify-content: space-between; 
                    align-items: center;
                    border-radius: 15px 15px 0 0;">
                    <div style="display: flex; align-items: center; gap: 10px;">
                        <div style="width: 32px; height: 32px; background: white; border-radius: 50%; 
                             display: flex; align-items: center; justify-content: center; font-size: 18px;">
                            🤖
                        </div>
                        <div>
                            <h4 style="margin: 0; font-size: 16px; font-weight: 600;">AI智能助手</h4>
                            <small style="opacity: 0.8; font-size: 12px;">基于千问大模型</small>
                        </div>
                    </div>
                    <button id="ai-close-chat" style="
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
                        justify-content: center;">×</button>
                </div>
                
                <div id="ai-chat-messages" style="
                    flex: 1; 
                    padding: 20px; 
                    overflow-y: auto; 
                    background: #f8f9fa;
                    display: flex;
                    flex-direction: column;
                    gap: 15px;"></div>
                
                <div class="ai-chat-input" style="
                    padding: 20px; 
                    border-top: 1px solid #eee; 
                    background: white;">
                    <div style="position: relative;">
                        <textarea id="ai-input" 
                                  placeholder="输入您的问题，按Ctrl+Enter发送..." 
                                  rows="2"
                                  style="
                                    width: 100%; 
                                    padding: 12px 50px 12px 15px; 
                                    border: 1px solid #ddd; 
                                    border-radius: 25px; 
                                    font-size: 14px;
                                    resize: none;
                                    outline: none;
                                    font-family: inherit;
                                    box-sizing: border-box;"></textarea>
                        <button id="ai-send-btn" 
                                style="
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
                                    font-size: 16px;">→</button>
                    </div>
                    <div style="margin-top: 10px; font-size: 12px; color: #666; text-align: center;">
                        免费AI助手 | 由阿里云千问驱动
                    </div>
                </div>
            `;

            document.body.appendChild(this.chatWindow);

            setTimeout(() => {
                this.addMessage('你好！我是AI助手，有什么可以帮您的吗？', 'ai');
            }, 300);
        }

        updateChatWindowPosition() {
            const buttonRect = this.button.getBoundingClientRect();
            const style = this.chatWindow.style;

            switch (this.options.position) {
                case 'bottom-left':
                    Object.assign(style, {
                        bottom: (buttonRect.height + 40) + 'px',
                        left: '30px',
                        right: 'auto',
                        top: 'auto'
                    });
                    break;
                case 'top-right':
                    Object.assign(style, {
                        top: (buttonRect.height + 40) + 'px',
                        right: '30px',
                        bottom: 'auto',
                        left: 'auto'
                    });
                    break;
                case 'top-left':
                    Object.assign(style, {
                        top: (buttonRect.height + 40) + 'px',
                        left: '30px',
                        right: 'auto',
                        bottom: 'auto'
                    });
                    break;
                default:
                    Object.assign(style, {
                        bottom: (buttonRect.height + 40) + 'px',
                        right: '30px',
                        left: 'auto',
                        top: 'auto'
                    });
            }
        }

        bindEvents() {
            document.getElementById('ai-close-chat').addEventListener('click', () => this.closeChat());
            document.getElementById('ai-send-btn').addEventListener('click', () => this.sendMessage());

            const input = document.getElementById('ai-input');
            input.addEventListener('keydown', (e) => {
                if (e.key === 'Enter' && e.ctrlKey) {
                    e.preventDefault();
                    this.sendMessage();
                }
            });

            // 自适应文本高度
            input.addEventListener('input', function() {
                this.style.height = 'auto';
                this.style.height = (this.scrollHeight) + 'px';
            });

            window.addEventListener('resize', () => this.updateChatWindowPosition());

            // 点击外部关闭
            document.addEventListener('click', (e) => {
                if (this.isOpen &&
                    !this.chatWindow.contains(e.target) &&
                    !this.button.contains(e.target)) {
                    this.closeChat();
                }
            });
        }

        toggleChat() {
            if (this.isOpen) {
                this.closeChat();
            } else {
                this.openChat();
            }
        }

        openChat() {
            this.isOpen = true;
            this.chatWindow.style.display = 'flex';
            this.button.style.transform = 'scale(0.9)';
            document.getElementById('ai-input').focus();
        }

        closeChat() {
            this.isOpen = false;
            this.chatWindow.style.display = 'none';
            this.button.style.transform = 'scale(1)';
        }

        async sendMessage() {
            const input = document.getElementById('ai-input');
            const question = input.value.trim();

            if (!question) {
                this.showNotification('请输入问题', 'warning');
                return;
            }

            if (question.length > 2000) {
                this.showNotification('问题过长，请简化问题', 'warning');
                return;
            }

            this.addMessage(question, 'user');
            this.chatHistory.push({ role: 'user', content: question });
            input.value = '';
            input.style.height = 'auto';

            const thinkingMsgId = this.addMessage('思考中...', 'ai', 'thinking');

            try {
                const response = await fetch(this.options.apiUrl, {
                    method: 'POST',
                    headers: {
                        'Content-Type': 'application/json',
                    },
                    body: JSON.stringify({ question: question })
                });

                if (!response.ok) {
                    throw new Error(`HTTP ${response.status}`);
                }

                const data = await response.json();
                this.removeMessage(thinkingMsgId);

                if (data.code === 200 || data.code === undefined) {
                    const answer = data.data || data.msg || data;
                    this.addMessage(answer, 'ai');
                    this.chatHistory.push({ role: 'ai', content: answer });
                } else {
                    this.addMessage('抱歉，AI服务出错：' + (data.msg || '未知错误'), 'ai');
                }

                this.scrollToBottom();

            } catch (error) {
                console.error('AI请求失败:', error);
                this.removeMessage(thinkingMsgId);
                this.addMessage('抱歉，服务暂时不可用。请稍后再试。', 'ai');
            }
        }

        addMessage(content, sender, type = 'normal') {
            const messagesDiv = document.getElementById('ai-chat-messages');
            const messageId = 'msg-' + Date.now() + '-' + Math.random().toString(36).substr(2, 9);
            const messageDiv = document.createElement('div');

            messageDiv.id = messageId;
            messageDiv.className = 'ai-message ' + sender;

            Object.assign(messageDiv.style, {
                maxWidth: '85%',
                padding: '12px 16px',
                borderRadius: '18px',
                wordWrap: 'break-word',
                wordBreak: 'break-word',
                lineHeight: '1.5',
                fontSize: '14px',
                animation: 'fadeIn 0.3s ease'
            });

            if (sender === 'user') {
                Object.assign(messageDiv.style, {
                    background: 'linear-gradient(135deg, #667eea 0%, #764ba2 100%)',
                    color: 'white',
                    alignSelf: 'flex-end',
                    borderBottomRightRadius: '4px'
                });
                messageDiv.textContent = content;
            } else {
                Object.assign(messageDiv.style, {
                    background: 'white',
                    color: '#333',
                    border: '1px solid #e0e0e0',
                    alignSelf: 'flex-start',
                    borderBottomLeftRadius: '4px'
                });

                if (type === 'thinking') {
                    messageDiv.innerHTML = `
                        <div style="display: flex; align-items: center; gap: 8px;">
                            <div class="thinking-dots">
                                <span style="animation: bounce 1s infinite">.</span>
                                <span style="animation: bounce 1s infinite 0.2s">.</span>
                                <span style="animation: bounce 1s infinite 0.4s">.</span>
                            </div>
                            ${content}
                        </div>
                    `;
                } else {
                    messageDiv.textContent = content;
                }
            }

            messagesDiv.appendChild(messageDiv);
            this.scrollToBottom();
            return messageId;
        }

        removeMessage(messageId) {
            const message = document.getElementById(messageId);
            if (message) {
                message.remove();
            }
        }

        scrollToBottom() {
            const messagesDiv = document.getElementById('ai-chat-messages');
            if (messagesDiv) {
                messagesDiv.scrollTop = messagesDiv.scrollHeight;
            }
        }

        showNotification(text, type = 'info') {
            console.log(`[AI助手${type}] ${text}`);
        }

        setPosition(position) {
            this.options.position = position;
            this.updatePosition();
            this.updateChatWindowPosition();
        }

        setApiUrl(url) {
            this.options.apiUrl = url;
        }
    }

    if (!document.querySelector('#ai-assistant-styles')) {
        const style = document.createElement('style');
        style.id = 'ai-assistant-styles';
        style.textContent = `
            @keyframes fadeIn {
                from { opacity: 0; transform: translateY(10px); }
                to { opacity: 1; transform: translateY(0); }
            }
            @keyframes bounce {
                0%, 100% { opacity: 0.3; }
                50% { opacity: 1; }
            }
            .thinking-dots span {
                display: inline-block;
                font-size: 20px;
                line-height: 1;
            }
            #ai-input:focus {
                border-color: #667eea;
                box-shadow: 0 0 0 2px rgba(102, 126, 234, 0.1);
            }
            #ai-send-btn:hover {
                background: #5a6fd8;
                transform: translateY(-50%) scale(1.05);
            }
            #ai-close-chat:hover {
                background: rgba(255,255,255,0.3);
            }
        `;
        document.head.appendChild(style);
    }

    document.addEventListener('DOMContentLoaded', function() {
        if (!window.aiAssistant) {
            window.aiAssistant = new AIAssistant();
        }
    });

    window.AIAssistant = AIAssistant;

})();