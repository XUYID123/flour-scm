INSERT INTO employee (username, password, real_name, phone, role_code, status, remark, deleted)
SELECT 'admin', '{noop}123456', '系统管理员', '13800000000', 'ADMIN', 1, '初始化管理员账号', 0
WHERE NOT EXISTS (
    SELECT 1 FROM employee WHERE username = 'admin'
);

INSERT INTO customer (
    customer_code,
    customer_name,
    contact_name,
    phone,
    address,
    level,
    credit_limit,
    debt_amount,
    username,
    password,
    role_code,
    status,
    remark,
    deleted
)
SELECT
    'CUST0001',
    '默认演示客户',
    '张三',
    '13900000000',
    '上海市浦东新区',
    'NORMAL',
    5000.00,
    0.00,
    'client001',
    '{noop}123456',
    'CUSTOMER',
    1,
    '初始化客户端测试账号',
    0
WHERE NOT EXISTS (
    SELECT 1 FROM customer WHERE username = 'client001'
);
