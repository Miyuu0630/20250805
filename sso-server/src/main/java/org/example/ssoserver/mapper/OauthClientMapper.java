package org.example.ssoserver.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.example.ssoserver.persistence.entity.OauthClientEntity;

/**
 * OAuth2客户端Mapper接口
 * 对应数据库表: sso_oauth_clients
 */
@Mapper
public interface OauthClientMapper {
    
    /**
     * 根据客户端ID查找客户端
     */
    OauthClientEntity findByClientId(@Param("clientId") String clientId);
    
    /**
     * 根据ID查找客户端
     */
    OauthClientEntity findById(@Param("id") Long id);
    
    /**
     * 查找所有客户端
     */
    List<OauthClientEntity> findAll();
    
    /**
     * 根据应用名称查找客户端
     */
    List<OauthClientEntity> findByApplicationName(@Param("applicationName") String applicationName);
    
    /**
     * 插入新客户端
     */
    int insert(OauthClientEntity client);
    
    /**
     * 更新客户端信息
     */
    int update(OauthClientEntity client);
    
    /**
     * 根据ID删除客户端
     */
    int deleteById(@Param("id") Long id);
    
    /**
     * 更新客户端密钥
     */
    int updateClientSecret(@Param("id") Long id, @Param("clientSecret") String clientSecret);
    
    /**
     * 更新客户端状态
     */
    int updateStatus(@Param("id") Long id, @Param("recordStatus") Integer recordStatus);
}
