package com.example.service;

import java.util.List;

import com.example.persistence.entity.RoleEntity;

public interface RoleService {
    int add(RoleEntity role);
    int update(RoleEntity role);
    int delete(Long id);
    RoleEntity findById(Long id);
    List<RoleEntity> findAll();
}
