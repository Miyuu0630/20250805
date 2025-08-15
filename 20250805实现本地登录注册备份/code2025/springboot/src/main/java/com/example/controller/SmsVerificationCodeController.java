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

import com.example.persistence.entity.SmsVerificationCode;
import com.example.service.SmsVerificationCodeService;

@RestController
@RequestMapping("/sms")
public class SmsVerificationCodeController {
    @Autowired
    private SmsVerificationCodeService smsVerificationCodeService;

    @PostMapping("/add")
    public String add(@RequestBody SmsVerificationCode code) {
        int result = smsVerificationCodeService.add(code);
        return result > 0 ? "添加成功" : "添加失败";
    }

    @PutMapping("/update")
    public String update(@RequestBody SmsVerificationCode code) {
        int result = smsVerificationCodeService.update(code);
        return result > 0 ? "更新成功" : "更新失败";
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        int result = smsVerificationCodeService.delete(id);
        return result > 0 ? "删除成功" : "删除失败";
    }

    @GetMapping("/{id}")
    public SmsVerificationCode getById(@PathVariable Long id) {
        return smsVerificationCodeService.findById(id);
    }

    @GetMapping("/mobile/{mobile}")
    public List<SmsVerificationCode> getByMobile(@PathVariable String mobile) {
        return smsVerificationCodeService.findByMobile(mobile);
    }

    @GetMapping("/all")
    public List<SmsVerificationCode> getAll() {
        return smsVerificationCodeService.findAll();
    }
}
