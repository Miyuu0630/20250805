package org.example.ssoserver.config;

import java.time.Duration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.oauth2.server.authorization.client.RegisteredClient;
import org.springframework.security.oauth2.server.authorization.client.RegisteredClientRepository;
import org.springframework.security.oauth2.server.authorization.settings.ClientSettings;
import org.springframework.security.oauth2.server.authorization.settings.TokenSettings;

/**
 * OAuth2客户端注册仓库配置
 * 提供RegisteredClientRepository Bean
 */
@Configuration
public class RegisteredClientRepositoryConfig {

    @Bean
    public RegisteredClientRepository registeredClientRepository() {
        return new RegisteredClientRepository() {
            @Override
            public void save(RegisteredClient registeredClient) {
                // 内存存储，实际项目中可以保存到数据库
            }

            @Override
            public RegisteredClient findById(String id) {
                // 返回默认的business-app客户端
                return getDefaultClient();
            }

            @Override
            public RegisteredClient findByClientId(String clientId) {
                // 返回默认的business-app客户端
                if ("business-app".equals(clientId)) {
                    return getDefaultClient();
                }
                return null;
            }

            /**
             * 获取默认的OAuth2客户端配置
             */
            private RegisteredClient getDefaultClient() {
                return RegisteredClient.withId("1")
                    .clientId("business-app")
                    .clientSecret("$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVEFDa")
                    .clientName("业务系统")
                    .authorizationGrantType(org.springframework.security.oauth2.core.AuthorizationGrantType.AUTHORIZATION_CODE)
                    .authorizationGrantType(org.springframework.security.oauth2.core.AuthorizationGrantType.REFRESH_TOKEN)
                    .authorizationGrantType(org.springframework.security.oauth2.core.AuthorizationGrantType.CLIENT_CREDENTIALS)
                    .scope("read")
                    .scope("write")
                    .redirectUri("http://localhost:9999/login/oauth2/code/sso")
                    .redirectUri("http://127.0.0.1:9999/login/oauth2/code/sso")
                    .clientSettings(ClientSettings.builder().build())
                    .tokenSettings(TokenSettings.builder()
                        .accessTokenTimeToLive(Duration.ofHours(1))
                        .refreshTokenTimeToLive(Duration.ofDays(1))
                        .build())
                    .build();
            }
        };
    }
}
