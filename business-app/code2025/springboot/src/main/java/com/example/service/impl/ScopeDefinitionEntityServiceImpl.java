package com.example.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.mapper.ScopeDefinitionEntityMapper;
import com.example.persistence.entity.ScopeDefinitionEntity;
import com.example.service.ScopeDefinitionEntityService;

@Service
public class ScopeDefinitionEntityServiceImpl implements ScopeDefinitionEntityService {
    @Autowired
    private ScopeDefinitionEntityMapper scopeDefinitionEntityMapper;

    @Override
    public int add(ScopeDefinitionEntity record) {
        return scopeDefinitionEntityMapper.insert(record);
    }

    @Override
    public int update(ScopeDefinitionEntity record) {
        return scopeDefinitionEntityMapper.update(record);
    }

    @Override
    public int delete(Long id) {
        return scopeDefinitionEntityMapper.deleteById(id);
    }

    @Override
    public ScopeDefinitionEntity findById(Long id) {
        return scopeDefinitionEntityMapper.selectById(id);
    }

    @Override
    public List<ScopeDefinitionEntity> findAll() {
        return scopeDefinitionEntityMapper.selectAll();
    }
}
