package com.example.service;

import java.util.List;

import com.example.persistence.entity.SmsVerificationCode;

public interface SmsVerificationCodeService {
    int add(SmsVerificationCode record);
    int update(SmsVerificationCode record);
    int delete(Long id);
    SmsVerificationCode findById(Long id);
    List<SmsVerificationCode> findByMobile(String mobile);
    List<SmsVerificationCode> findAll();
}
