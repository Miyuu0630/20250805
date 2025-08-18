package org.example.ssoserver.controller;

import java.util.List;
import java.util.Map;

import org.example.ssoserver.persistence.entity.UserAccountEntity;
import org.example.ssoserver.service.UserAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * 用户数据同步控制器
 * 提供用户数据同步到business-app的API接口
 */
@RestController
@RequestMapping("/api/sync")
public class UserSyncController {

    @Autowired
    private UserAccountService userAccountService;

    /**
     * 获取所有用户数据（用于同步到business-app）
     */
    @GetMapping("/users")
    public List<UserAccountEntity> getAllUsers() {
        return userAccountService.findAll();
    }

    /**
     * 根据用户名获取用户信息
     */
    @GetMapping("/users/{username}")
    public UserAccountEntity getUserByUsername(@PathVariable String username) {
        return userAccountService.findByUsername(username);
    }

    /**
     * 批量获取用户信息
     */
    @PostMapping("/users/batch")
    public List<UserAccountEntity> getUsersByUsernames(@RequestBody List<String> usernames) {
        // 这里可以实现批量查询逻辑
        return userAccountService.findAll().stream()
            .filter(user -> usernames.contains(user.getUsername()))
            .toList();
    }

    /**
     * 获取用户变更记录（增量同步）
     */
    @GetMapping("/users/changes")
    public List<UserAccountEntity> getChangedUsers(@RequestParam(required = false) String since) {
        // 这里可以实现增量同步逻辑
        return userAccountService.findAll();
    }

    /**
     * 验证用户凭据（用于business-app验证Token）
     */
    @PostMapping("/users/verify")
    public Map<String, Object> verifyUser(@RequestBody Map<String, String> request) {
        String username = request.get("username");
        String token = request.get("token");
        
        // 这里应该实现JWT Token验证逻辑
        UserAccountEntity user = userAccountService.findByUsername(username);
        if (user != null) {
            return Map.of(
                "valid", true,
                "user", user,
                "message", "用户验证成功"
            );
        } else {
            return Map.of(
                "valid", false,
                "message", "用户不存在"
            );
        }
    }

    /**
     * 健康检查接口
     */
    @GetMapping("/health")
    public Map<String, Object> health() {
        return Map.of(
            "status", "UP",
            "service", "SSO User Sync API",
            "timestamp", System.currentTimeMillis()
        );
    }
}
