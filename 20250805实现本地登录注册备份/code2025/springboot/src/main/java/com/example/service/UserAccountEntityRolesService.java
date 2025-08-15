package com.example.service;

import java.util.List;

import com.example.persistence.entity.UserAccountEntityRoles;

public interface UserAccountEntityRolesService {
    int add(UserAccountEntityRoles record);
    int deleteByUserId(Long userId);
    int deleteByRoleId(Long roleId);
    List<UserAccountEntityRoles> findByUserId(Long userId);
    List<UserAccountEntityRoles> findByRoleId(Long roleId);
}
