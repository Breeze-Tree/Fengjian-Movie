package com.film.filmservice.service;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.film.common.ai.BaseAIService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.apache.http.client.config.RequestConfig;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@Service
public class QwenAIService extends BaseAIService {

    /**
     * 问AI问题
     */
    public String askQuestion(String question) {
        String result = askAIInternal(question);
        log.info("AI问答 - 问题: {}, 结果长度: {}", question, result.length());
        return result;
    }

    /**
     * 重写构建请求体方法
     */
    @Override
    protected Map<String, Object> buildRequestBody(String question) {
        Map<String, Object> requestBody = new HashMap<>();

        // 添加详细的调试信息
        log.debug("构建请求体，模型: {}, 问题: {}", qwenProperties.getModel(), question);

        requestBody.put("model", qwenProperties.getModel());

        // 输入消息
        Map<String, Object> input = new HashMap<>();
        Map<String, Object>[] messages = new Map[1];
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
     * 重写HTTP请求方法
     */
    @Override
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

        CloseableHttpClient httpClient = null;
        try {
            // 创建HTTP客户端
            RequestConfig requestConfig = RequestConfig.custom()
                    .setConnectTimeout(qwenProperties.getTimeout())
                    .setSocketTimeout(qwenProperties.getTimeout())
                    .build();

            httpClient = HttpClients.custom()
                    .setDefaultRequestConfig(requestConfig)
                    .build();

            HttpPost httpPost = new HttpPost(qwenProperties.getBaseUrl());

            // 设置请求头
            httpPost.setHeader("Content-Type", "application/json");
            httpPost.setHeader("Authorization", "Bearer " + qwenProperties.getApiKey());
            httpPost.setHeader("Accept", "application/json");

            // 构建请求体
            Map<String, Object> requestBody = buildRequestBody(question.trim());
            String jsonRequest = JSON.toJSONString(requestBody);

            // 调试日志
            log.info("发送AI请求，URL: {}", qwenProperties.getBaseUrl());
            log.info("API Key（前8位）: {}", qwenProperties.getApiKey().substring(0, Math.min(8, qwenProperties.getApiKey().length())));
            log.info("请求体: {}", jsonRequest);

            httpPost.setEntity(new StringEntity(jsonRequest, StandardCharsets.UTF_8));

            // 发送请求
            try (CloseableHttpResponse response = httpClient.execute(httpPost)) {
                int statusCode = response.getStatusLine().getStatusCode();
                String responseBody = EntityUtils.toString(response.getEntity(), StandardCharsets.UTF_8);

                log.info("收到响应，状态码: {}, 响应长度: {}", statusCode, responseBody.length());
                log.debug("完整响应: {}", responseBody);

                if (statusCode != 200) {
                    log.error("HTTP请求失败: status={}, body={}", statusCode, responseBody);
                    return "AI服务请求失败，状态码: " + statusCode;
                }

                // 解析响应
                return parseResponse(responseBody);
            }

        } catch (Exception e) {
            log.error("调用AI服务失败", e);
            return "AI服务暂时不可用: " + e.getMessage();
        } finally {
            if (httpClient != null) {
                try {
                    httpClient.close();
                } catch (Exception e) {
                    log.error("关闭HTTP客户端失败", e);
                }
            }
        }
    }
}