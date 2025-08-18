-- 清空表，避免主键冲突
TRUNCATE TABLE user_account_entity_roles;
TRUNCATE TABLE user_account_entity;
TRUNCATE TABLE role_entity;

-- 插入角色数据（不指定id，自动递增）
INSERT INTO role_entity (date_created, last_modified, record_status, remarks, sort_priority, version, role_name, role_type, level) VALUES
  (NOW(), NOW(), 1, '系统管理员', 0, 1, '管理员', 'admin', 100),
  (NOW(), NOW(), 1, '个人用户', 0, 1, '个人用户', 'personal', 10),
  (NOW(), NOW(), 1, '企业用户', 0, 1, '企业用户', 'enterprise', 20),
  (NOW(), NOW(), 1, '航司用户', 0, 1, '航司用户', 'airline', 30);

-- 插入用户数据（不指定id，自动递增）
INSERT INTO user_account_entity (
  date_created, last_modified, record_status, remarks, sort_priority, version, account_open_code, address, avatar_url, birthday, city, email, failure_count, failure_time, gender, mobile, nick_name, password, province, username, register_source, status
) VALUES
  (NOW(), NOW(), 1, '管理员账号', 0, 1, NULL, NULL, NULL, NULL, NULL, 'admin@test.com', 0, NULL, 'male', '13800000001', '管理员', 'admin123', NULL, 'admin', 'admin', 1),
  (NOW(), NOW(), 1, '个人用户账号', 0, 1, NULL, NULL, NULL, NULL, NULL, 'user1@test.com', 0, NULL, 'female', '13800000002', '用户1', 'user123', NULL, 'user1', 'personal', 1),
  (NOW(), NOW(), 1, '企业用户账号', 0, 1, NULL, NULL, NULL, NULL, NULL, 'corp@test.com', 0, NULL, 'male', '13800000003', '企业', 'corp123', NULL, 'corp', 'enterprise', 1),
  (NOW(), NOW(), 1, '航司用户账号', 0, 1, NULL, NULL, NULL, NULL, NULL, 'airline@test.com', 0, NULL, 'female', '13800000004', '航司', 'airline123', NULL, 'airline', 'airline', 1);

-- 用户与角色关联（假设user和role的id都是1~4，顺序一致）
INSERT INTO user_account_entity_roles (user_id, role_id) VALUES
  (1, 1), -- admin -> 管理员
  (2, 2), -- user1 -> 个人用户
  (3, 3), -- corp -> 企业用户
  (4, 4); -- airline -> 航司用户
