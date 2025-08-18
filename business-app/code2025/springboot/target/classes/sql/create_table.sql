-- =======================================
-- 用户表
-- =======================================
CREATE TABLE user_account_entity(
                                    id BIGINT NOT NULL AUTO_INCREMENT,
                                    date_created DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
                                    last_modified DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
                                    record_status INT DEFAULT '0',
                                    remarks VARCHAR(255) DEFAULT NULL,
                                    sort_priority INT DEFAULT '0',
                                    version INT DEFAULT '0',
                                    account_open_code VARCHAR(255) DEFAULT NULL,
                                    address VARCHAR(255) DEFAULT NULL,
                                    avatar_url VARCHAR(255) DEFAULT NULL,
                                    birthday DATE DEFAULT NULL,
                                    city VARCHAR(255) DEFAULT NULL,
                                    email VARCHAR(255) DEFAULT NULL,
                                    failure_count INT DEFAULT '0',
                                    failure_time DATETIME(6) DEFAULT NULL,
                                    gender VARCHAR(255) DEFAULT NULL,
                                    mobile VARCHAR(255) DEFAULT NULL,
                                    nick_name VARCHAR(255) DEFAULT NULL,
                                    password VARCHAR(255) NOT NULL,
                                    province VARCHAR(255) DEFAULT NULL,
                                    username VARCHAR(50) NOT NULL,
                                    register_source VARCHAR(50) DEFAULT 'local' COMMENT '注册来源: local/mobile/email/third_party', -- [新增]
                                    status TINYINT DEFAULT 1 COMMENT '账号状态: 1=启用,0=停用', -- [新增]
                                    PRIMARY KEY (id),
                                    UNIQUE KEY (username),
                                    UNIQUE KEY uq_mobile (mobile) -- [新增]
) ENGINE=InnoDB;

-- =======================================
-- 角色表
-- =======================================
CREATE TABLE role_entity (
                             id BIGINT NOT NULL AUTO_INCREMENT,
                             date_created DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
                             last_modified DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
                             record_status INT DEFAULT '0',
                             remarks VARCHAR(255) DEFAULT NULL,
                             sort_priority INT DEFAULT '0',
                             version INT DEFAULT '0',
                             role_name VARCHAR(50) NOT NULL,
                             role_type VARCHAR(20) DEFAULT NULL COMMENT '角色类别: admin/personal/enterprise/airline', -- [新增]
                             level INT DEFAULT 0 COMMENT '权限等级，数值越大权限越高', -- [新增]
                             PRIMARY KEY (id),
                             UNIQUE KEY (role_name)
) ENGINE=InnoDB;

-- =======================================
-- 用户角色关联表
-- =======================================
CREATE TABLE user_account_entity_roles (
                                           user_id BIGINT NOT NULL,
                                           role_id BIGINT NOT NULL
) ENGINE=InnoDB;

-- =======================================
-- 登录历史表
-- =======================================
CREATE TABLE login_history_entity (
                                      id BIGINT NOT NULL AUTO_INCREMENT,
                                      date_created DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
                                      last_modified DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
                                      record_status INT DEFAULT '0',
                                      remarks VARCHAR(255) DEFAULT NULL,
                                      sort_priority INT DEFAULT '0',
                                      version INT DEFAULT '0',
                                      client_id VARCHAR(255) DEFAULT NULL,
                                      device VARCHAR(255) DEFAULT NULL,
                                      ip VARCHAR(255) DEFAULT NULL,
                                      username VARCHAR(40) NOT NULL,
                                      session_id VARCHAR(100) DEFAULT NULL COMMENT '会话ID', -- [新增]
                                      PRIMARY KEY (id),
                                      KEY index_username (username),
                                      INDEX idx_username_date (username, date_created) -- [新增]
) ENGINE=InnoDB;

-- =======================================
-- OAuth2 客户端表（可保留备用）
-- =======================================
CREATE TABLE oauth_client_entity (
                                     id BIGINT NOT NULL AUTO_INCREMENT,
                                     date_created DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
                                     last_modified DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
                                     record_status INT DEFAULT '0',
                                     remarks VARCHAR(255) DEFAULT NULL,
                                     sort_priority INT DEFAULT '0',
                                     version INT DEFAULT '0',
                                     access_token_validity INT DEFAULT NULL,
                                     additional_information VARCHAR(255) DEFAULT NULL,
                                     application_name VARCHAR(255) DEFAULT NULL,
                                     authorities VARCHAR(255) DEFAULT NULL,
                                     authorized_grant_types VARCHAR(255) NOT NULL,
                                     auto_approve VARCHAR(255) DEFAULT NULL,
                                     client_id VARCHAR(255) NOT NULL,
                                     client_secret VARCHAR(255) NOT NULL,
                                     expiration_date DATETIME(6) DEFAULT NULL,
                                     refresh_token_validity INT DEFAULT NULL,
                                     resource_ids VARCHAR(255) DEFAULT NULL,
                                     scope VARCHAR(255) DEFAULT NULL,
                                     web_server_redirect_uri VARCHAR(255) DEFAULT NULL,
                                     PRIMARY KEY (id),
                                     UNIQUE KEY (client_id)
) ENGINE=InnoDB;

