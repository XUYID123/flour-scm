# Flour SCM 项目 Git 开发规范

## 一、总体原则

本项目采用：

Git Flow（简化版）

分支结构：

main
dev
feature/*
hotfix/*
release/*

其中：

- `main`：生产稳定版本
- `dev`：日常开发主分支
- `feature/*`：功能开发分支
- `hotfix/*`：线上紧急修复
- `release/*`：版本发布准备

禁止直接向 `main` 提交代码。

禁止直接向 `dev` 提交大量业务代码。

所有业务开发必须通过 `feature` 分支进行。

## 二、仓库结构

项目采用三个独立仓库：

- `flour-scm-server`
- `flour-scm-admin`
- `flour-scm-portal`

各仓库独立维护：

- `main`
- `dev`
- `feature/*`

但版本号保持一致。

例如：

- `v0.5.0-stock-core`

对应：

- server `v0.5.0`
- admin `v0.5.0`
- portal `v0.5.0`

## 三、分支命名规范

功能开发：

- `feature/auth-rbac`
- `feature/product`
- `feature/customer`
- `feature/supplier`
- `feature/inventory-core`
- `feature/fifo-cost`
- `feature/order`
- `feature/payment`
- `feature/finance`
- `feature/report`
- `feature/agent`

线上修复：

- `hotfix/login-expired`
- `hotfix/token-refresh`
- `hotfix/stock-bug`

发布准备：

- `release/v1.0.0`

禁止：

- `feature/test`
- `feature/aaa`
- `feature/temp`

必须使用有业务意义的名称。

## 四、开发流程

开始开发：

```bash
git checkout dev
git pull
git checkout -b feature/xxx
```

开发完成：

```bash
git add .
git commit -m "feat: 完成商品管理模块"
git push -u origin feature/xxx
```

通过 Pull Request：

`feature/xxx` -> `dev`

禁止直接 merge `main`。

## 五、Commit 规范

必须使用 Conventional Commits。

格式：

```text
<type>: <description>
```

示例：

- `feat: 新增商品管理模块`
- `feat: 实现库存流水查询`
- `fix: 修复库存扣减异常`
- `fix: 修复Token刷新失败`
- `refactor: 重构库存服务`
- `docs: 更新接口文档`
- `style: 调整代码格式`
- `test: 新增库存模块测试`
- `build: 更新Maven依赖`
- `ci: 更新GitHub Actions`
- `chore: 初始化项目脚手架`

禁止：

- `update code`
- `修改代码`
- `fix bug`
- `提交`

必须明确说明改动内容。

## 六、Tag 规范

重要里程碑必须打 Tag。

- 脚手架：`v0.1.0-scaffold`
- RBAC：`v0.2.0-rbac`
- 主数据：`v0.3.0-master-data`
- 库存内核：`v0.5.0-stock-core`
- 订单财务：`v0.8.0-order-finance`
- Agent：`v0.9.0-agent`
- 首次上线：`v1.0.0`

创建：

```bash
git tag v1.0.0
git push origin v1.0.0
```

## 七、数据库规范

禁止直接修改数据库结构。

所有数据库变更必须：

1. 创建 Flyway 脚本
2. 放入 `db/migration`
3. 提交 Git
4. Flyway 执行
5. 验证数据库

禁止：

- 直接 `ALTER TABLE`
- 直接 `DROP TABLE`
- 直接 `CREATE TABLE`

除非这些 SQL 已经存在于 Flyway 脚本中。

## 八、Agent 行为规范

Agent 必须遵守：

1. 优先修改代码
2. 优先生成 Flyway 脚本
3. 优先提交 Git
4. 优先执行测试
5. 优先更新文档

禁止：

- 直接修改生产配置
- 直接修改生产数据库
- 直接删除历史迁移脚本
- 直接修改已执行 Flyway 文件

## 九、每次任务结束必须执行

1. `git status`
2. 单元测试
3. 构建验证
4. 更新文档
5. 提交 Commit

最终输出必须包含：

- 修改文件列表
- Commit 内容
- 是否新增 Flyway
- 是否需要前端联调
- 下一步建议