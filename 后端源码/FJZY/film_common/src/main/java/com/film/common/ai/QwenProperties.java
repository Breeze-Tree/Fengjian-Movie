package com.film.common.ai;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "qwen")
public class QwenProperties {

    /**
     * API密钥
     */
    private String apiKey = "sk-10a09a7d50bc448ebaf8e3b831c16956";

    /**
     * 模型名称
     * 可选值: qwen-turbo(最便宜), qwen-plus(平衡), qwen-max(最强)
     */
    private String model = "qwen-turbo";

    /**
     * API地址
     */
    private String baseUrl = "https://dashscope.aliyuncs.com/api/v1/services/aigc/text-generation/generation";

    /**
     * 是否启用AI功能
     */
    private boolean enabled = true;

    /**
     * 最大问题长度
     */
    private int maxQuestionLength = 2000;

    /**
     * 超时时间(毫秒)
     */
    private int timeout = 30000;

    // 添加Getter/Setter（如果Lombok不工作）
    public String getApiKey() {
        return apiKey;
    }

    public void setApiKey(String apiKey) {
        this.apiKey = apiKey;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

}
