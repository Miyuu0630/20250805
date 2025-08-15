package com.example.service;

import java.util.List;

import com.example.persistence.entity.Oauth2AuthorizationConsent;

public interface Oauth2AuthorizationConsentService {
    int add(Oauth2AuthorizationConsent record);
    int deleteByRegisteredClientId(String registeredClientId);
    Oauth2AuthorizationConsent findByRegisteredClientId(String registeredClientId);
    List<Oauth2AuthorizationConsent> findAll();
}
