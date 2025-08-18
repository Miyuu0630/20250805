package com.example.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.mapper.ThirdPartyAccountEntityRolesMapper;
import com.example.persistence.entity.ThirdPartyAccountEntityRoles;
import com.example.service.ThirdPartyAccountEntityRolesService;

@Service
public class ThirdPartyAccountEntityRolesServiceImpl implements ThirdPartyAccountEntityRolesService {
    @Autowired
    private ThirdPartyAccountEntityRolesMapper thirdPartyAccountEntityRolesMapper;

    @Override
    public int add(ThirdPartyAccountEntityRoles record) {
        return thirdPartyAccountEntityRolesMapper.insert(record);
    }

    @Override
    public int deleteByThirdPartyAccountId(Long thirdPartyAccountId) {
        return thirdPartyAccountEntityRolesMapper.deleteByThirdPartyAccountId(thirdPartyAccountId);
    }

    @Override
    public int deleteByRoleId(Long roleId) {
        return thirdPartyAccountEntityRolesMapper.deleteByRoleId(roleId);
    }

    @Override
    public List<ThirdPartyAccountEntityRoles> findByThirdPartyAccountId(Long thirdPartyAccountId) {
        return thirdPartyAccountEntityRolesMapper.selectByThirdPartyAccountId(thirdPartyAccountId);
    }

    @Override
    public List<ThirdPartyAccountEntityRoles> findByRoleId(Long roleId) {
        return thirdPartyAccountEntityRolesMapper.selectByRoleId(roleId);
    }
}
