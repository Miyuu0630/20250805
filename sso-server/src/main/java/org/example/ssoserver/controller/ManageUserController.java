package org.example.ssoserver.controller;

import org.example.ssoserver.persistence.entity.UserAccountEntity;
import org.example.ssoserver.service.UserAccountService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * 用户管理控制器
 * 处理用户管理相关的请求
 */
@Controller
@RequestMapping(value = "/management/user")
public class ManageUserController {

    private static final Logger log = LoggerFactory.getLogger(ManageUserController.class);

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private UserAccountService userAccountService;

    /**
     * 用户管理主页面
     */
    @GetMapping(value = {"/", "", "/master"})
    public String master() {
        return "user/master";
    }

    /**
     * 获取用户列表
     */
    @GetMapping(value = "/list")
    @ResponseBody
    public List<UserAccountEntity> listUsers(@RequestParam(value = "search", required = false) String searchValue) {
        if (searchValue != null && !searchValue.trim().isEmpty()) {
            return userAccountService.findByUsernameAndName(searchValue.trim(), null);
        } else {
            return userAccountService.findAll();
        }
    }

    /**
     * 获取用户详情
     */
    @GetMapping(value = "/details")
    @ResponseBody
    public UserAccountEntity getUserDetails(@RequestParam(value = "id") Long id) {
        return userAccountService.findById(id);
    }

    /**
     * 处理用户管理操作（创建、更新、删除）
     */
    @PostMapping(value = "/details")
    @ResponseBody
    public Object handleUserOperation(@RequestParam(value = "id", required = false) Long id,
                                     @RequestParam(value = "deleteOperation", required = false, defaultValue = "1") int deleteOperation,
                                     @RequestParam(value = "username", required = false) String username,
                                     @RequestParam(value = "nickName", required = false) String nickName,
                                     @RequestParam(value = "address", required = false) String address,
                                     @RequestParam(value = "password", required = false) String password,
                                     @RequestParam(value = "email", required = false) String email,
                                     @RequestParam(value = "mobile", required = false) String mobile) {

        try {
            // 删除操作
            if (deleteOperation == -2 && id != null && id > 0) {
                userAccountService.updateStatus(id, 0);
                return Map.of("status", "SUCCESS", "message", "用户已停用");
            } else if (deleteOperation == 0 && id != null && id > 0) {
                userAccountService.updateStatus(id, 1);
                return Map.of("status", "SUCCESS", "message", "用户已启用");
            }
            
            // 更新操作
            if (id != null && id > 0) {
                UserAccountEntity user = userAccountService.findById(id);
                if (user == null) {
                    return Map.of("status", "ERROR", "message", "用户不存在");
                }
                
                if (password != null && !password.trim().isEmpty()) {
                    user.setPassword(passwordEncoder.encode(password.trim()));
                }
                if (address != null) {
                    user.setAddress(address);
                }
                if (username != null) {
                    user.setUsername(username);
                }
                if (nickName != null) {
                    user.setNickName(nickName);
                }
                if (email != null) {
                    user.setEmail(email);
                }
                if (mobile != null) {
                    user.setMobile(mobile);
                }
                
                user.setLastModified(LocalDateTime.now());
                int result = userAccountService.update(user);
                if (result > 0) {
                    return Map.of("status", "SUCCESS", "message", "更新成功");
                } else {
                    return Map.of("status", "ERROR", "message", "更新失败");
                }
            }
            
            // 创建操作
            if (id == null || id == 0) {
                if (username == null || username.trim().isEmpty() || 
                    password == null || password.trim().isEmpty()) {
                    return Map.of("status", "ERROR", "message", "用户名和密码不能为空");
                }
                
                UserAccountEntity newUser = new UserAccountEntity();
                newUser.setUsername(username.trim());
                newUser.setPassword(passwordEncoder.encode(password.trim()));
                newUser.setNickName(nickName != null ? nickName : username);
                newUser.setAddress(address);
                newUser.setEmail(email);
                newUser.setMobile(mobile);
                newUser.setRegisterSource("admin");
                newUser.setDateCreated(LocalDateTime.now());
                newUser.setLastModified(LocalDateTime.now());
                newUser.setRecordStatus(1);
                newUser.setStatus(1);
                
                int result = userAccountService.create(newUser);
                if (result > 0) {
                    return Map.of("status", "SUCCESS", "message", "创建成功");
                } else {
                    return Map.of("status", "ERROR", "message", "创建失败");
                }
            }
            
            return Map.of("status", "ERROR", "message", "无效的请求");
            
        } catch (Exception e) {
            log.error("handle user operation exception", e);
            return Map.of("status", "ERROR", "message", "系统错误，请重试");
        }
    }
}
