package com.example.mapper;

import java.util.List;

import com.example.persistence.entity.ThirdPartyAccountEntityRoles;

public interface ThirdPartyAccountEntityRolesMapper {
    int insert(ThirdPartyAccountEntityRoles record);
    int deleteByThirdPartyAccountId(Long thirdPartyAccountId);
    int deleteByRoleId(Long roleId);
    List<ThirdPartyAccountEntityRoles> selectByThirdPartyAccountId(Long thirdPartyAccountId);
    List<ThirdPartyAccountEntityRoles> selectByRoleId(Long roleId);
}
