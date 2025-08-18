package org.example.ssoserver.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.example.ssoserver.mapper.RoleMapper;
import org.example.ssoserver.mapper.UserAccountMapper;
import org.example.ssoserver.persistence.entity.RoleEntity;
import org.example.ssoserver.persistence.entity.UserAccountEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

/**
 * Spring Security用户详情服务实现
 * 负责从数据库加载用户信息和权限
 */
@Service
public class UserDetailsServiceImpl implements UserDetailsService {
    
    @Autowired
    private UserAccountMapper userAccountMapper;
    
    @Autowired
    private RoleMapper roleMapper;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserAccountEntity userAccountEntity = userAccountMapper.findByUsername(username);
        if (userAccountEntity != null) {
            List<GrantedAuthority> grantedAuthorities = new ArrayList<>();
            
            // 根据用户ID查询用户角色
            List<RoleEntity> roles = roleMapper.findByUserId(userAccountEntity.getId());
            if (roles != null && !roles.isEmpty()) {
                for (RoleEntity role : roles) {
                    GrantedAuthority grantedAuthority = new SimpleGrantedAuthority("ROLE_" + role.getRoleName());
                    grantedAuthorities.add(grantedAuthority);
                }
            }
            
            // 添加默认用户角色
            grantedAuthorities.add(new SimpleGrantedAuthority("ROLE_USER"));
            
            return new User(
                userAccountEntity.getUsername(), 
                userAccountEntity.getPassword(),
                userAccountEntity.getStatus() != null && userAccountEntity.getStatus() == 1, // enabled
                true, // accountNonExpired
                true, // credentialsNonExpired
                userAccountEntity.getRecordStatus() >= 0, // accountNonLocked
                grantedAuthorities
            );
        } else {
            throw new UsernameNotFoundException("User " + username + " not found!");
        }
    }
}
