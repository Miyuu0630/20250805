package org.example.ssoserver.persistence.entity;

import java.time.LocalDateTime;

import lombok.Data;

/**
 * 基础实体类
 * 所有实体类都继承此类
 * 使用MyBatis，不使用JPA注解
 */
@Data
public abstract class BaseEntity {
    
    private Long id;
    
    private LocalDateTime dateCreated;
    
    private LocalDateTime lastModified;
    
    private Integer recordStatus = 0;
    
    private String remarks;
    
    private Integer sortPriority = 0;
    
    private Integer version = 0;
}
