-- =======================================
-- SSO认证中心初始化数据
-- =======================================

-- =======================================
-- 初始化角色数据
-- =======================================
INSERT INTO sso_roles (role_name, role_type, level, remarks) VALUES
('超级管理员', 'admin', 100, '系统超级管理员，拥有所有权限'),
('管理员', 'admin', 90, '系统管理员，拥有大部分权限'),
('个人用户', 'personal', 10, '普通个人用户'),
('企业用户', 'enterprise', 20, '企业用户，拥有企业相关权限'),
('航司用户', 'airline', 30, '航空公司用户，拥有航司相关权限');

-- =======================================
-- 初始化管理员用户
-- 默认密码: admin123 (BCrypt加密后的值)
-- =======================================
INSERT INTO sso_users (
    username, 
    password, 
    nick_name, 
    email, 
    mobile, 
    register_source, 
    status, 
    record_status,
    remarks
) VALUES (
    'admin',
    '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVEFDa', -- admin123
    '系统管理员',
    'admin@sso.com',
    '13800138000',
    'admin',
    1,
    1,
    '系统默认管理员账户'
);

-- =======================================
-- 初始化测试用户
-- 默认密码: test123 (BCrypt加密后的值)
-- =======================================
INSERT INTO sso_users (
    username, 
    password, 
    nick_name, 
    email, 
    mobile, 
    register_source, 
    status, 
    record_status,
    remarks
) VALUES 
('test_user', '$2a$10$8.UnVuG9HHgffUDAlk8qfOuVGkqRzgVymGe07xd00DMxs.AQubh4a', '测试用户', 'test@sso.com', '13800138001', 'personal', 1, 1, '测试用个人用户'),
('enterprise_user', '$2a$10$8.UnVuG9HHgffUDAlk8qfOuVGkqRzgVymGe07xd00DMxs.AQubh4a', '企业用户', 'enterprise@sso.com', '13800138002', 'enterprise', 1, 1, '测试用企业用户'),
('airline_user', '$2a$10$8.UnVuG9HHgffUDAlk8qfOuVGkqRzgVymGe07xd00DMxs.AQubh4a', '航司用户', 'airline@sso.com', '13800138003', 'airline', 1, 1, '测试用航司用户');

-- =======================================
-- 初始化用户角色关联
-- =======================================
INSERT INTO sso_user_roles (user_id, role_id) VALUES
-- admin用户关联超级管理员角色
(1, 1),
-- test_user关联个人用户角色
(2, 3),
-- enterprise_user关联企业用户角色
(3, 4),
-- airline_user关联航司用户角色
(4, 5);

-- =======================================
-- 初始化OAuth2客户端
-- business-app客户端配置
-- =======================================
INSERT INTO sso_oauth_clients (
    client_id,
    client_secret,
    application_name,
    authorized_grant_types,
    scope,
    web_server_redirect_uri,
    access_token_validity,
    refresh_token_validity,
    auto_approve,
    authorities,
    record_status,
    remarks
) VALUES (
    'business-app',
    '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVEFDa', -- 加密后的密钥
    '业务系统',
    'authorization_code,refresh_token,client_credentials',
    'read,write',
    'http://localhost:9999/login/oauth2/code/sso-server',
    3600,
    86400,
    'true',
    'ROLE_CLIENT',
    1,
    '业务系统OAuth2客户端'
);

-- =======================================
-- 初始化授权范围定义
-- =======================================
INSERT INTO sso_scope_definitions (scope, definition, remarks) VALUES
('read', '读取权限', '允许读取数据'),
('write', '写入权限', '允许创建、修改、删除数据'),
('admin', '管理权限', '允许系统管理操作'),
('user', '用户权限', '允许用户相关操作');

-- =======================================
-- 初始化登录历史（可选）
-- =======================================
INSERT INTO sso_login_history (
    username,
    client_id,
    device,
    ip,
    login_type,
    login_status,
    record_status,
    remarks
) VALUES (
    'admin',
    'system',
    'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36',
    '127.0.0.1',
    'password',
    1,
    1,
    '系统初始化'
);
