# 数据库设计清单

## 1. 基础规范

所有核心业务表统一包含：

- `id`
- `create_time`
- `update_time`
- `create_user`
- `update_user`
- `deleted`
- `version`

设计约束：

- 金额字段使用 `decimal`
- 状态字段使用明确枚举值
- 时间字段使用 `datetime` 或 `timestamp`
- 核心查询字段必须建索引

## 2. 表清单

### 权限

- `employee`
- `role`
- `permission`
- `employee_role`
- `role_permission`
- `login_log`

### 客户

- `customer`
- `customer_address`
- `customer_account`

### 供应商

- `supplier`

### 商品

- `product_category`
- `product`
- `product_price_history`

### 库存

- `inventory_lot`
- `stock_movement`
- `stock_reservation`
- `stock_snapshot`

### 采购

- `purchase_order`
- `purchase_order_item`

### 销售

- `sale_order`
- `sale_order_item`
- `sale_order_cogs_alloc`

### 财务

- `payment_record`
- `payment_alloc`

### 审计与幂等

- `audit_log`
- `idempotency_record`

### Agent

- `agent_task`
- `agent_result`

## 3. 首批重点表

第二阶段开始优先落地：

1. RBAC 相关表
2. 主数据表
3. 库存核心表
4. 销售订单与收款表
