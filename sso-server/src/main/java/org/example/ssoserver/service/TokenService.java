package org.example.ssoserver.service;

import java.time.Duration;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

/**
 * Token服务类
 * 管理JWT Token的存储、验证和黑名单
 */
@Service
public class TokenService {

    @Autowired
    private StringRedisTemplate redisTemplate;

    // 内存中的Token黑名单（生产环境建议使用Redis）
    private final Map<String, Boolean> tokenBlacklist = new ConcurrentHashMap<>();

    private static final String TOKEN_PREFIX = "sso:token:";
    private static final String BLACKLIST_PREFIX = "sso:blacklist:";
    private static final Duration TOKEN_EXPIRE_TIME = Duration.ofMinutes(30);

    /**
     * 存储Token到Redis
     */
    public void storeToken(String jti, String tokenJson) {
        String key = TOKEN_PREFIX + jti;
        redisTemplate.opsForValue().set(key, tokenJson, TOKEN_EXPIRE_TIME);
    }

    /**
     * 从Redis获取Token
     */
    public String getToken(String jti) {
        String key = TOKEN_PREFIX + jti;
        return redisTemplate.opsForValue().get(key);
    }

    /**
     * 将Token加入黑名单
     */
    public void addToBlacklist(String jti) {
        String key = BLACKLIST_PREFIX + jti;
        redisTemplate.opsForValue().set(key, "blacklisted", TOKEN_EXPIRE_TIME);
        tokenBlacklist.put(jti, true);
    }

    /**
     * 检查Token是否在黑名单中
     */
    public boolean isBlacklisted(String jti) {
        // 先检查内存黑名单
        if (tokenBlacklist.containsKey(jti)) {
            return true;
        }
        
        // 再检查Redis黑名单
        String key = BLACKLIST_PREFIX + jti;
        String value = redisTemplate.opsForValue().get(key);
        if (value != null) {
            tokenBlacklist.put(jti, true); // 同步到内存
            return true;
        }
        
        return false;
    }

    /**
     * 从黑名单中移除Token
     */
    public void removeFromBlacklist(String jti) {
        String key = BLACKLIST_PREFIX + jti;
        redisTemplate.delete(key);
        tokenBlacklist.remove(jti);
    }

    /**
     * 清理过期的Token
     */
    public void cleanupExpiredTokens() {
        // 这里可以实现定期清理逻辑
        // 生产环境建议使用Redis的TTL机制自动过期
    }

    /**
     * 获取Token统计信息
     */
    public Map<String, Object> getTokenStats() {
        return Map.of(
            "active_tokens", redisTemplate.keys(TOKEN_PREFIX + "*").size(),
            "blacklisted_tokens", redisTemplate.keys(BLACKLIST_PREFIX + "*").size(),
            "memory_blacklist_size", tokenBlacklist.size()
        );
    }
}
