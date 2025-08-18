package com.example.service;

import java.util.List;

import com.example.persistence.entity.LoginHistoryEntity;

public interface LoginHistoryService {
    int add(LoginHistoryEntity record);
    int update(LoginHistoryEntity record);
    int delete(Long id);
    LoginHistoryEntity findById(Long id);
    List<LoginHistoryEntity> findByUsername(String username);
    List<LoginHistoryEntity> findAll();
}
