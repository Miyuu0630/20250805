package com.example.mapper;

import java.util.List;

import com.example.persistence.entity.RoleEntity;

public interface RoleEntityMapper {
    int insert(RoleEntity role);
    int update(RoleEntity role);
    int deleteById(Long id);
    RoleEntity selectById(Long id);
    List<RoleEntity> selectAll();
}
