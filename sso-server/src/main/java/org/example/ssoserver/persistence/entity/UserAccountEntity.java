package org.example.ssoserver.persistence.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 用户账户实体
 * 对应数据库表: sso_users
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class UserAccountEntity extends BaseEntity {
    
    private String accountOpenCode;
    
    private String address;
    
    private String avatarUrl;
    
    private LocalDate birthday;
    
    private String city;
    
    private String email;
    
    private Integer failureCount;
    
    private LocalDateTime failureTime;
    
    private String gender;
    
    private String mobile;
    
    private String nickName;
    
    private String password;
    
    private String province;
    
    private String username;
    
    private String registerSource;
    
    private Integer status;
}