-- =======================================
-- Scope 表
-- =======================================
CREATE TABLE scope_definition_entity (
                                         id BIGINT NOT NULL AUTO_INCREMENT,
                                         date_created DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
                                         last_modified DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
                                         record_status INT DEFAULT '0',
                                         remarks VARCHAR(255) DEFAULT NULL,
                                         sort_priority INT DEFAULT '0',
                                         version INT DEFAULT '0',
                                         definition VARCHAR(255) DEFAULT NULL,
                                         scope VARCHAR(255) DEFAULT NULL,
                                         PRIMARY KEY (id),
                                         UNIQUE KEY (scope)
) ENGINE=InnoDB;

-- =======================================
-- OAuth2 授权表
-- =======================================
CREATE TABLE oauth2_authorization_consent (
                                              registered_client_id VARCHAR(255) NOT NULL,
                                              principal_name VARCHAR(255) NOT NULL,
                                              authorities VARCHAR(1000) NOT NULL,
                                              PRIMARY KEY (registered_client_id, principal_name)
);

CREATE TABLE oauth2_authorization (
                                      id VARCHAR(255) NOT NULL,
                                      registered_client_id VARCHAR(100) NOT NULL,
                                      principal_name VARCHAR(100) NOT NULL,
                                      authorization_grant_type VARCHAR(50) NOT NULL,
                                      authorized_scopes VARCHAR(50) DEFAULT NULL,
                                      attributes VARCHAR(3000) DEFAULT NULL,
                                      state VARCHAR(100) DEFAULT NULL,
                                      authorization_code_value VARCHAR(255) DEFAULT NULL,
                                      authorization_code_issued_at TIMESTAMP DEFAULT NULL,
                                      authorization_code_expires_at TIMESTAMP DEFAULT NULL,
                                      authorization_code_metadata VARCHAR(255) DEFAULT NULL,
                                      access_token_value VARCHAR(1000) DEFAULT NULL,
                                      access_token_issued_at TIMESTAMP DEFAULT NULL,
                                      access_token_expires_at TIMESTAMP DEFAULT NULL,
                                      access_token_metadata VARCHAR(1000) DEFAULT NULL,
                                      access_token_type VARCHAR(100) DEFAULT NULL,
                                      access_token_scopes VARCHAR(100) DEFAULT NULL,
                                      refresh_token_value VARCHAR(1000) DEFAULT NULL,
                                      refresh_token_issued_at TIMESTAMP DEFAULT NULL,
                                      refresh_token_expires_at TIMESTAMP DEFAULT NULL,
                                      refresh_token_metadata VARCHAR(1000) DEFAULT NULL,
                                      oidc_id_token_value VARCHAR(500) DEFAULT NULL,
                                      oidc_id_token_issued_at TIMESTAMP DEFAULT NULL,
                                      oidc_id_token_expires_at TIMESTAMP DEFAULT NULL,
                                      oidc_id_token_metadata VARCHAR(1000) DEFAULT NULL,
                                      oidc_id_token_claims VARCHAR(1000) DEFAULT NULL,
                                      user_code_value VARCHAR(500) DEFAULT NULL,
                                      user_code_issued_at TIMESTAMP DEFAULT NULL,
                                      user_code_expires_at TIMESTAMP DEFAULT NULL,
                                      user_code_metadata VARCHAR(1000) DEFAULT NULL,
                                      device_code_value VARCHAR(500) DEFAULT NULL,
                                      device_code_issued_at TIMESTAMP DEFAULT NULL,
                                      device_code_expires_at TIMESTAMP DEFAULT NULL,
                                      device_code_metadata VARCHAR(1000) DEFAULT NULL,
                                      PRIMARY KEY (id)
);

-- =======================================
-- 第三方账号表（可保留备用）
-- =======================================
CREATE TABLE third_party_account_entity (
                                            id BIGINT NOT NULL AUTO_INCREMENT,
                                            date_created DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
                                            last_modified DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
                                            record_status INT DEFAULT '0',
                                            remarks VARCHAR(255) DEFAULT NULL,
                                            sort_priority INT DEFAULT '0',
                                            version INT DEFAULT '0',
                                            account_open_code VARCHAR(255) DEFAULT NULL,
                                            avatar_url VARCHAR(255) DEFAULT NULL,
                                            nick_name VARCHAR(255) DEFAULT NULL,
                                            third_party VARCHAR(20) DEFAULT NULL,
                                            third_party_account_id VARCHAR(100) DEFAULT NULL,
                                            PRIMARY KEY (id),
                                            UNIQUE KEY  (third_party, third_party_account_id)
) ENGINE=InnoDB;

CREATE TABLE third_party_account_entity_roles (
                                                  third_party_account_id BIGINT NOT NULL,
                                                  role_id BIGINT NOT NULL
) ENGINE=InnoDB;

-- =======================================
-- 手机验证码表（用于密码找回）
-- =======================================
CREATE TABLE sms_verification_code (
                                       id BIGINT NOT NULL AUTO_INCREMENT,
                                       mobile VARCHAR(20) NOT NULL,
                                       code VARCHAR(10) NOT NULL,
                                       expire_time DATETIME NOT NULL,
                                       used TINYINT DEFAULT 0,
                                       PRIMARY KEY (id),
                                       KEY idx_mobile (mobile)
) ENGINE=InnoDB;

-- =======================================
-- 预置角色数据
-- =======================================
INSERT INTO role_entity (role_name, role_type, level) VALUES
                                                          ('管理员', 'admin', 100),
                                                          ('个人用户', 'personal', 10),
                                                          ('企业用户', 'enterprise', 20),
                                                          ('航司用户', 'airline', 30);
