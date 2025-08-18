package com.example.persistence.entity;

import java.util.Date;

public class ThirdPartyAccountEntity {
    private Long id;
    private Date dateCreated;
    private Date lastModified;
    private Integer recordStatus;
    private String remarks;
    private Integer sortPriority;
    private Integer version;
    private String accountOpenCode;
    private String avatarUrl;
    private String nickName;
    private String thirdParty;
    private String thirdPartyAccountId;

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
    public String getAccountOpenCode() { return accountOpenCode; }
    public void setAccountOpenCode(String accountOpenCode) { this.accountOpenCode = accountOpenCode; }
    public String getAvatarUrl() { return avatarUrl; }
    public void setAvatarUrl(String avatarUrl) { this.avatarUrl = avatarUrl; }
    public String getNickName() { return nickName; }
    public void setNickName(String nickName) { this.nickName = nickName; }
    public String getThirdParty() { return thirdParty; }
    public void setThirdParty(String thirdParty) { this.thirdParty = thirdParty; }
    public String getThirdPartyAccountId() { return thirdPartyAccountId; }
    public void setThirdPartyAccountId(String thirdPartyAccountId) { this.thirdPartyAccountId = thirdPartyAccountId; }
}
