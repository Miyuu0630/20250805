package org.example.ssoserver.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.example.ssoserver.persistence.entity.UserAccountEntity;

/**
 * 用户账户Mapper接口
 * 对应数据库表: sso_users
 */
@Mapper
public interface UserAccountMapper {
    
    /**
     * 根据用户名查找用户
     */
    UserAccountEntity findByUsername(@Param("username") String username);
    
    /**
     * 根据ID查找用户
     */
    UserAccountEntity findById(@Param("id") Long id);
    
    /**
     * 根据邮箱查找用户
     */
    UserAccountEntity findByEmail(@Param("email") String email);
    
    /**
     * 根据手机号查找用户
     */
    UserAccountEntity findByMobile(@Param("mobile") String mobile);
    
    /**
     * 查找所有用户
     */
    List<UserAccountEntity> findAll();
    
    /**
     * 根据用户名和昵称模糊查询
     */
    List<UserAccountEntity> findByUsernameAndName(@Param("username") String username, @Param("nickName") String nickName);
    
    /**
     * 插入新用户
     */
    int insert(UserAccountEntity user);
    
    /**
     * 更新用户信息
     */
    int update(UserAccountEntity user);
    
    /**
     * 根据ID删除用户
     */
    int deleteById(@Param("id") Long id);
    
    /**
     * 更新用户状态
     */
    int updateStatus(@Param("id") Long id, @Param("status") Integer status);
    
    /**
     * 更新用户密码
     */
    int updatePassword(@Param("id") Long id, @Param("password") String password);
    
    /**
     * 更新登录失败次数
     */
    int updateFailureCount(@Param("id") Long id, @Param("failureCount") Integer failureCount, @Param("failureTime") String failureTime);
}
