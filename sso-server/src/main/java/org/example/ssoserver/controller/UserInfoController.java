package org.example.ssoserver.controller;

import java.util.HashMap;
import java.util.Map;

import org.example.ssoserver.persistence.entity.UserAccountEntity;
import org.example.ssoserver.service.UserAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 用户信息控制器
 * 提供OAuth2标准的用户信息端点
 */
@RestController
@RequestMapping("/userinfo")
public class UserInfoController {

    @Autowired
    private UserAccountService userAccountService;

    /**
     * OAuth2标准用户信息端点
     * 返回当前认证用户的信息
     */
    @GetMapping
    public Map<String, Object> getUserInfo() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        
        if (authentication == null || !authentication.isAuthenticated()) {
            return Map.of(
                "error", "unauthorized",
                "error_description", "用户未认证"
            );
        }

        String username = authentication.getName();
        try {
            UserAccountEntity user = userAccountService.findByUsername(username);
            
            Map<String, Object> userInfo = new HashMap<>();
            userInfo.put("sub", user.getId().toString());
            userInfo.put("username", user.getUsername());
            userInfo.put("nick_name", user.getNickName());
            userInfo.put("email", user.getEmail());
            userInfo.put("mobile", user.getMobile());
            userInfo.put("gender", user.getGender());
            userInfo.put("province", user.getProvince());
            userInfo.put("city", user.getCity());
            userInfo.put("address", user.getAddress());
            userInfo.put("birthday", user.getBirthday() != null ? user.getBirthday().toString() : null);
            userInfo.put("avatar_url", user.getAvatarUrl());
            userInfo.put("register_source", user.getRegisterSource());
            userInfo.put("status", user.getStatus());
            userInfo.put("date_created", user.getDateCreated() != null ? user.getDateCreated().toString() : null);
            
            return userInfo;
            
        } catch (Exception e) {
            return Map.of(
                "error", "server_error",
                "error_description", "获取用户信息失败: " + e.getMessage()
            );
        }
    }

    /**
     * 获取当前用户基本信息
     */
    @GetMapping("/me")
    public Map<String, Object> getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        
        if (authentication == null || !authentication.isAuthenticated()) {
            return Map.of(
                "authenticated", false,
                "message", "用户未认证"
            );
        }

        String username = authentication.getName();
        try {
            UserAccountEntity user = userAccountService.findByUsername(username);
            
            return Map.of(
                "authenticated", true,
                "user", Map.of(
                    "id", user.getId(),
                    "username", user.getUsername(),
                    "nickName", user.getNickName(),
                    "email", user.getEmail(),
                    "mobile", user.getMobile(),
                    "role", user.getRegisterSource()
                )
            );
            
        } catch (Exception e) {
            return Map.of(
                "authenticated", false,
                "message", "获取用户信息失败: " + e.getMessage()
            );
        }
    }
}
