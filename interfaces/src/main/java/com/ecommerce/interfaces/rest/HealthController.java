package com.ecommerce.interfaces.rest;

import com.ecommerce.interfaces.dto.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

/**
 * 健康检查控制器
 */
@RestController
@RequestMapping("/api")
@Tag(name = "系统管理", description = "系统健康检查和基本信息")
public class HealthController {
    
    @GetMapping("/health")
    @Operation(summary = "健康检查", description = "检查系统运行状态")
    public ApiResponse<Map<String, Object>> health() {
        Map<String, Object> health = new HashMap<>();
        health.put("status", "UP");
        health.put("timestamp", Instant.now());
        health.put("application", "ecommerce-ddd-clean");
        health.put("version", "1.0.0-SNAPSHOT");
        
        return ApiResponse.success("系统运行正常", health);
    }
    
    @GetMapping("/info")
    @Operation(summary = "应用信息", description = "获取应用基本信息")
    public ApiResponse<Map<String, Object>> info() {
        Map<String, Object> info = new HashMap<>();
        info.put("name", "E-commerce DDD Clean Architecture");
        info.put("description", "严格按照DDD分层架构的电商平台");
        info.put("version", "1.0.0-SNAPSHOT");
        info.put("architecture", "DDD + CQRS + Clean Architecture");
        
        Map<String, String> layers = new HashMap<>();
        layers.put("domain", "纯领域模型，无外部依赖");
        layers.put("application", "用例编排，依赖domain");
        layers.put("infrastructure", "技术实现，依赖domain+application");
        layers.put("interfaces", "外部接口，依赖application");
        layers.put("bootstrap", "组装依赖，依赖所有模块");
        
        info.put("layers", layers);
        
        return ApiResponse.success(info);
    }
}