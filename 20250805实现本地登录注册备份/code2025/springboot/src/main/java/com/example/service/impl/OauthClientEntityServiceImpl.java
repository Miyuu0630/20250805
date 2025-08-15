package com.example.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.mapper.OauthClientEntityMapper;
import com.example.persistence.entity.OauthClientEntity;
import com.example.service.OauthClientEntityService;

@Service
public class OauthClientEntityServiceImpl implements OauthClientEntityService {
    @Autowired
    private OauthClientEntityMapper oauthClientEntityMapper;

    @Override
    public int add(OauthClientEntity record) {
        return oauthClientEntityMapper.insert(record);
    }

    @Override
    public int update(OauthClientEntity record) {
        return oauthClientEntityMapper.update(record);
    }

    @Override
    public int delete(Long id) {
        return oauthClientEntityMapper.deleteById(id);
    }

    @Override
    public OauthClientEntity findById(Long id) {
        return oauthClientEntityMapper.selectById(id);
    }

    @Override
    public List<OauthClientEntity> findAll() {
        return oauthClientEntityMapper.selectAll();
    }
}
