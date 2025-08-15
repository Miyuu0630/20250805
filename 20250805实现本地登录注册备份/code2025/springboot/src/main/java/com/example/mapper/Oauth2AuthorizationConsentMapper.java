package com.example.mapper;

import java.util.List;

import com.example.persistence.entity.Oauth2AuthorizationConsent;

public interface Oauth2AuthorizationConsentMapper {
    int insert(Oauth2AuthorizationConsent record);
    int deleteByRegisteredClientId(String registeredClientId);
    Oauth2AuthorizationConsent selectByRegisteredClientId(String registeredClientId);
    List<Oauth2AuthorizationConsent> selectAll();
}
