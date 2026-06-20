# API 设计说明

## 商家身份接口前缀

- `/admin/auth/**`
- `/admin/employees/**`
- `/admin/roles/**`
- `/admin/customers/**`
- `/admin/suppliers/**`
- `/admin/products/**`
- `/admin/stocks/**`
- `/admin/purchase-orders/**`
- `/admin/sale-orders/**`
- `/admin/payments/**`
- `/admin/reports/**`
- `/admin/agent/**`

说明：

- `flour-scm-admin` Web 管理后台调用这组接口
- `flour-scm-portal` 中的商家小程序页面也调用这组接口

## 客户身份接口前缀

- `/portal/auth/**`
- `/portal/products/**`
- `/portal/cart/**`
- `/portal/orders/**`
- `/portal/address/**`
- `/portal/account/**`

说明：

- 这组接口只给客户订货页面使用

## 接口规范

每个接口必须明确：

- 用途
- 请求参数
- 响应结构
- 权限要求
- 错误码
- 示例