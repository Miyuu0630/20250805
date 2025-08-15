package com.example.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.common.Result;
import com.example.entity.Account;
import com.example.entity.Admin;
import com.example.entity.User;
import com.example.service.AdminService;
import com.example.service.UserService;

import jakarta.annotation.Resource;

@RestController
public class WebController {

    @Resource
    AdminService adminService;
    @Resource
    UserService userService;


    //  表示这是一个 get请求的接口
    @GetMapping("/") // 接口的路径，全局唯一的
    public Result hello() {
        return Result.success("hello青哥哥");  // 接口的返回值
    }

    @PostMapping("/login")
    public Result login(@RequestBody Account account){
        Account dbAccount = null;
        if("ADMIN".equals(account.getRole())){
            dbAccount = adminService.login(account);
        }else{
            dbAccount = userService.login(account);
        }
        return Result.success(dbAccount);
    }

    @PostMapping("/register")
    public Result register(@RequestBody User user){
        userService.add(user);
        return Result.success(user);
    }


}
