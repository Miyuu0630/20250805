package com.example.mapper;

import java.util.List;

import com.example.persistence.entity.SmsVerificationCode;

public interface SmsVerificationCodeMapper {
    int insert(SmsVerificationCode record);
    int update(SmsVerificationCode record);
    int deleteById(Long id);
    SmsVerificationCode selectById(Long id);
    List<SmsVerificationCode> selectByMobile(String mobile);
    List<SmsVerificationCode> selectAll();
}
