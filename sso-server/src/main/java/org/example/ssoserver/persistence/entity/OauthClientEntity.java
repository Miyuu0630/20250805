package org.example.ssoserver.persistence.entity;

import java.time.LocalDateTime;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * OAuth2客户端实体
 * 对应数据库表: sso_oauth_clients
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class OauthClientEntity extends BaseEntity {
    
    private Integer accessTokenValidity;
    
    private String additionalInformation;
    
    private String applicationName;
    
    private String authorities;
    
    private String authorizedGrantTypes;
    
    private String autoApprove;
    
    private String clientId;
    
    private String clientSecret;
    
    private LocalDateTime expirationDate;
    
    private Integer refreshTokenValidity;
    
    private String resourceIds;
    
    private String scope;
    
    private String webServerRedirectUri;
}
