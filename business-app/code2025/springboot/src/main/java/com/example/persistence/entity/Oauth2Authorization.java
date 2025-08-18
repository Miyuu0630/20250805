package com.example.persistence.entity;

import java.util.Date;

public class Oauth2Authorization {
    private String id;
    private String registeredClientId;
    private String principalName;
    private String authorizationGrantType;
    private String authorizedScopes;
    private String attributes;
    private String state;
    private String authorizationCodeValue;
    private Date authorizationCodeIssuedAt;
    private Date authorizationCodeExpiresAt;
    private String authorizationCodeMetadata;
    private String accessTokenValue;
    private Date accessTokenIssuedAt;
    private Date accessTokenExpiresAt;
    private String accessTokenMetadata;
    private String accessTokenType;
    private String accessTokenScopes;
    private String refreshTokenValue;
    private Date refreshTokenIssuedAt;
    private Date refreshTokenExpiresAt;
    private String refreshTokenMetadata;
    private String oidcIdTokenValue;
    private Date oidcIdTokenIssuedAt;
    private Date oidcIdTokenExpiresAt;
    private String oidcIdTokenMetadata;
    private String oidcIdTokenClaims;
    private String userCodeValue;
    private Date userCodeIssuedAt;
    private Date userCodeExpiresAt;
    private String userCodeMetadata;
    private String deviceCodeValue;
    private Date deviceCodeIssuedAt;
    private Date deviceCodeExpiresAt;
    private String deviceCodeMetadata;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getRegisteredClientId() { return registeredClientId; }
    public void setRegisteredClientId(String registeredClientId) { this.registeredClientId = registeredClientId; }
    public String getPrincipalName() { return principalName; }
    public void setPrincipalName(String principalName) { this.principalName = principalName; }
    public String getAuthorizationGrantType() { return authorizationGrantType; }
    public void setAuthorizationGrantType(String authorizationGrantType) { this.authorizationGrantType = authorizationGrantType; }
    public String getAuthorizedScopes() { return authorizedScopes; }
    public void setAuthorizedScopes(String authorizedScopes) { this.authorizedScopes = authorizedScopes; }
    public String getAttributes() { return attributes; }
    public void setAttributes(String attributes) { this.attributes = attributes; }
    public String getState() { return state; }
    public void setState(String state) { this.state = state; }
    public String getAuthorizationCodeValue() { return authorizationCodeValue; }
    public void setAuthorizationCodeValue(String authorizationCodeValue) { this.authorizationCodeValue = authorizationCodeValue; }
    public Date getAuthorizationCodeIssuedAt() { return authorizationCodeIssuedAt; }
    public void setAuthorizationCodeIssuedAt(Date authorizationCodeIssuedAt) { this.authorizationCodeIssuedAt = authorizationCodeIssuedAt; }
    public Date getAuthorizationCodeExpiresAt() { return authorizationCodeExpiresAt; }
    public void setAuthorizationCodeExpiresAt(Date authorizationCodeExpiresAt) { this.authorizationCodeExpiresAt = authorizationCodeExpiresAt; }
    public String getAuthorizationCodeMetadata() { return authorizationCodeMetadata; }
    public void setAuthorizationCodeMetadata(String authorizationCodeMetadata) { this.authorizationCodeMetadata = authorizationCodeMetadata; }
    public String getAccessTokenValue() { return accessTokenValue; }
    public void setAccessTokenValue(String accessTokenValue) { this.accessTokenValue = accessTokenValue; }
    public Date getAccessTokenIssuedAt() { return accessTokenIssuedAt; }
    public void setAccessTokenIssuedAt(Date accessTokenIssuedAt) { this.accessTokenIssuedAt = accessTokenIssuedAt; }
    public Date getAccessTokenExpiresAt() { return accessTokenExpiresAt; }
    public void setAccessTokenExpiresAt(Date accessTokenExpiresAt) { this.accessTokenExpiresAt = accessTokenExpiresAt; }
    public String getAccessTokenMetadata() { return accessTokenMetadata; }
    public void setAccessTokenMetadata(String accessTokenMetadata) { this.accessTokenMetadata = accessTokenMetadata; }
    public String getAccessTokenType() { return accessTokenType; }
    public void setAccessTokenType(String accessTokenType) { this.accessTokenType = accessTokenType; }
    public String getAccessTokenScopes() { return accessTokenScopes; }
    public void setAccessTokenScopes(String accessTokenScopes) { this.accessTokenScopes = accessTokenScopes; }
    public String getRefreshTokenValue() { return refreshTokenValue; }
    public void setRefreshTokenValue(String refreshTokenValue) { this.refreshTokenValue = refreshTokenValue; }
    public Date getRefreshTokenIssuedAt() { return refreshTokenIssuedAt; }
    public void setRefreshTokenIssuedAt(Date refreshTokenIssuedAt) { this.refreshTokenIssuedAt = refreshTokenIssuedAt; }
    public Date getRefreshTokenExpiresAt() { return refreshTokenExpiresAt; }
    public void setRefreshTokenExpiresAt(Date refreshTokenExpiresAt) { this.refreshTokenExpiresAt = refreshTokenExpiresAt; }
    public String getRefreshTokenMetadata() { return refreshTokenMetadata; }
    public void setRefreshTokenMetadata(String refreshTokenMetadata) { this.refreshTokenMetadata = refreshTokenMetadata; }
    public String getOidcIdTokenValue() { return oidcIdTokenValue; }
    public void setOidcIdTokenValue(String oidcIdTokenValue) { this.oidcIdTokenValue = oidcIdTokenValue; }
    public Date getOidcIdTokenIssuedAt() { return oidcIdTokenIssuedAt; }
    public void setOidcIdTokenIssuedAt(Date oidcIdTokenIssuedAt) { this.oidcIdTokenIssuedAt = oidcIdTokenIssuedAt; }
    public Date getOidcIdTokenExpiresAt() { return oidcIdTokenExpiresAt; }
    public void setOidcIdTokenExpiresAt(Date oidcIdTokenExpiresAt) { this.oidcIdTokenExpiresAt = oidcIdTokenExpiresAt; }
    public String getOidcIdTokenMetadata() { return oidcIdTokenMetadata; }
    public void setOidcIdTokenMetadata(String oidcIdTokenMetadata) { this.oidcIdTokenMetadata = oidcIdTokenMetadata; }
    public String getOidcIdTokenClaims() { return oidcIdTokenClaims; }
    public void setOidcIdTokenClaims(String oidcIdTokenClaims) { this.oidcIdTokenClaims = oidcIdTokenClaims; }
    public String getUserCodeValue() { return userCodeValue; }
    public void setUserCodeValue(String userCodeValue) { this.userCodeValue = userCodeValue; }
    public Date getUserCodeIssuedAt() { return userCodeIssuedAt; }
    public void setUserCodeIssuedAt(Date userCodeIssuedAt) { this.userCodeIssuedAt = userCodeIssuedAt; }
    public Date getUserCodeExpiresAt() { return userCodeExpiresAt; }
    public void setUserCodeExpiresAt(Date userCodeExpiresAt) { this.userCodeExpiresAt = userCodeExpiresAt; }
    public String getUserCodeMetadata() { return userCodeMetadata; }
    public void setUserCodeMetadata(String userCodeMetadata) { this.userCodeMetadata = userCodeMetadata; }
    public String getDeviceCodeValue() { return deviceCodeValue; }
    public void setDeviceCodeValue(String deviceCodeValue) { this.deviceCodeValue = deviceCodeValue; }
    public Date getDeviceCodeIssuedAt() { return deviceCodeIssuedAt; }
    public void setDeviceCodeIssuedAt(Date deviceCodeIssuedAt) { this.deviceCodeIssuedAt = deviceCodeIssuedAt; }
    public Date getDeviceCodeExpiresAt() { return deviceCodeExpiresAt; }
    public void setDeviceCodeExpiresAt(Date deviceCodeExpiresAt) { this.deviceCodeExpiresAt = deviceCodeExpiresAt; }
    public String getDeviceCodeMetadata() { return deviceCodeMetadata; }
    public void setDeviceCodeMetadata(String deviceCodeMetadata) { this.deviceCodeMetadata = deviceCodeMetadata; }
}
