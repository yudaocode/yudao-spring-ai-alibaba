# 芋道兼容版变更日志

## 2.1.0.2-jdk17-preview-20261202

- 目标环境为 Spring Boot 3.5.15 和 JDK 17、25。
- 同步 Graph 托管及事务检查点、升级桥接、工具权限与长期偏好记忆。
- 上游提交 `e3cf022081cf`，兼容分支提交 `a5282fa62b38`。
- 同批模块版本为 `1.1.2.2-jdk17-20261202`。

## 2.1.0.0-jdk17-preview-20261128

- 主 BOM 按 Graph 核心版本发布，显式管理已发布的 Graph、Admin 和 extensions。

- 目标环境为 Spring Boot 3.5.15 和 JDK 17、25。
- 更新 Graph 并行流、结构化输出与 Nacos MCP。兼容跨 JDK 的二进制检查点，并保留 AgentScope 状态存储接口。
- 上游提交 `3d4fdfdc51e8`，兼容分支提交 `51a077500dc3`。
- 同批模块版本为 `1.1.2.2-jdk17-20261128`。
