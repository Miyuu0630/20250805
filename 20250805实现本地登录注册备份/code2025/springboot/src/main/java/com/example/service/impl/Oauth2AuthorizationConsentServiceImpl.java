package com.example.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.mapper.Oauth2AuthorizationConsentMapper;
import com.example.persistence.entity.Oauth2AuthorizationConsent;
import com.example.service.Oauth2AuthorizationConsentService;

@Service
public class Oauth2AuthorizationConsentServiceImpl implements Oauth2AuthorizationConsentService {
    @Autowired
    private Oauth2AuthorizationConsentMapper oauth2AuthorizationConsentMapper;

    @Override
    public int add(Oauth2AuthorizationConsent record) {
        return oauth2AuthorizationConsentMapper.insert(record);
    }

    @Override
    public int deleteByRegisteredClientId(String registeredClientId) {
        return oauth2AuthorizationConsentMapper.deleteByRegisteredClientId(registeredClientId);
    }

    @Override
    public Oauth2AuthorizationConsent findByRegisteredClientId(String registeredClientId) {
        return oauth2AuthorizationConsentMapper.selectByRegisteredClientId(registeredClientId);
    }

    @Override
    public List<Oauth2AuthorizationConsent> findAll() {
        return oauth2AuthorizationConsentMapper.selectAll();
    }
}
