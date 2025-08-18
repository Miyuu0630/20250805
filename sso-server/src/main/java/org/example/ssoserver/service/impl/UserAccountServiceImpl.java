package org.example.ssoserver.service.impl;

import java.time.LocalDateTime;
import java.util.List;

import org.example.ssoserver.mapper.RoleMapper;
import org.example.ssoserver.mapper.UserAccountMapper;
import org.example.ssoserver.persistence.entity.UserAccountEntity;
import org.example.ssoserver.service.UserAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 用户账户服务实现类
 * 使用MyBatis Mapper实现数据访问
 */
@Service
public class UserAccountServiceImpl implements UserAccountService {

    @Autowired
    private UserAccountMapper userAccountMapper;
    
    @Autowired
    private RoleMapper roleMapper;

    @Value("${signin.failure.max:5}")
    private int failureMax;

    @Override
    public UserAccountEntity findByUsername(String username) {
        return userAccountMapper.findByUsername(username);
    }

    @Override
    public UserAccountEntity findById(Long id) {
        return userAccountMapper.findById(id);
    }

    @Override
    public List<UserAccountEntity> findAll() {
        return userAccountMapper.findAll();
    }

    @Override
    public List<UserAccountEntity> findByUsernameAndName(String username, String nickName) {
        return userAccountMapper.findByUsernameAndName(username, nickName);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int create(UserAccountEntity user) {
        // 设置创建时间和状态
        user.setDateCreated(LocalDateTime.now());
        user.setLastModified(LocalDateTime.now());
        user.setRecordStatus(1);
        user.setStatus(1);
        
        return userAccountMapper.insert(user);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int update(UserAccountEntity user) {
        user.setLastModified(LocalDateTime.now());
        return userAccountMapper.update(user);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteById(Long id) {
        return userAccountMapper.deleteById(id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int updateStatus(Long id, Integer status) {
        return userAccountMapper.updateStatus(id, status);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int updatePassword(Long id, String password) {
        return userAccountMapper.updatePassword(id, password);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int updateFailureCount(Long id, Integer failureCount, String failureTime) {
        return userAccountMapper.updateFailureCount(id, failureCount, failureTime);
    }

    @Override
    public boolean existsByUsername(String username) {
        return userAccountMapper.findByUsername(username) != null;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void loginSuccess(String username) {
        UserAccountEntity user = userAccountMapper.findByUsername(username);
        if (user != null) {
            user.setFailureCount(0);
            user.setFailureTime(null);
            user.setLastModified(LocalDateTime.now());
            userAccountMapper.update(user);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void loginFailure(String username) {
        UserAccountEntity user = userAccountMapper.findByUsername(username);
        if (user != null) {
            // 重置失败计数（如果是新的一天）
            if (user.getFailureTime() == null || 
                user.getFailureTime().toLocalDate().isBefore(LocalDateTime.now().toLocalDate())) {
                user.setFailureCount(1);
            } else {
                user.setFailureCount(user.getFailureCount() + 1);
            }
            
            user.setFailureTime(LocalDateTime.now());
            user.setLastModified(LocalDateTime.now());
            
            // 如果失败次数超过限制，锁定账户
            if (user.getFailureCount() >= failureMax && user.getRecordStatus() >= 0) {
                user.setRecordStatus(-1);
            }
            
            userAccountMapper.update(user);
        }
    }
}
