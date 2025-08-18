package com.example.mapper;

import java.util.List;

import com.example.persistence.entity.LoginHistoryEntity;

public interface LoginHistoryEntityMapper {
    int insert(LoginHistoryEntity record);
    int update(LoginHistoryEntity record);
    int deleteById(Long id);
    LoginHistoryEntity selectById(Long id);
    List<LoginHistoryEntity> selectByUsername(String username);
    List<LoginHistoryEntity> selectAll();
}
