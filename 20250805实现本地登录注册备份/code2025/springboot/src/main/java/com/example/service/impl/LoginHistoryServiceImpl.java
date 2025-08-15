package com.example.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.mapper.LoginHistoryEntityMapper;
import com.example.persistence.entity.LoginHistoryEntity;
import com.example.service.LoginHistoryService;

@Service
public class LoginHistoryServiceImpl implements LoginHistoryService {
    @Autowired
    private LoginHistoryEntityMapper loginHistoryEntityMapper;

    @Override
    public int add(LoginHistoryEntity record) {
        return loginHistoryEntityMapper.insert(record);
    }

    @Override
    public int update(LoginHistoryEntity record) {
        return loginHistoryEntityMapper.update(record);
    }

    @Override
    public int delete(Long id) {
        return loginHistoryEntityMapper.deleteById(id);
    }

    @Override
    public LoginHistoryEntity findById(Long id) {
        return loginHistoryEntityMapper.selectById(id);
    }

    @Override
    public List<LoginHistoryEntity> findByUsername(String username) {
        return loginHistoryEntityMapper.selectByUsername(username);
    }

    @Override
    public List<LoginHistoryEntity> findAll() {
        return loginHistoryEntityMapper.selectAll();
    }
}
