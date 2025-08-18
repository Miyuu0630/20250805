package com.example.mapper;

import java.util.List;

import com.example.persistence.entity.OauthClientEntity;

public interface OauthClientEntityMapper {
    int insert(OauthClientEntity record);
    int update(OauthClientEntity record);
    int deleteById(Long id);
    OauthClientEntity selectById(Long id);
    List<OauthClientEntity> selectAll();
}
