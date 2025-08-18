package com.example.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.mapper.RoleEntityMapper;
import com.example.persistence.entity.RoleEntity;
import com.example.service.RoleService;

@Service
public class RoleServiceImpl implements RoleService {
    @Autowired
    private RoleEntityMapper roleEntityMapper;

    @Override
    public int add(RoleEntity role) {
        return roleEntityMapper.insert(role);
    }

    @Override
    public int update(RoleEntity role) {
        return roleEntityMapper.update(role);
    }

    @Override
    public int delete(Long id) {
        return roleEntityMapper.deleteById(id);
    }

    @Override
    public RoleEntity findById(Long id) {
        return roleEntityMapper.selectById(id);
    }

    @Override
    public List<RoleEntity> findAll() {
        return roleEntityMapper.selectAll();
    }
}
