package com.example.mapper;

import java.util.List;

import com.example.persistence.entity.Oauth2Authorization;

public interface Oauth2AuthorizationMapper {
    int insert(Oauth2Authorization record);
    int update(Oauth2Authorization record);
    int deleteById(String id);
    Oauth2Authorization selectById(String id);
    List<Oauth2Authorization> selectAll();
}
