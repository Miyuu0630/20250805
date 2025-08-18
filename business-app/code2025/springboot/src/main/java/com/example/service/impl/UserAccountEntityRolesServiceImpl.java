package com.example.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.mapper.UserAccountEntityRolesMapper;
import com.example.persistence.entity.UserAccountEntityRoles;
import com.example.service.UserAccountEntityRolesService;

@Service
public class UserAccountEntityRolesServiceImpl implements UserAccountEntityRolesService {
    @Autowired
    private UserAccountEntityRolesMapper userAccountEntityRolesMapper;

    @Override
    public int add(UserAccountEntityRoles record) {
        return userAccountEntityRolesMapper.insert(record);
    }

    @Override
    public int deleteByUserId(Long userId) {
        return userAccountEntityRolesMapper.deleteByUserId(userId);
    }

    @Override
    public int deleteByRoleId(Long roleId) {
        return userAccountEntityRolesMapper.deleteByRoleId(roleId);
    }

    @Override
    public List<UserAccountEntityRoles> findByUserId(Long userId) {
        return userAccountEntityRolesMapper.selectByUserId(userId);
    }

    @Override
    public List<UserAccountEntityRoles> findByRoleId(Long roleId) {
        return userAccountEntityRolesMapper.selectByRoleId(roleId);
    }
}
