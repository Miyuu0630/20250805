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

import com.example.persistence.entity.Oauth2AuthorizationConsent;
import com.example.service.Oauth2AuthorizationConsentService;

@RestController
@RequestMapping("/oauth2Consent")
public class Oauth2AuthorizationConsentController {
    @Autowired
    private Oauth2AuthorizationConsentService oauth2AuthorizationConsentService;

    @PostMapping("/add")
    public String add(@RequestBody Oauth2AuthorizationConsent entity) {
        int result = oauth2AuthorizationConsentService.add(entity);
        return result > 0 ? "添加成功" : "添加失败";
    }

    @DeleteMapping("/{registeredClientId}")
    public String delete(@PathVariable String registeredClientId) {
        int result = oauth2AuthorizationConsentService.deleteByRegisteredClientId(registeredClientId);
        return result > 0 ? "删除成功" : "删除失败";
    }

    @GetMapping("/{registeredClientId}")
    public Oauth2AuthorizationConsent getByRegisteredClientId(@PathVariable String registeredClientId) {
        return oauth2AuthorizationConsentService.findByRegisteredClientId(registeredClientId);
    }

    @GetMapping("/all")
    public List<Oauth2AuthorizationConsent> getAll() {
        return oauth2AuthorizationConsentService.findAll();
    }
}
