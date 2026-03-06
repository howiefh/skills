# [版本号] [需求名称] 技术方案

## 核心目标

简要描述此功能或系统更新的主要目标。
*示例：实现一套安全的用户认证系统，支持邮箱/密码登录和 OAuth2（Google/GitHub）登录，以提高用户注册转化率 20%。*

## 一、需求背景与痛点分析

### 1. 需求背景与价值

- **痛点**：描述当前系统存在的问题。
  *示例：目前用户只能以访客身份访问平台，导致无法保存用户偏好，数据留存率低。*
- **目标**：描述预期的改进效果。
  *示例：建立统一的用户身份中心，支持多端数据同步，提升用户粘性。*

### 2. 需求范围

- **包含**：列出本次迭代需要实现的功能点。
  *示例：用户注册、登录、登出、密码找回、个人信息修改。*
- **不包含**：列出明确暂不实现的功能。
  *示例：第三方社交账号绑定（二期）、生物识别登录。*

## 二、用例图

```plantuml
@startuml
left to right direction
actor "用户" as user
actor "管理员" as admin

user --> (注册)
user --> (登录)
user --> (找回密码)
admin --> (用户管理)
admin --> (冻结账号)
@enduml
```

## 三、整体业务流程图

```plantuml
@startuml
actor 用户
participant "前端" as FE
participant "认证服务" as Auth
database "数据库" as DB

用户 -> FE: 点击登录
FE -> User: 展示登录框
用户 -> FE: 输入账号密码
FE -> Auth: POST /api/login
Auth -> DB: 查询用户信息
DB --> Auth: 返回用户数据
Auth -> Auth: 校验密码
alt 校验通过
    Auth -> Auth: 生成Token
    Auth --> FE: 返回Token
    FE -> 用户: 跳转首页
else 校验失败
    Auth --> FE: 返回错误提示
    FE -> 用户: 提示账号或密码错误
end
@enduml
```

## 四、C4容器图

*（可选）在此处插入 C4 容器图代码或图片描述*

## 五、表结构设计

*（可选）当有多个表且存在关联关系时，在此处插入 plantuml ER图代码*

### 5.1 用户表

```sql
CREATE TABLE IF NOT EXISTS `users` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `username` varchar(64) NOT NULL COMMENT '用户名',
  `password` varchar(128) NOT NULL COMMENT '加密密码',
  `salt` varchar(32) NOT NULL COMMENT '盐值',
  `email` varchar(128) DEFAULT NULL COMMENT '邮箱',
  `mobile` varchar(20) DEFAULT NULL COMMENT '手机号',
  `status` tinyint NOT NULL DEFAULT '1' COMMENT '状态 [0:禁用, 1:启用]',
  `created_at` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_username` (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';
```

## 六、核心流程设计

### 6.1 用户注册流程

```plantuml
@startuml
actor 用户
participant "API网关" as Gateway
participant "用户服务" as UserService

用户 -> Gateway: 提交注册信息
Gateway -> UserService: 请求创建用户
UserService -> UserService: 参数校验
UserService -> UserService: 检查用户名是否存在
alt 用户名已存在
    UserService --> Gateway: 返回错误(UserExist)
    Gateway --> 用户: 提示用户名已存在
else 用户名可用
    UserService -> UserService: 密码加密
    UserService -> Database: 插入用户记录
    Database --> UserService: 成功
    UserService --> Gateway: 注册成功
    Gateway --> 用户: 注册成功
end
@enduml
```

## 七、接口列表

### 7.1 前端接口概览

| 端 | 模块 | 接口名称 | 接口地址 |
| :--- | :--- | :--- | :--- |
| 面客 | 认证 | 用户注册 | `/api/v1/auth/register` |
| 面客 | 认证 | 用户登录 | `/api/v1/auth/login` |
| 面客 | 认证 | 发送验证码 | `/api/v1/auth/send-code` |
| 运管 | 用户 | 查询用户列表 | `/api/v1/admin/users/list` |
| 运管 | 用户 | 冻结用户 | `/api/v1/admin/users/freeze` |

### 7.2 内部/外部服务调用接口

| 接口名称 | 接口说明 | 请求参数 | 返回结果 |
| :--- | :--- | :--- | :--- |
| 短信发送接口 | 调用第三方服务发送验证码 | `mobile, code, templateId` | `success, msgId` |
| 实名认证接口 | 调用国政通进行实名核验 | `name, idCard` | `isValid, msg` |

## 八、任务拆解

| 微服务 | 模块 | 任务名称（接口/MQ/任务） | 涉及到的端 | 任务描述 | 工时 | 负责人 | 状态 |
| :--- | :--- | :--- | :--- | :--- | :--- | :--- | :--- |
| auth-service | 认证 | 注册接口 | 面客 | 实现用户注册逻辑，包含参数校验、密码加密、数据库入库。需防范恶意注册。 | 4h | 张三 | 待开发 |
| auth-service | 认证 | 登录接口 | 面客 | 校验账号密码，生成 JWT Token，记录登录日志。 | 4h | 张三 | 待开发 |
| auth-service | 认证 | 短信验证码接口 | 面客 | 集成短信服务商 SDK，实现验证码生成与缓存（Redis），设置 60s 发送间隔。 | 3h | 李四 | 待开发 |
| user-service | 管理 | 用户列表接口 | 运管 | 支持按用户名、手机号、注册时间筛选分页查询。 | 2h | 李四 | 待开发 |
| frontend | 登录页 | 登录页面开发 | 面客 | 实现登录表单 UI，对接登录接口，处理 Token 存储与路由跳转。 | 4h | 王五 | 待开发 |