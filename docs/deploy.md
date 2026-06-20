# 部署设计

## 第一阶段目标

当前先完成部署物料清单设计，不立即落 Docker 与 Nginx 实现。

## 上线前必须具备

- `Dockerfile`
- `docker-compose.yml`
- Nginx 反向代理配置
- 生产环境配置模板
- MySQL 备份脚本
- 文件备份方案
- 日志目录映射
- 健康检查接口
- 慢 SQL 监控
- 限流与 CORS 白名单
- HTTPS 说明
