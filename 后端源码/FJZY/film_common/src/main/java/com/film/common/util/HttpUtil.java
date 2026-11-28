package com.film.common.util;

import lombok.extern.slf4j.Slf4j;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.springframework.stereotype.Component;
import java.nio.charset.StandardCharsets;

@Slf4j
@Component
public class HttpUtil {

    /**
     * 发送POST JSON请求
     */
    public String postJson(String url, String json, String apiKey) throws Exception {
        try (CloseableHttpClient httpClient = HttpClients.createDefault()) {
            HttpPost httpPost = new HttpPost(url);

            // 设置请求头
            httpPost.setHeader("Content-Type", "application/json");
            httpPost.setHeader("Authorization", "Bearer " + apiKey);
            httpPost.setHeader("Accept", "application/json");

            // 设置超时
            RequestConfig requestConfig = RequestConfig.custom()
                    .setConnectTimeout(10000)
                    .setSocketTimeout(30000)
                    .build();
            httpPost.setConfig(requestConfig);

            // 设置请求体
            httpPost.setEntity(new StringEntity(json, StandardCharsets.UTF_8));

            // 发送请求
            try (CloseableHttpResponse response = httpClient.execute(httpPost)) {
                int statusCode = response.getStatusLine().getStatusCode();
                String responseBody = EntityUtils.toString(response.getEntity(), StandardCharsets.UTF_8);

                if (statusCode != 200) {
                    log.error("HTTP请求失败: status={}, body={}", statusCode, responseBody);
                    throw new RuntimeException("HTTP请求失败: " + statusCode);
                }

                return responseBody;
            }
        } catch (Exception e) {
            log.error("HTTP请求异常: {}", e.getMessage(), e);
            throw e;
        }
    }
}
