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