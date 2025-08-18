package org.example.ssoserver.service;

import java.util.List;

import org.example.ssoserver.persistence.entity.UserAccountEntity;

/**
 * 用户账户服务接口
 * 定义用户管理相关的业务操作
 */
public interface UserAccountService {
    
    /**
     * 根据用户名查找用户
     */
    UserAccountEntity findByUsername(String username);
    
    /**
     * 根据ID查找用户
     */
    UserAccountEntity findById(Long id);
    
    /**
     * 查找所有用户
     */
    List<UserAccountEntity> findAll();
    
    /**
     * 根据用户名和昵称模糊查询
     */
    List<UserAccountEntity> findByUsernameAndName(String username, String nickName);
    
    /**
     * 创建新用户
     */
    int create(UserAccountEntity user);
    
    /**
     * 更新用户信息
     */
    int update(UserAccountEntity user);
    
    /**
     * 根据ID删除用户
     */
    int deleteById(Long id);
    
    /**
     * 更新用户状态
     */
    int updateStatus(Long id, Integer status);
    
    /**
     * 更新用户密码
     */
    int updatePassword(Long id, String password);
    
    /**
     * 更新登录失败次数
     */
    int updateFailureCount(Long id, Integer failureCount, String failureTime);
    
    /**
     * 检查用户名是否存在
     */
    boolean existsByUsername(String username);
    
    /**
     * 登录成功处理
     */
    void loginSuccess(String username);
    
    /**
     * 登录失败处理
     */
    void loginFailure(String username);
}
