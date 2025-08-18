package com.example.service;

import java.util.List;

import com.example.persistence.entity.ScopeDefinitionEntity;

public interface ScopeDefinitionEntityService {
    int add(ScopeDefinitionEntity record);
    int update(ScopeDefinitionEntity record);
    int delete(Long id);
    ScopeDefinitionEntity findById(Long id);
    List<ScopeDefinitionEntity> findAll();
}
