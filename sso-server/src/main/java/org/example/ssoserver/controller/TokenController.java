package org.example.ssoserver.controller;

import org.example.ssoserver.service.TokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * Token管理控制器
 * 提供Token验证、黑名单管理等API
 */
@RestController
@RequestMapping("/api/token")
public class TokenController {

    @Autowired
    private TokenService tokenService;

    /**
     * 验证Token是否有效
     */
    @PostMapping("/validate")
    public Map<String, Object> validateToken(@RequestBody Map<String, String> request) {
        String jti = request.get("jti");
        if (jti == null || jti.trim().isEmpty()) {
            return Map.of(
                "valid", false,
                "message", "JTI不能为空"
            );
        }

        boolean isBlacklisted = tokenService.isBlacklisted(jti);
        if (isBlacklisted) {
            return Map.of(
                "valid", false,
                "message", "Token已被加入黑名单"
            );
        }

        String token = tokenService.getToken(jti);
        if (token != null) {
            return Map.of(
                "valid", true,
                "message", "Token有效",
                "jti", jti
            );
        } else {
            return Map.of(
                "valid", false,
                "message", "Token不存在或已过期"
            );
        }
    }

    /**
     * 将Token加入黑名单
     */
    @PostMapping("/blacklist")
    public Map<String, Object> addToBlacklist(@RequestBody Map<String, String> request) {
        String jti = request.get("jti");
        if (jti == null || jti.trim().isEmpty()) {
            return Map.of(
                "success", false,
                "message", "JTI不能为空"
            );
        }

        try {
            tokenService.addToBlacklist(jti);
            return Map.of(
                "success", true,
                "message", "Token已加入黑名单",
                "jti", jti
            );
        } catch (Exception e) {
            return Map.of(
                "success", false,
                "message", "操作失败: " + e.getMessage()
            );
        }
    }

    /**
     * 从黑名单中移除Token
     */
    @DeleteMapping("/blacklist/{jti}")
    public Map<String, Object> removeFromBlacklist(@PathVariable String jti) {
        try {
            tokenService.removeFromBlacklist(jti);
            return Map.of(
                "success", true,
                "message", "Token已从黑名单中移除",
                "jti", jti
            );
        } catch (Exception e) {
            return Map.of(
                "success", false,
                "message", "操作失败: " + e.getMessage()
            );
        }
    }

    /**
     * 获取Token统计信息
     */
    @GetMapping("/stats")
    public Map<String, Object> getTokenStats() {
        return Map.of(
            "success", true,
            "data", tokenService.getTokenStats()
        );
    }

    /**
     * 健康检查
     */
    @GetMapping("/health")
    public Map<String, Object> health() {
        return Map.of(
            "status", "UP",
            "service", "SSO Token Service",
            "timestamp", System.currentTimeMillis()
        );
    }
}
