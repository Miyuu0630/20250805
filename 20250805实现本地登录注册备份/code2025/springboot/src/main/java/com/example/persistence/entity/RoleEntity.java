package com.example.persistence.entity;

import java.util.Date;

public class RoleEntity {
    private Long id;
    private Date dateCreated;
    private Date lastModified;
    private Integer recordStatus;
    private String remarks;
    private Integer sortPriority;
    private Integer version;
    private String roleName;
    private String roleType;
    private Integer level;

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
    public String getRoleName() { return roleName; }
    public void setRoleName(String roleName) { this.roleName = roleName; }
    public String getRoleType() { return roleType; }
    public void setRoleType(String roleType) { this.roleType = roleType; }
    public Integer getLevel() { return level; }
    public void setLevel(Integer level) { this.level = level; }
}
