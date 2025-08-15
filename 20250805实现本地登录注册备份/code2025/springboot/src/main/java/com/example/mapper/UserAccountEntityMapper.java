package com.example.mapper;

import java.util.List;

import com.example.persistence.entity.UserAccountEntity;

public interface UserAccountEntityMapper {
    int insert(UserAccountEntity user);
    int update(UserAccountEntity user);
    int deleteById(Long id);
    UserAccountEntity selectById(Long id);
    List<UserAccountEntity> selectAll();
}
