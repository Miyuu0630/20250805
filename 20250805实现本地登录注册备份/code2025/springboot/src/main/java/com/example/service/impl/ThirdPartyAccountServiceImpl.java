package com.example.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.mapper.ThirdPartyAccountEntityMapper;
import com.example.persistence.entity.ThirdPartyAccountEntity;
import com.example.service.ThirdPartyAccountService;

@Service
public class ThirdPartyAccountServiceImpl implements ThirdPartyAccountService {
    @Autowired
    private ThirdPartyAccountEntityMapper thirdPartyAccountEntityMapper;

    @Override
    public int add(ThirdPartyAccountEntity record) {
        return thirdPartyAccountEntityMapper.insert(record);
    }

    @Override
    public int update(ThirdPartyAccountEntity record) {
        return thirdPartyAccountEntityMapper.update(record);
    }

    @Override
    public int delete(Long id) {
        return thirdPartyAccountEntityMapper.deleteById(id);
    }

    @Override
    public ThirdPartyAccountEntity findById(Long id) {
        return thirdPartyAccountEntityMapper.selectById(id);
    }

    @Override
    public List<ThirdPartyAccountEntity> findAll() {
        return thirdPartyAccountEntityMapper.selectAll();
    }
}
