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

import com.example.persistence.entity.LoginHistoryEntity;
import com.example.service.LoginHistoryService;

@RestController
@RequestMapping("/loginHistory")
public class LoginHistoryController {
    @Autowired
    private LoginHistoryService loginHistoryService;

    @PostMapping("/add")
    public String add(@RequestBody LoginHistoryEntity record) {
        int result = loginHistoryService.add(record);
        return result > 0 ? "添加成功" : "添加失败";
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        int result = loginHistoryService.delete(id);
        return result > 0 ? "删除成功" : "删除失败";
    }

    @GetMapping("/{id}")
    public LoginHistoryEntity getById(@PathVariable Long id) {
        return loginHistoryService.findById(id);
    }

    @GetMapping("/user/{username}")
    public List<LoginHistoryEntity> getByUsername(@PathVariable String username) {
        return loginHistoryService.findByUsername(username);
    }

    @GetMapping("/all")
    public List<LoginHistoryEntity> getAll() {
        return loginHistoryService.findAll();
    }
}
