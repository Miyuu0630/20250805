package com.example.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.mapper.SmsVerificationCodeMapper;
import com.example.persistence.entity.SmsVerificationCode;
import com.example.service.SmsVerificationCodeService;

@Service
public class SmsVerificationCodeServiceImpl implements SmsVerificationCodeService {
    @Autowired
    private SmsVerificationCodeMapper smsVerificationCodeMapper;

    @Override
    public int add(SmsVerificationCode record) {
        return smsVerificationCodeMapper.insert(record);
    }

    @Override
    public int update(SmsVerificationCode record) {
        return smsVerificationCodeMapper.update(record);
    }

    @Override
    public int delete(Long id) {
        return smsVerificationCodeMapper.deleteById(id);
    }

    @Override
    public SmsVerificationCode findById(Long id) {
        return smsVerificationCodeMapper.selectById(id);
    }

    @Override
    public List<SmsVerificationCode> findByMobile(String mobile) {
        return smsVerificationCodeMapper.selectByMobile(mobile);
    }

    @Override
    public List<SmsVerificationCode> findAll() {
        return smsVerificationCodeMapper.selectAll();
    }
}
