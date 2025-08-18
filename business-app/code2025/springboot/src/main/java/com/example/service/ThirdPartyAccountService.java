package com.example.service;

import java.util.List;

import com.example.persistence.entity.ThirdPartyAccountEntity;

public interface ThirdPartyAccountService {
    int add(ThirdPartyAccountEntity record);
    int update(ThirdPartyAccountEntity record);
    int delete(Long id);
    ThirdPartyAccountEntity findById(Long id);
    List<ThirdPartyAccountEntity> findAll();
}
