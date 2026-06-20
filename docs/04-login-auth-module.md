# 登录认证模块设计

## 1. 业务作用

登录认证模块负责完成商家身份登录、客户身份登录、JWT 签发、当前登录人信息获取。

当前阶段目标：

- 商家员工通过用户名密码登录
- 客户通过用户名密码登录
- 登录成功后签发 JWT
- 通过 Token 获取当前登录人信息
- 为后续员工管理、客户管理、订单管理提供统一登录基础

## 2. 涉及数据表

- `employee`：商家员工登录账号
- `customer`：客户登录账号

## 3. 接口设计

### 商家身份接口

- `POST /admin/auth/login`
- `GET /admin/auth/me`
- `POST /admin/auth/logout`

说明：

- 商家 Web 管理后台调用这组接口
- 商家小程序端的轻量业务页、移动看板页也调用这组接口

### 客户身份接口

- `POST /portal/auth/login`
- `GET /portal/auth/me`
- `POST /portal/auth/logout`

说明：

- 客户在微信小程序 / H5 订货页面调用这组接口

## 4. Controller 怎么写

Controller 只做三件事：

- 接收参数
- 调用 Service
- 返回统一 `Result`

本模块拆成两个控制器：

- `AdminAuthController`
- `PortalAuthController`

这样能保证商家身份和客户身份的职责边界清晰。

## 5. Service 怎么写

`AuthService` 负责：

- 校验用户名密码
- 判断账号状态
- 生成 JWT
- 组装登录响应
- 读取当前登录用户信息

## 6. Mapper 怎么写

Mapper 使用 MyBatis Plus：

- `EmployeeMapper extends BaseMapper<Employee>`
- `CustomerMapper extends BaseMapper<Customer>`

登录查询优先使用 `LambdaQueryWrapper`，先保证简单可读。

## 7. 前端怎么调用

### 商家身份登录

请求：

```json
POST /admin/auth/login
{
  "username": "admin",
  "password": "123456"
}
```

返回：

```json
{
  "code": 200,
  "message": "操作成功",
  "data": {
    "token": "xxx",
    "tokenType": "Bearer",
    "expiresIn": 7200,
    "userId": 1,
    "username": "admin",
    "displayName": "系统管理员",
    "roleCode": "ADMIN",
    "userType": "EMPLOYEE"
  }
}
```

前端拿到 Token 后放到请求头：

```text
Authorization: Bearer xxxxxx
```

## 8. 如何测试

### 数据准备

Flyway 会初始化两个演示账号：

- 管理员：`admin / 123456`
- 客户：`client001 / 123456`

### 测试步骤

1. 启动 MySQL，并创建数据库 `flour_scm`
2. 启动项目，让 Flyway 自动执行脚本
3. 用 Postman 或 Knife4j 调用登录接口
4. 复制返回的 Token：
   - 商家身份调用 `/admin/auth/me`
   - 客户身份调用 `/portal/auth/me`
5. 验证未携带 Token 时受保护接口返回 `401`

## 9. 当前模块边界

这一版只做基础认证骨架，不做：

- 刷新 Token
- 登录日志
- 多端踢下线
- Redis Token 黑名单

先保证登录跑通，后续再迭代增强。