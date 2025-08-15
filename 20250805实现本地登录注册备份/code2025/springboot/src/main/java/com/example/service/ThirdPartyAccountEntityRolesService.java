package com.example.service;

import java.util.List;

import com.example.persistence.entity.ThirdPartyAccountEntityRoles;

public interface ThirdPartyAccountEntityRolesService {
    int add(ThirdPartyAccountEntityRoles record);
    int deleteByThirdPartyAccountId(Long thirdPartyAccountId);
    int deleteByRoleId(Long roleId);
    List<ThirdPartyAccountEntityRoles> findByThirdPartyAccountId(Long thirdPartyAccountId);
    List<ThirdPartyAccountEntityRoles> findByRoleId(Long roleId);
}
