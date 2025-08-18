-- =======================================
-- SSO认证中心数据库表结构
-- 数据库名: sso_db
-- =======================================

-- =======================================
-- 用户表
-- =======================================
CREATE TABLE sso_users (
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
    register_source VARCHAR(50) DEFAULT 'local' COMMENT '注册来源: local/mobile/email/third_party',
    status TINYINT DEFAULT 1 COMMENT '账号状态: 1=启用,0=停用',
    PRIMARY KEY (id),
    UNIQUE KEY (username),
    UNIQUE KEY uq_mobile (mobile)
) ENGINE=InnoDB;

-- =======================================
-- 角色表
-- =======================================
CREATE TABLE sso_roles (
    id BIGINT NOT NULL AUTO_INCREMENT,
    date_created DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    last_modified DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    record_status INT DEFAULT '0',
    remarks VARCHAR(255) DEFAULT NULL,
    sort_priority INT DEFAULT '0',
    version INT DEFAULT '0',
    role_name VARCHAR(50) NOT NULL,
    role_type VARCHAR(20) DEFAULT NULL COMMENT '角色类别: admin/personal/enterprise/airline',
    level INT DEFAULT 0 COMMENT '权限等级，数值越大权限越高',
    PRIMARY KEY (id),
    UNIQUE KEY (role_name)
) ENGINE=InnoDB;

-- =======================================
-- 用户角色关联表
-- =======================================
CREATE TABLE sso_user_roles (
    user_id BIGINT NOT NULL,
    role_id BIGINT NOT NULL,
    PRIMARY KEY (user_id, role_id),
    FOREIGN KEY (user_id) REFERENCES sso_users(id) ON DELETE CASCADE,
    FOREIGN KEY (role_id) REFERENCES sso_roles(id) ON DELETE CASCADE
) ENGINE=InnoDB;

-- =======================================
-- OAuth2客户端表
-- =======================================
CREATE TABLE sso_oauth_clients (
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
-- 授权范围定义表
-- =======================================
CREATE TABLE sso_scope_definitions (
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
-- 登录历史表
-- =======================================
CREATE TABLE sso_login_history (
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
    session_id VARCHAR(100) DEFAULT NULL COMMENT '会话ID',
    login_type VARCHAR(20) DEFAULT 'password' COMMENT '登录类型: password/sms/oauth2',
    login_status TINYINT DEFAULT 1 COMMENT '登录状态: 1=成功,0=失败',
    PRIMARY KEY (id),
    KEY index_username (username),
    INDEX idx_username_date (username, date_created)
) ENGINE=InnoDB;

-- =======================================
-- 第三方账号表
-- =======================================
CREATE TABLE sso_third_party_accounts (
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
    third_party VARCHAR(20) DEFAULT NULL COMMENT '第三方平台: wechat/qq/alipay',
    third_party_account_id VARCHAR(100) DEFAULT NULL,
    user_id BIGINT DEFAULT NULL COMMENT '关联的SSO用户ID',
    PRIMARY KEY (id),
    UNIQUE KEY (third_party, third_party_account_id),
    FOREIGN KEY (user_id) REFERENCES sso_users(id) ON DELETE SET NULL
) ENGINE=InnoDB;

-- =======================================
-- 第三方账号角色关联表
-- =======================================
CREATE TABLE sso_third_party_account_roles (
    third_party_account_id BIGINT NOT NULL,
    role_id BIGINT NOT NULL,
    PRIMARY KEY (third_party_account_id, role_id),
    FOREIGN KEY (third_party_account_id) REFERENCES sso_third_party_accounts(id) ON DELETE CASCADE,
    FOREIGN KEY (role_id) REFERENCES sso_roles(id) ON DELETE CASCADE
) ENGINE=InnoDB;

-- =======================================
-- 手机验证码表
-- =======================================
CREATE TABLE sso_sms_verification_codes (
    id BIGINT NOT NULL AUTO_INCREMENT,
    mobile VARCHAR(20) NOT NULL,
    code VARCHAR(10) NOT NULL,
    expire_time DATETIME NOT NULL,
    used TINYINT DEFAULT 0,
    code_type VARCHAR(20) DEFAULT 'login' COMMENT '验证码类型: login/register/reset',
    PRIMARY KEY (id),
    KEY idx_mobile (mobile),
    KEY idx_mobile_type (mobile, code_type)
) ENGINE=InnoDB;

-- =======================================
-- Spring Authorization Server标准表
-- =======================================

-- OAuth2授权同意表
CREATE TABLE oauth2_authorization_consent (
    registered_client_id VARCHAR(255) NOT NULL,
    principal_name VARCHAR(255) NOT NULL,
    authorities VARCHAR(1000) NOT NULL,
    PRIMARY KEY (registered_client_id, principal_name)
);

-- OAuth2授权表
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
