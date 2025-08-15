package com.example.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.domain.Result;
import com.example.persistence.entity.RoleEntity;
import com.example.persistence.entity.UserAccountEntity;
import com.example.persistence.entity.UserAccountEntityRoles;
import com.example.service.RoleService;
import com.example.service.UserAccountEntityRolesService;
import com.example.service.UserAccountService;

@RestController
@RequestMapping("/user")
public class UserAccountController {
    @Autowired
    private UserAccountService userAccountService;
    @Autowired
    private RoleService roleService;
    @Autowired
    private UserAccountEntityRolesService userAccountEntityRolesService;

    @PostMapping("/register")
    public Result register(@RequestBody UserAccountEntity user) {
        RoleEntity role = roleService.findAll().stream()
                .filter(r -> r.getRoleType().equals(user.getRegisterSource()))
                .findFirst().orElse(null);
        if (role == null) {
            return Result.error("角色不存在");
        }
        int result = userAccountService.register(user);
        if (result > 0) {
            UserAccountEntity created = userAccountService.findAll().stream()
                    .filter(u -> u.getUsername().equals(user.getUsername()))
                    .findFirst().orElse(null);
            if (created != null) {
                UserAccountEntityRoles userRole = new UserAccountEntityRoles();
                userRole.setUserId(created.getId());
                userRole.setRoleId(role.getId());
                userAccountEntityRolesService.add(userRole);
            }
            return Result.success();
        }
        return Result.error("注册失败");
    }

    @PostMapping("/login")
    public Result login(@RequestBody UserAccountEntity user) {
        UserAccountEntity found = userAccountService.findAll().stream()
            .filter(u -> u.getUsername().equals(user.getUsername())
                      && u.getPassword().equals(user.getPassword())
                      && u.getRegisterSource().equals(user.getRegisterSource()))
            .findFirst().orElse(null);
        if (found != null) {
            return Result.success(found);
        } else {
            return Result.error("账号或密码或角色错误");
        }
    }

    @GetMapping("/{id}")
    public UserAccountEntity getById(@PathVariable Long id) {
        return userAccountService.findById(id);
    }

    @GetMapping("/all")
    public List<UserAccountEntity> getAll() {
        return userAccountService.findAll();
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        int result = userAccountService.delete(id);
        return result > 0 ? "删除成功" : "删除失败";
    }
}
