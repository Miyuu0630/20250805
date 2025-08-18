package com.example.persistence.entity;

import java.util.Date;

public class OauthClientEntity {
    private Long id;
    private Date dateCreated;
    private Date lastModified;
    private Integer recordStatus;
    private String remarks;
    private Integer sortPriority;
    private Integer version;
    private Integer accessTokenValidity;
    private String additionalInformation;
    private String applicationName;
    private String authorities;
    private String authorizedGrantTypes;
    private String autoApprove;
    private String clientId;
    private String clientSecret;
    private Date expirationDate;
    private Integer refreshTokenValidity;
    private String resourceIds;
    private String scope;
    private String webServerRedirectUri;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Date getDateCreated() { return dateCreated; }
    public void setDateCreated(Date dateCreated) { this.dateCreated = dateCreated; }
    public Date getLastModified() { return lastModified; }
    public void setLastModified(Date lastModified) { this.lastModified = lastModified; }
    public Integer getRecordStatus() { return recordStatus; }
    public void setRecordStatus(Integer recordStatus) { this.recordStatus = recordStatus; }
    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }
    public Integer getSortPriority() { return sortPriority; }
    public void setSortPriority(Integer sortPriority) { this.sortPriority = sortPriority; }
    public Integer getVersion() { return version; }
    public void setVersion(Integer version) { this.version = version; }
    public Integer getAccessTokenValidity() { return accessTokenValidity; }
    public void setAccessTokenValidity(Integer accessTokenValidity) { this.accessTokenValidity = accessTokenValidity; }
    public String getAdditionalInformation() { return additionalInformation; }
    public void setAdditionalInformation(String additionalInformation) { this.additionalInformation = additionalInformation; }
    public String getApplicationName() { return applicationName; }
    public void setApplicationName(String applicationName) { this.applicationName = applicationName; }
    public String getAuthorities() { return authorities; }
    public void setAuthorities(String authorities) { this.authorities = authorities; }
    public String getAuthorizedGrantTypes() { return authorizedGrantTypes; }
    public void setAuthorizedGrantTypes(String authorizedGrantTypes) { this.authorizedGrantTypes = authorizedGrantTypes; }
    public String getAutoApprove() { return autoApprove; }
    public void setAutoApprove(String autoApprove) { this.autoApprove = autoApprove; }
    public String getClientId() { return clientId; }
    public void setClientId(String clientId) { this.clientId = clientId; }
    public String getClientSecret() { return clientSecret; }
    public void setClientSecret(String clientSecret) { this.clientSecret = clientSecret; }
    public Date getExpirationDate() { return expirationDate; }
    public void setExpirationDate(Date expirationDate) { this.expirationDate = expirationDate; }
    public Integer getRefreshTokenValidity() { return refreshTokenValidity; }
    public void setRefreshTokenValidity(Integer refreshTokenValidity) { this.refreshTokenValidity = refreshTokenValidity; }
    public String getResourceIds() { return resourceIds; }
    public void setResourceIds(String resourceIds) { this.resourceIds = resourceIds; }
    public String getScope() { return scope; }
    public void setScope(String scope) { this.scope = scope; }
    public String getWebServerRedirectUri() { return webServerRedirectUri; }
    public void setWebServerRedirectUri(String webServerRedirectUri) { this.webServerRedirectUri = webServerRedirectUri; }
}
