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

import com.example.persistence.entity.UserAccountEntityRoles;
import com.example.service.UserAccountEntityRolesService;

@RestController
@RequestMapping("/userRoles")
public class UserAccountEntityRolesController {
    @Autowired
    private UserAccountEntityRolesService userAccountEntityRolesService;

    @PostMapping("/add")
    public String add(@RequestBody UserAccountEntityRoles entity) {
        int result = userAccountEntityRolesService.add(entity);
        return result > 0 ? "添加成功" : "添加失败";
    }

    @DeleteMapping("/byUser/{userId}")
    public String deleteByUser(@PathVariable Long userId) {
        int result = userAccountEntityRolesService.deleteByUserId(userId);
        return result > 0 ? "删除成功" : "删除失败";
    }

    @DeleteMapping("/byRole/{roleId}")
    public String deleteByRole(@PathVariable Long roleId) {
        int result = userAccountEntityRolesService.deleteByRoleId(roleId);
        return result > 0 ? "删除成功" : "删除失败";
    }

    @GetMapping("/byUser/{userId}")
    public List<UserAccountEntityRoles> getByUser(@PathVariable Long userId) {
        return userAccountEntityRolesService.findByUserId(userId);
    }

    @GetMapping("/byRole/{roleId}")
    public List<UserAccountEntityRoles> getByRole(@PathVariable Long roleId) {
        return userAccountEntityRolesService.findByRoleId(roleId);
    }
}
