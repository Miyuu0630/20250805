# SSO架构测试指南

## 🚀 **测试环境准备**

### **1. 启动服务**
```bash
# 启动SSO认证中心
cd sso-server
mvn spring-boot:run

# 启动业务系统
cd business-app/code2025/springboot
mvn spring-boot:run

# 启动前端
cd business-app/code2025/vue
npm run dev
```

### **2. 服务端口**
- **SSO认证中心**: http://localhost:9000
- **业务系统后端**: http://localhost:9999
- **业务系统前端**: http://localhost:5173

## 🔍 **测试流程**

### **Step 1: 访问业务系统**
1. 打开浏览器访问: http://localhost:5173
2. 应该自动重定向到登录页面

### **Step 2: 测试登录流程**
1. 在登录页面输入用户名和密码
2. 点击登录按钮
3. 应该重定向到SSO认证中心: http://localhost:9000/oauth2/authorize
4. 在SSO认证中心完成认证
5. 重定向回业务系统，显示OAuth2回调处理页面
6. 最终跳转到对应的管理页面

### **Step 3: 验证Token**
1. 登录成功后，检查localStorage中的access_token
2. 调用业务系统的API，验证Token是否有效

### **Step 4: 测试登出**
1. 在业务系统中点击登出
2. 应该清除localStorage中的Token
3. 重定向到登录页面

## 🧪 **API测试**

### **1. 测试SSO认证中心API**
```bash
# 健康检查
curl http://localhost:9000/api/sync/health

# 获取用户列表
curl http://localhost:9000/api/sync/users

# 验证Token
curl -X POST http://localhost:9000/api/token/validate \
  -H "Content-Type: application/json" \
  -d '{"jti":"test-jti"}'
```

### **2. 测试业务系统API**
```bash
# 获取用户信息
curl http://localhost:9999/oauth2/userinfo \
  -H "Authorization: Bearer YOUR_ACCESS_TOKEN"

# 刷新Token
curl -X POST http://localhost:9999/oauth2/refresh \
  -H "Content-Type: application/json" \
  -d '{"refresh_token":"YOUR_REFRESH_TOKEN"}'
```

## 🔧 **常见问题排查**

### **1. 重定向循环**
- 检查OAuth2客户端配置
- 确认redirect_uri配置正确
- 检查Spring Security配置

### **2. Token验证失败**
- 检查JWT签名密钥
- 确认Token格式正确
- 验证Token是否过期

### **3. 用户信息获取失败**
- 检查数据库连接
- 确认用户表结构正确
- 验证权限配置

## 📋 **测试检查清单**

- [ ] SSO认证中心正常启动
- [ ] 业务系统正常启动
- [ ] 前端页面正常访问
- [ ] OAuth2授权流程正常
- [ ] Token交换成功
- [ ] 用户信息获取成功
- [ ] 登出功能正常
- [ ] Token黑名单功能正常

## 🎯 **成功标准**

1. **用户访问业务系统** → 自动跳转到SSO认证中心
2. **在SSO认证中心登录** → 成功认证并重定向回业务系统
3. **业务系统获取Token** → 成功获取访问令牌
4. **访问受保护资源** → 使用Token成功访问
5. **登出操作** → 清除Token并重定向到登录页

## 🚨 **注意事项**

1. 确保Redis服务正常运行
2. 检查数据库连接配置
3. 确认端口没有被其他服务占用
4. 检查防火墙设置
5. 验证SSL证书配置（如果使用HTTPS）
