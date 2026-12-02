# learn-sa-token
学习sa-token



### reload workspace
```
ctrl + shift + p
java: Clean Java Language Workspace
```



### 注解鉴权 —— 优雅的将鉴权与业务代码分离！
| 注解 | 校验什么 | 数据来源/前提 | 异常类型 | 实用度 |
|------|----------|--------------|----------|--------|
| @SaCheckLogin | 是否登录 | 登录过 | NotLoginException | ⭐⭐⭐⭐⭐ |
| @SaCheckPermission | 权限码 | getPermissionList() | NotPermissionException | ⭐⭐⭐⭐⭐ |
| @SaCheckRole | 角色 | getRoleList() | NotRoleException | ⭐⭐⭐⭐ |
| @SaCheckDisable | 服务是否封禁 | StpUtil.disable() | DisableServiceException | ⭐⭐⭐ |
| @SaCheckSafe | 二级认证 | StpUtil.openSafe() | NotSafeException | ⭐⭐⭐ |
| @SaCheckSign | API 签名 | 约定密钥 | NotSignException | ⭐⭐⭐ |
| @SaIgnore | 忽略一切 Sa-Token 校验 | — | — | ⭐⭐⭐⭐ |
| @SaCheckHttpBasic | Basic 认证 | 注解里写账密 | NotBasicAuthException | ⭐ |
| @SaCheckHttpDigest | Digest 认证 | 注解里写账密 | NotDigestAuthException | ⭐ |

这个表格清晰地展示了各个 Sa-Token 注解的功能、数据来源、可能抛出的异常以及实用度评级。

---

| 类型 | 绑定维度 | 获取方式 | 多端登录时 |
|------|---------|---------|-----------|
| Account-Session | 账号 ID | StpUtil.getSession() | 共享（PC/APP 同一份数据） |
| Token-Session | Token 值 | StpUtil.getTokenSession() | 隔离（每个设备独立） |
| Custom-Session | 自定义 Key | SaSessionCustomUtil.getSessionById(key) | 按 key 而定 |
