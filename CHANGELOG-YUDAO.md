# 芋道兼容版变更日志

## 未发布（2026-12-19）

- 排除 Swagger Inflector 传递的 Logback，合并重复的 Swagger 注解和 URL 解析类。
- Nacos MSE 与 Admin、Tika 共用 Bouncy Castle 和 JAXB 实现。
- Boot 4.2.0、4.2.1 / JDK 25 完成五库组合验证。Nacos Starter 与 Admin Core 共 108 项测试通过。

## 2.1.0.2-jdk25-preview-20261218

- 目标环境为 Spring Boot 4.2.0 和 JDK 17、25。
- 上游提交 `9e9d9b076a46`，兼容分支提交 `d6f6247fa4a0`。
- 同批模块版本为 `1.1.2.2-jdk25-20261218`。
- 已从 Maven Central 逐一回读主 JAR 与 POM，SHA-256 均与签名清单一致。
- Boot 4 / JDK 25 全量回归（2026-12-18）默认 29 个模块分批安装通过，2,197 项通过、347 项跳过。异步工具状态测试使用独立线程池并在每项测试后关闭，保留超时及状态清理断言。校准空缓存计数序列化预期，验证 PostgreSQL 与 Oracle 存储。Oracle 测试可用 `-Dtest.oracle.dataVolume` 指定独立测试卷。

- 同步上游 `9e9d9b076`，开发分支依赖 Spring AI `2.1.2-jdk25-SNAPSHOT`。新增 Durable starter，Admin Start 使用同分支的 Observation 扩展。
- AgentScope 原生会话需要在 RunnableConfig 中同时设置 `threadId` 和 `userId` 元数据。匿名调用按次隔离。迁移已有会话时，请用 `AgentScopeAgent.sessionId(threadId, namespace)` 计算新地址，旧的 `threadId_agentName` 不会自动迁移。
- 通过 Graph、Agent、Durable 和 AgentScope 定向回归。保留上游条件跳过的用例。

## 2.1.0.2-jdk25-preview-20261202
- 目标环境为 Spring Boot 4.2.0 和 JDK 17、25。
- 同步 Graph 托管及事务检查点、升级桥接、工具权限与长期偏好记忆。
- 上游提交 `e3cf022081cf`，兼容分支提交 `bdc7fa51df18`。
- 同批模块版本为 `1.1.2.2-jdk25-20261202`。

## 2.1.0.0-jdk25-preview-20261128

- 主 BOM 按 Graph 核心版本发布，显式管理已发布的 Graph、Admin 和 extensions。

- 目标环境为 Spring Boot 4.2.0 和 JDK 17、25。
- 更新 Graph 并行流、结构化输出与 Nacos MCP。兼容跨 JDK 的二进制检查点，并保留 AgentScope 状态存储接口。
- 上游提交 `3d4fdfdc51e8`，兼容分支提交 `3c80333a08e7`。
- 同批模块版本为 `1.1.2.2-jdk25-20261128`。
