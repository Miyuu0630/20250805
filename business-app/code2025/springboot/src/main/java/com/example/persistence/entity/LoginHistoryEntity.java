package com.example.persistence.entity;

import java.util.Date;

public class LoginHistoryEntity {
    private Long id;
    private Date dateCreated;
    private Date lastModified;
    private Integer recordStatus;
    private String remarks;
    private Integer sortPriority;
    private Integer version;
    private String clientId;
    private String device;
    private String ip;
    private String username;
    private String sessionId;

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
    public String getClientId() { return clientId; }
    public void setClientId(String clientId) { this.clientId = clientId; }
    public String getDevice() { return device; }
    public void setDevice(String device) { this.device = device; }
    public String getIp() { return ip; }
    public void setIp(String ip) { this.ip = ip; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getSessionId() { return sessionId; }
    public void setSessionId(String sessionId) { this.sessionId = sessionId; }
}
