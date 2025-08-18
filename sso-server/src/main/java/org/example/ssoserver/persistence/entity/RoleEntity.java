package org.example.ssoserver.persistence.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 角色实体
 * 对应数据库表: sso_roles
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class RoleEntity extends BaseEntity {
    
    private String roleName;
    
    private String roleType;
    
    private Integer level;
}
