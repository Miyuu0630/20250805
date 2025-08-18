package com.example.service;

import java.util.List;

import com.example.persistence.entity.Oauth2Authorization;

public interface Oauth2AuthorizationService {
    int add(Oauth2Authorization record);
    int update(Oauth2Authorization record);
    int delete(String id);
    Oauth2Authorization findById(String id);
    List<Oauth2Authorization> findAll();
}
