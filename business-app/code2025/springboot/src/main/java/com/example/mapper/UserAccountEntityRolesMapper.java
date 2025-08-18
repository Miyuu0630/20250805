package com.example.mapper;

import java.util.List;

import com.example.persistence.entity.UserAccountEntityRoles;

public interface UserAccountEntityRolesMapper {
    int insert(UserAccountEntityRoles record);
    int deleteByUserId(Long userId);
    int deleteByRoleId(Long roleId);
    List<UserAccountEntityRoles> selectByUserId(Long userId);
    List<UserAccountEntityRoles> selectByRoleId(Long roleId);
}
