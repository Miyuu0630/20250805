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

import com.example.persistence.entity.Oauth2Authorization;
import com.example.service.Oauth2AuthorizationService;

@RestController
@RequestMapping("/oauth2Authorization")
public class Oauth2AuthorizationController {
    @Autowired
    private Oauth2AuthorizationService oauth2AuthorizationService;

    @PostMapping("/add")
    public String add(@RequestBody Oauth2Authorization entity) {
        int result = oauth2AuthorizationService.add(entity);
        return result > 0 ? "添加成功" : "添加失败";
    }

    @PutMapping("/update")
    public String update(@RequestBody Oauth2Authorization entity) {
        int result = oauth2AuthorizationService.update(entity);
        return result > 0 ? "更新成功" : "更新失败";
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable String id) {
        int result = oauth2AuthorizationService.delete(id);
        return result > 0 ? "删除成功" : "删除失败";
    }

    @GetMapping("/{id}")
    public Oauth2Authorization getById(@PathVariable String id) {
        return oauth2AuthorizationService.findById(id);
    }

    @GetMapping("/all")
    public List<Oauth2Authorization> getAll() {
        return oauth2AuthorizationService.findAll();
    }
}
