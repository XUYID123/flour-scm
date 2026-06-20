# 开发日志

## 2026-06-04

- 模块：项目脚手架初始化
- 完成内容：重建 Spring Boot 3 工程骨架，建立多环境配置、Flyway 目录和基础文档结构
- 涉及文件：`pom.xml`、`src/main/resources/application*.yml`、`docs/*`
- 接口列表：无
- 数据库变更：新增 `src/main/resources/db/migration/V1__init_schema.sql`
- 测试结果：`./mvnw.cmd test` 通过，测试环境已隔离数据库与 Flyway
- 遗留问题：尚未接入真实数据库、中间件和通用业务组件，默认 Security 仍为 Spring 自动配置
- 下一步：初始化统一返回结构、异常体系、基础实体和 RBAC 规划

## 2026-06-04

- 模块：统一返回结果 `ApiResponse`
- 完成内容：新增通用响应对象，统一 `success/code/message/data` 返回结构，并提供成功、失败静态工厂方法
- 涉及文件：`src/main/java/com/flourscm/common/result/ApiResponse.java`
- 接口列表：无
- 数据库变更：无
- 测试结果：修正 `record` 与静态工厂方法命名冲突后，`./mvnw.cmd test` 通过
- 遗留问题：错误码枚举、分页结果、全局异常处理尚未接入
- 下一步：继续实现下一个通用基础组件

## 2026-06-13

- 模块：统一分页结果 `PageResult`
- 完成内容：新增分页结果对象，统一 `total/pageNum/pageSize/records` 结构，并提供标准分页与空分页工厂方法
- 涉及文件：`src/main/java/com/flourscm/common/result/PageResult.java`
- 接口列表：无
- 数据库变更：无
- 测试结果：`./mvnw.cmd test` 通过
- 遗留问题：尚未与 MyBatis Plus 分页对象适配，错误码体系与全局异常处理仍未落地
- 下一步：继续实现下一个通用基础组件

## 2026-06-20

- 模块：后端启动问题排查与认证口径收口
- 完成内容：
  - 修复 `src/main/resources/application.yml` 顶层缩进错误，解决 YAML 解析失败
  - 修复 JWT 密钥长度不足问题，更新 `application-dev.yml` 与 `JwtProperties` 默认值
  - 在 `src/main/java/com/flourscm/security/JwtTokenProvider.java` 增加密钥长度校验
  - 修复多个源码文件中的中文乱码提示，统一认证异常文案
  - 明确认证边界：`/admin/**` 表示商家身份，`/portal/**` 表示客户身份
  - 增加 `src/main/java/com/flourscm/controller/portal/PortalAuthController.java`
  - 删除 `src/main/java/com/flourscm/controller/client/ClientAuthController.java`
  - 更新 `docs/architecture.md`、`docs/api.md`、`docs/04-login-auth-module.md`
- 涉及文件：
  - `src/main/resources/application.yml`
  - `src/main/resources/application-dev.yml`
  - `src/main/java/com/flourscm/security/JwtProperties.java`
  - `src/main/java/com/flourscm/security/JwtTokenProvider.java`
  - `src/main/java/com/flourscm/config/SecurityConfig.java`
  - `src/main/java/com/flourscm/service/AuthService.java`
  - `src/main/java/com/flourscm/service/impl/AuthServiceImpl.java`
  - `src/main/java/com/flourscm/controller/admin/AdminAuthController.java`
  - `src/main/java/com/flourscm/controller/portal/PortalAuthController.java`
  - `src/main/java/com/flourscm/dto/LoginRequestDTO.java`
  - `src/main/java/com/flourscm/common/result/ApiResponse.java`
  - `docs/architecture.md`
  - `docs/api.md`
  - `docs/04-login-auth-module.md`
- 接口列表：
  - `POST /api/admin/auth/login`
  - `GET /api/admin/auth/me`
  - `POST /api/portal/auth/login`
  - `GET /api/portal/auth/me`
- 数据库变更：无新增 Flyway，沿用已执行的认证初始化脚本
- 测试结果：
  - `./mvnw.cmd test` 通过
  - MySQL 与 Flyway 启动正常
  - 商家登录与客户登录联调通过
- 结论：本次启动失败的根因是配置错误、JWT 配置错误和端口占用，不是 Spring Security 与 Actuator 版本冲突
- 遗留问题：本地仍需注意 `8080` 端口占用；启动日志临时文件尚未清理
- 下一步：联调 `flour-scm-admin` 登录页，并清理后端仓库待提交内容