package com.example.mapper;

import java.util.List;

import com.example.persistence.entity.ScopeDefinitionEntity;

public interface ScopeDefinitionEntityMapper {
    int insert(ScopeDefinitionEntity record);
    int update(ScopeDefinitionEntity record);
    int deleteById(Long id);
    ScopeDefinitionEntity selectById(Long id);
    List<ScopeDefinitionEntity> selectAll();
}
