package org.example.ssoserver.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.example.ssoserver.persistence.entity.RoleEntity;

/**
 * 角色Mapper接口
 * 对应数据库表: sso_roles
 */
@Mapper
public interface RoleMapper {
    
    /**
     * 根据ID查找角色
     */
    RoleEntity findById(@Param("id") Long id);
    
    /**
     * 根据角色名查找角色
     */
    RoleEntity findByRoleName(@Param("roleName") String roleName);
    
    /**
     * 根据角色类型查找角色
     */
    List<RoleEntity> findByRoleType(@Param("roleType") String roleType);
    
    /**
     * 查找所有角色
     */
    List<RoleEntity> findAll();
    
    /**
     * 插入新角色
     */
    int insert(RoleEntity role);
    
    /**
     * 更新角色信息
     */
    int update(RoleEntity role);
    
    /**
     * 根据ID删除角色
     */
    int deleteById(@Param("id") Long id);
    
    /**
     * 根据用户ID查找用户的所有角色
     */
    List<RoleEntity> findByUserId(@Param("userId") Long userId);
    
    /**
     * 根据角色等级查找角色
     */
    List<RoleEntity> findByLevel(@Param("level") Integer level);
}
