package com.film.common.ai;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.film.common.util.HttpUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import javax.annotation.PostConstruct;
import java.util.HashMap;
import java.util.Map;

@Slf4j
public abstract class BaseAIService {

    @Autowired
    protected QwenProperties qwenProperties;

    @Autowired
    protected HttpUtil httpUtil;

    /**
     * 发送问题给AI
     */
    protected String askAIInternal(String question) {
        // 检查是否启用
        if (!qwenProperties.isEnabled()) {
            log.error("AI服务未启用");
            return "AI服务未启用";
        }

        // 验证问题
        if (question == null || question.trim().isEmpty()) {
            return "问题不能为空";
        }

        if (question.length() > qwenProperties.getMaxQuestionLength()) {
            return String.format("问题过长，请控制在%d字以内", qwenProperties.getMaxQuestionLength());
        }

        try {
            // 构建请求参数
            Map<String, Object> requestBody = buildRequestBody(question.trim());

            // 添加请求日志
            log.info("发送AI请求到: {}", qwenProperties.getBaseUrl());
            log.info("API Key（前8位）: {}", qwenProperties.getApiKey().substring(0, Math.min(8, qwenProperties.getApiKey().length())));
            log.info("使用模型: {}", qwenProperties.getModel());
            log.info("问题: {}", question);

            // 发送请求
            String jsonRequest = JSON.toJSONString(requestBody);
            log.debug("发送AI请求: {}", jsonRequest);

            String response = httpUtil.postJson(
                    qwenProperties.getBaseUrl(),
                    jsonRequest,
                    qwenProperties.getApiKey()
            );

            log.debug("收到AI响应: {}", response);

            // 解析响应
            return parseResponse(response);

        } catch (Exception e) {
            log.error("调用AI服务失败: {}", e.getMessage(), e);
            return "AI服务暂时不可用，请稍后再试";
        }
    }

    /**
     * 构建请求体
     */
    protected Map<String, Object> buildRequestBody(String question) {
        Map<String, Object> requestBody = new HashMap<>();

        // 模型
        requestBody.put("model", qwenProperties.getModel());

        // 输入消息
        Map<String, Object> input = new HashMap<>();
        Map<String, String>[] messages = new Map[1];
        messages[0] = new HashMap<>();
        messages[0].put("role", "user");
        messages[0].put("content", question);
        input.put("messages", messages);
        requestBody.put("input", input);

        // 参数
        Map<String, Object> parameters = new HashMap<>();
        parameters.put("result_format", "message");
        parameters.put("temperature", 0.8);
        parameters.put("top_p", 0.8);
        requestBody.put("parameters", parameters);

        return requestBody;
    }

    /**
     * 解析响应
     */
    protected String parseResponse(String response) {
        try {
            JSONObject json = JSON.parseObject(response);

            // 检查错误
            if (json.containsKey("code")) {
                String errorMsg = json.getString("message");
                return "AI服务错误: " + errorMsg;
            }

            // 解析成功响应
            if (json.containsKey("output")) {
                JSONObject output = json.getJSONObject("output");

                // 格式1: 直接text
                if (output.containsKey("text")) {
                    return output.getString("text");
                }

                // 格式2: choices方式
                if (output.containsKey("choices") && output.getJSONArray("choices").size() > 0) {
                    JSONObject choice = output.getJSONArray("choices").getJSONObject(0);
                    if (choice.containsKey("message")) {
                        JSONObject message = choice.getJSONObject("message");
                        if (message.containsKey("content")) {
                            return message.getString("content");
                        }
                    }
                }
            }

            return "抱歉，未能理解AI的回复";

        } catch (Exception e) {
            log.error("解析AI响应失败: {}, response={}", e.getMessage(), response);
            return "解析AI回复时出错";
        }
    }

    /**
     * 初始化检查
     */
    @PostConstruct
    public void init() {
        if (qwenProperties.isEnabled()) {
            log.info("AI服务已启用，使用模型: {}", qwenProperties.getModel());

            // 添加详细的API Key日志
            String apiKey = qwenProperties.getApiKey();
            if (apiKey == null) {
                log.error("API Key为null");
            } else if (apiKey.startsWith("sk-xxxx") || apiKey.startsWith("sk-你的")) {
                log.warn("请配置正确的API Key，当前值为: {}", apiKey);
            } else {
                log.info("API Key已配置，长度: {}", apiKey.length());
                // 只显示前8位和后4位，保护密钥安全
                if (apiKey.length() >= 12) {
                    String maskedKey = apiKey.substring(0, 8) + "****" + apiKey.substring(apiKey.length() - 4);
                    log.info("API Key（脱敏）: {}", maskedKey);
                }
            }
        } else {
            log.warn("AI服务未启用");
        }
    }
}
