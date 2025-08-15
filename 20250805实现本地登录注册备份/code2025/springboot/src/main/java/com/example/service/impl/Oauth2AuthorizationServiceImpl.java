package com.example.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.mapper.Oauth2AuthorizationMapper;
import com.example.persistence.entity.Oauth2Authorization;
import com.example.service.Oauth2AuthorizationService;

@Service
public class Oauth2AuthorizationServiceImpl implements Oauth2AuthorizationService {
    @Autowired
    private Oauth2AuthorizationMapper oauth2AuthorizationMapper;

    @Override
    public int add(Oauth2Authorization record) {
        return oauth2AuthorizationMapper.insert(record);
    }

    @Override
    public int update(Oauth2Authorization record) {
        return oauth2AuthorizationMapper.update(record);
    }

    @Override
    public int delete(String id) {
        return oauth2AuthorizationMapper.deleteById(id);
    }

    @Override
    public Oauth2Authorization findById(String id) {
        return oauth2AuthorizationMapper.selectById(id);
    }

    @Override
    public List<Oauth2Authorization> findAll() {
        return oauth2AuthorizationMapper.selectAll();
    }
}
