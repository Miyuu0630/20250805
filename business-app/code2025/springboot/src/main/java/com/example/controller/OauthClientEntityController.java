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

import com.example.persistence.entity.OauthClientEntity;
import com.example.service.OauthClientEntityService;

@RestController
@RequestMapping("/oauthClient")
public class OauthClientEntityController {
    @Autowired
    private OauthClientEntityService oauthClientEntityService;

    @PostMapping("/add")
    public String add(@RequestBody OauthClientEntity entity) {
        int result = oauthClientEntityService.add(entity);
        return result > 0 ? "添加成功" : "添加失败";
    }

    @PutMapping("/update")
    public String update(@RequestBody OauthClientEntity entity) {
        int result = oauthClientEntityService.update(entity);
        return result > 0 ? "更新成功" : "更新失败";
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        int result = oauthClientEntityService.delete(id);
        return result > 0 ? "删除成功" : "删除失败";
    }

    @GetMapping("/{id}")
    public OauthClientEntity getById(@PathVariable Long id) {
        return oauthClientEntityService.findById(id);
    }

    @GetMapping("/all")
    public List<OauthClientEntity> getAll() {
        return oauthClientEntityService.findAll();
    }
}
