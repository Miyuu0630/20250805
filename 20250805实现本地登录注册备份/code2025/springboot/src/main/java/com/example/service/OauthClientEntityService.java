package com.example.service;

import java.util.List;

import com.example.persistence.entity.OauthClientEntity;

public interface OauthClientEntityService {
    int add(OauthClientEntity record);
    int update(OauthClientEntity record);
    int delete(Long id);
    OauthClientEntity findById(Long id);
    List<OauthClientEntity> findAll();
}
