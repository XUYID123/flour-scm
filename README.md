# flour-scm-server

面粉经销商智能进销存管理平台后端服务，统一提供管理端与客户端 API。

## 项目目标

- 支撑采购、库存、销售、账款、报表与智能分析
- 当前采用单体架构，优先保证业务完整、结构清晰、便于迭代
- 按模块化方式组织代码，为后续拆分和扩展预留空间

## 技术栈

- Java 17
- Spring Boot 3
- Spring Security
- JWT
- MyBatis Plus
- MySQL 8
- Redis
- RabbitMQ
- Knife4j
- Flyway

## 目录说明

- `src/main/java/com/flourscm`：后端主代码
- `src/main/resources/db/migration`：Flyway 数据库迁移脚本
- `docs`：架构、数据库、接口、部署、测试与开发文档

## 启动前准备

1. 创建本地数据库 `flour_scm`
2. 启动 MySQL、Redis、RabbitMQ
3. 根据实际环境调整 `application-dev.yml`
4. 执行 `./mvnw spring-boot:run`

## Git 分支约定

- `main`：稳定可发布版本
- `dev`：日常集成分支
- `feature/*`：功能开发分支
