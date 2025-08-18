package com.example.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.persistence.entity.RoleEntity;
import com.example.service.RoleService;

@RestController
@RequestMapping("/role")
public class RoleController {
    @Autowired
    private RoleService roleService;

    @PostMapping("/add")
    public String add(@RequestBody RoleEntity role) {
        int result = roleService.add(role);
        return result > 0 ? "添加成功" : "添加失败";
    }

    @PutMapping("/update")
    public String update(@RequestBody RoleEntity role) {
        int result = roleService.update(role);
        return result > 0 ? "更新成功" : "更新失败";
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        int result = roleService.delete(id);
        return result > 0 ? "删除成功" : "删除失败";
    }

    @GetMapping("/{id}")
    public RoleEntity getById(@PathVariable Long id) {
        return roleService.findById(id);
    }

    @GetMapping("/all")
    public List<RoleEntity> getAll() {
        return roleService.findAll();
    }

    @GetMapping("/list")
    public List<RoleEntity> getRoleList() {
        return roleService.findAll();
    }
}
