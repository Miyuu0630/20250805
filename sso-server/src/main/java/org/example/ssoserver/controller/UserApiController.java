package org.example.ssoserver.controller;

import java.util.List;
import java.util.Map;

import org.example.ssoserver.persistence.entity.UserAccountEntity;
import org.example.ssoserver.service.UserAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * 用户管理RESTful API控制器
 * 提供完整的用户CRUD操作接口
 */
@RestController
@RequestMapping("/api/users")
public class UserApiController {

    @Autowired
    private UserAccountService userAccountService;

    /**
     * 获取所有用户
     */
    @GetMapping
    public ResponseEntity<List<UserAccountEntity>> getAllUsers() {
        List<UserAccountEntity> users = userAccountService.findAll();
        return ResponseEntity.ok(users);
    }

    /**
     * 根据ID获取用户
     */
    @GetMapping("/{id}")
    public ResponseEntity<UserAccountEntity> getUserById(@PathVariable Long id) {
        UserAccountEntity user = userAccountService.findById(id);
        if (user != null) {
            return ResponseEntity.ok(user);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * 根据用户名获取用户
     */
    @GetMapping("/username/{username}")
    public ResponseEntity<UserAccountEntity> getUserByUsername(@PathVariable String username) {
        UserAccountEntity user = userAccountService.findByUsername(username);
        if (user != null) {
            return ResponseEntity.ok(user);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * 搜索用户
     */
    @GetMapping("/search")
    public ResponseEntity<List<UserAccountEntity>> searchUsers(
            @RequestParam(required = false) String username,
            @RequestParam(required = false) String nickName) {
        List<UserAccountEntity> users = userAccountService.findByUsernameAndName(username, nickName);
        return ResponseEntity.ok(users);
    }

    /**
     * 创建新用户
     */
    @PostMapping
    public ResponseEntity<Map<String, Object>> createUser(@RequestBody UserAccountEntity user) {
        try {
            int result = userAccountService.create(user);
            if (result > 0) {
                return ResponseEntity.ok(Map.of(
                    "success", true,
                    "message", "用户创建成功",
                    "userId", user.getId()
                ));
            } else {
                return ResponseEntity.badRequest().body(Map.of(
                    "success", false,
                    "message", "用户创建失败"
                ));
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of(
                "success", false,
                "message", "用户创建失败: " + e.getMessage()
            ));
        }
    }

    /**
     * 更新用户信息
     */
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateUser(@PathVariable Long id, @RequestBody UserAccountEntity user) {
        try {
            user.setId(id);
            int result = userAccountService.update(user);
            if (result > 0) {
                return ResponseEntity.ok(Map.of(
                    "success", true,
                    "message", "用户更新成功"
                ));
            } else {
                return ResponseEntity.badRequest().body(Map.of(
                    "success", false,
                    "message", "用户更新失败"
                ));
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of(
                "success", false,
                "message", "用户更新失败: " + e.getMessage()
            ));
        }
    }

    /**
     * 删除用户
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteUser(@PathVariable Long id) {
        try {
            int result = userAccountService.deleteById(id);
            if (result > 0) {
                return ResponseEntity.ok(Map.of(
                    "success", true,
                    "message", "用户删除成功"
                ));
            } else {
                return ResponseEntity.badRequest().body(Map.of(
                    "success", false,
                    "message", "用户删除失败"
                ));
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of(
                "success", false,
                "message", "用户删除失败: " + e.getMessage()
            ));
        }
    }

    /**
     * 更新用户状态
     */
    @PatchMapping("/{id}/status")
    public ResponseEntity<Map<String, Object>> updateUserStatus(
            @PathVariable Long id, 
            @RequestParam Integer status) {
        try {
            int result = userAccountService.updateStatus(id, status);
            if (result > 0) {
                return ResponseEntity.ok(Map.of(
                    "success", true,
                    "message", "用户状态更新成功"
                ));
            } else {
                return ResponseEntity.badRequest().body(Map.of(
                    "success", false,
                    "message", "用户状态更新失败"
                ));
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of(
                "success", false,
                "message", "用户状态更新失败: " + e.getMessage()
            ));
        }
    }

    /**
     * 检查用户名是否存在
     */
    @GetMapping("/exists/{username}")
    public ResponseEntity<Map<String, Object>> checkUsernameExists(@PathVariable String username) {
        boolean exists = userAccountService.existsByUsername(username);
        return ResponseEntity.ok(Map.of(
            "username", username,
            "exists", exists
        ));
    }
}
