package com.film.filmservice.controller;

import com.film.filmservice.service.QwenAIService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/ai")
@CrossOrigin(origins = "*")
public class QwenAIController {

    @Autowired
    private QwenAIService qwenAIService;

    /**
     * 最简单的前端兼容接口
     */
    @PostMapping("/ask")
    public Map<String, Object> askAI(@RequestBody Map<String, String> request) {
        Map<String, Object> result = new HashMap<>();

        try {
            String question = request.get("question");
            if (question == null || question.trim().isEmpty()) {
                result.put("code", 400);
                result.put("msg", "问题不能为空");
                return result;
            }

            String answer = qwenAIService.askQuestion(question.trim());
            result.put("code", 200);
            result.put("msg", "success");
            result.put("data", answer);

        } catch (Exception e) {
            result.put("code", 500);
            result.put("msg", "AI服务异常");
        }

        return result;
    }

    // 添加调试接口
    @GetMapping("/debug")
    public Map<String, Object> debug() {
        Map<String, Object> result = new HashMap<>();

        try {
            // 测试简单的HTTP请求
            String testQuestion = "你好";
            String response = qwenAIService.askQuestion(testQuestion);

            result.put("success", true);
            result.put("testQuestion", testQuestion);
            result.put("response", response);
            result.put("responseLength", response.length());

        } catch (Exception e) {
            result.put("success", false);
            result.put("error", e.getMessage());
            result.put("errorType", e.getClass().getName());

            // 添加堆栈信息
            java.io.StringWriter sw = new java.io.StringWriter();
            e.printStackTrace(new java.io.PrintWriter(sw));
            result.put("stackTrace", sw.toString());
        }

        return result;
    }

    // 添加配置检查接口
    @GetMapping("/config")
    public Map<String, Object> checkConfig() {
        Map<String, Object> result = new HashMap<>();

        try {
            // 通过反射获取配置信息
            result.put("serviceClass", qwenAIService.getClass().getName());
            result.put("timestamp", System.currentTimeMillis());
            result.put("note", "请检查QwenAIService中的API Key配置");

        } catch (Exception e) {
            result.put("error", e.getMessage());
        }

        return result;
    }

    /**
     * 测试接口
     */
    @PostMapping("/test")
    public String test(@RequestBody String question) {
        try {
            return qwenAIService.askQuestion(question);
        } catch (Exception e) {
            return "错误: " + e.getMessage();
        }
    }

    /**
     * 健康检查
     */
    @GetMapping("/health")
    public Map<String, Object> health() {
        Map<String, Object> result = new HashMap<>();
        result.put("status", "UP");
        result.put("service", "AI Assistant");
        result.put("timestamp", System.currentTimeMillis());
        return result;
    }
}

