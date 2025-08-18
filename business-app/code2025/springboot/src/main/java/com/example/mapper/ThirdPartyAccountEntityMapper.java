package com.example.mapper;

import java.util.List;

import com.example.persistence.entity.ThirdPartyAccountEntity;

public interface ThirdPartyAccountEntityMapper {
    int insert(ThirdPartyAccountEntity record);
    int update(ThirdPartyAccountEntity record);
    int deleteById(Long id);
    ThirdPartyAccountEntity selectById(Long id);
    List<ThirdPartyAccountEntity> selectAll();
}
