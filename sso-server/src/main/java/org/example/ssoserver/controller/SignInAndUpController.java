package org.example.ssoserver.controller;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;

import org.example.ssoserver.persistence.entity.UserAccountEntity;
import org.example.ssoserver.service.UserAccountService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

/**
 * 登录注册控制器
 * 处理用户登录和注册相关请求
 */
@Controller
public class SignInAndUpController {
    
    private static final Logger log = LoggerFactory.getLogger(SignInAndUpController.class);

    @Value("${signin.captcha:false}")
    private boolean passwordCaptcha;

    @Autowired
    private UserAccountService userAccountService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    /**
     * 登录页面
     */
    @GetMapping("/signIn")
    public String signIn(@RequestParam(value = "error", required = false) String error,
                         Model model) {
        if (error != null && !error.isEmpty()) {
            model.addAttribute("error", error);
        }
        model.addAttribute("passwordCaptcha", passwordCaptcha);
        return "signIn";
    }

    /**
     * 注册页面
     */
    @GetMapping("/signUp")
    public String signUp(@RequestParam(value = "error", required = false) String error,
                         Model model) {
        if (error != null && !error.isEmpty()) {
            model.addAttribute("error", error);
        }
        return "signUp";
    }

    /**
     * 处理用户注册
     */
    @ResponseBody
    @PostMapping("/signUp")
    public Object handleSignUp(@RequestParam(value = "username") String username,
                               @RequestParam(value = "password") String password,
                               @RequestParam(value = "nickName", required = false) String nickName,
                               @RequestParam(value = "email", required = false) String email,
                               @RequestParam(value = "mobile", required = false) String mobile) {

        // 参数验证
        if (username == null || username.trim().isEmpty() || 
            password == null || password.trim().isEmpty()) {
            return createErrorResponse("请检查输入");
        }

        username = username.trim().toLowerCase();
        password = password.trim();

        if (username.length() < 6) {
            return createErrorResponse("用户名至少6位");
        }

        if (password.length() < 6) {
            return createErrorResponse("密码至少6位");
        }

        // 检查用户名是否已存在
        if (userAccountService.existsByUsername(username)) {
            return createErrorResponse("用户已经存在");
        }

        try {
            // 创建新用户
            UserAccountEntity userAccount = new UserAccountEntity();
            userAccount.setUsername(username);
            userAccount.setPassword(passwordEncoder.encode(password));
            userAccount.setNickName(nickName != null ? nickName : username);
            userAccount.setEmail(email);
            userAccount.setMobile(mobile);
            userAccount.setRegisterSource("local");
            userAccount.setAccountOpenCode(UUID.randomUUID().toString());
            userAccount.setDateCreated(LocalDateTime.now());
            userAccount.setLastModified(LocalDateTime.now());
            userAccount.setRecordStatus(1);
            userAccount.setStatus(1);

            int result = userAccountService.create(userAccount);
            if (result > 0) {
                return createSuccessResponse("注册成功");
            } else {
                return createErrorResponse("注册失败，请重试");
            }
        } catch (Exception e) {
            log.error("create user exception", e);
            return createErrorResponse("系统错误，请重试");
        }
    }

    /**
     * 创建成功响应
     */
    private Object createSuccessResponse(String message) {
        return Map.of("status", "SUCCESS", "message", message);
    }

    /**
     * 创建错误响应
     */
    private Object createErrorResponse(String message) {
        return Map.of("status", "ERROR", "message", message);
    }
}
