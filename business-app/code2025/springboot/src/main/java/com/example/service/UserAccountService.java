package com.example.service;

import java.util.List;

import com.example.persistence.entity.UserAccountEntity;

public interface UserAccountService {
    int register(UserAccountEntity user);
    UserAccountEntity login(String username, String password);
    UserAccountEntity findById(Long id);
    List<UserAccountEntity> findAll();
    int update(UserAccountEntity user);
    int delete(Long id);
}
