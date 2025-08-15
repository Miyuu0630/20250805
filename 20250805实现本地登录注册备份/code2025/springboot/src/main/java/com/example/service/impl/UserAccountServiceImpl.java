package com.example.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.mapper.UserAccountEntityMapper;
import com.example.persistence.entity.UserAccountEntity;
import com.example.service.UserAccountService;

@Service
public class UserAccountServiceImpl implements UserAccountService {
    @Autowired
    private UserAccountEntityMapper userAccountEntityMapper;

    @Override
    public int register(UserAccountEntity user) {
        java.util.Date now = new java.util.Date();
        if (user.getDateCreated() == null) user.setDateCreated(now);
        if (user.getLastModified() == null) user.setLastModified(now);
        if (user.getRecordStatus() == null) user.setRecordStatus(1);
        if (user.getRemarks() == null) user.setRemarks("");
        if (user.getSortPriority() == null) user.setSortPriority(0);
        if (user.getVersion() == null) user.setVersion(1);
        if (user.getAccountOpenCode() == null) user.setAccountOpenCode("");
        if (user.getAddress() == null) user.setAddress("");
        if (user.getAvatarUrl() == null) user.setAvatarUrl("");
        // birthday 可为null
        if (user.getCity() == null) user.setCity("");
        if (user.getEmail() == null) user.setEmail("");
        if (user.getFailureCount() == null) user.setFailureCount(0);
        // failureTime 可为null
        if (user.getGender() == null) user.setGender("");
        if (user.getMobile() == null) user.setMobile("");
        if (user.getNickName() == null) user.setNickName("");
        if (user.getProvince() == null) user.setProvince("");
        if (user.getStatus() == null) user.setStatus((byte)1);
        return userAccountEntityMapper.insert(user);
    }

    @Override
    public UserAccountEntity login(String username, String password) {
        List<UserAccountEntity> users = userAccountEntityMapper.selectAll();
        for (UserAccountEntity u : users) {
            if (u.getUsername().equals(username) && u.getPassword().equals(password)) {
                return u;
            }
        }
        return null;
    }

    @Override
    public UserAccountEntity findById(Long id) {
        return userAccountEntityMapper.selectById(id);
    }

    @Override
    public List<UserAccountEntity> findAll() {
        return userAccountEntityMapper.selectAll();
    }

    @Override
    public int update(UserAccountEntity user) {
        return userAccountEntityMapper.update(user);
    }

    @Override
    public int delete(Long id) {
        return userAccountEntityMapper.deleteById(id);
    }
}
