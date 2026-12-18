<!-- YUDAO-COMPATIBILITY-INTRO-BEGIN -->

Boot 2 / JDK 8 全量回归（2026-12-18）覆盖 37 个模块，修复后分批安装通过。8,825 项通过，345 项跳过。AgentNode 分别设置系统与用户提示词，补验了空缓存计数序列化、PostgreSQL 检查点及 Oracle 存储。Oracle 测试可用 `-Dtest.oracle.dataVolume` 指定已准备好的独立测试卷。

同步上游 `9e9d9b076`，开发分支依赖 Spring AI `2.1.2-jdk8-SNAPSHOT`。新增 Durable starter，Admin Start 使用同分支的 Observation 扩展。

AgentScope 原生会话需要在 RunnableConfig 中同时设置 `threadId` 和 `userId` 元数据。匿名调用按次隔离。迁移已有会话时，请用 `AgentScopeAgent.sessionId(threadId, namespace)` 计算新地址，旧的 `threadId_agentName` 不会自动迁移。

Extensions 继续使用本仓内的兼容制品 `1.1.2.2-jdk8-SNAPSHOT`。

> 版本命名：保留当前源码基线的官方版本号；共用现代制品不加 JDK 后缀，隔离维护的兼容路线添加 `jdk8` / `jdk17` / `jdk25`。开发版本使用 SNAPSHOT。JDK 路线后缀不等于最低字节码版本，框架依赖仍按 Boot 版本选择。
> 完整版本规则与预览命名见 [VERSIONING.md](VERSIONING.md)。

# yudao-spring-ai-alibaba

## 五库组合使用（开发分支，尚未发布）

Admin Core 由宿主选择日志实现，无需为 Swagger 单独指定 Logback。Nacos MSE 使用 Bouncy Castle `jdk18on` 1.87 和 GlassFish JAXB Runtime。与 Spring AI、AgentScope、LangChain4j、LangGraph4j 一起使用时，避免额外引入 `jdk15on` 或旧 JAXB 实现。Protobuf 的版本选择保持原样。

## Maven 最新发布（2026-12-18）

按宿主环境选择 `cn.iocoder.spring-ai-alibaba:spring-ai-alibaba-bom` 版本。

| 分支 | 目标环境 | 版本 | Maven 仓库 |
| --- | --- | --- | --- |
| `main` | Boot 4.2.0／JDK 17、25 | `2.1.0.2-jdk25-preview-20261218` | [Central](https://repo.maven.apache.org/maven2/cn/iocoder/spring-ai-alibaba/spring-ai-alibaba-bom/2.1.0.2-jdk25-preview-20261218/spring-ai-alibaba-bom-2.1.0.2-jdk25-preview-20261218.pom) · [阿里云](https://maven.aliyun.com/repository/public/cn/iocoder/spring-ai-alibaba/spring-ai-alibaba-bom/2.1.0.2-jdk25-preview-20261218/spring-ai-alibaba-bom-2.1.0.2-jdk25-preview-20261218.pom) |
| `main-jdk17` | Boot 3.5.15／JDK 17、25 | `2.1.0.2-jdk17-preview-20261218` | [Central](https://repo.maven.apache.org/maven2/cn/iocoder/spring-ai-alibaba/spring-ai-alibaba-bom/2.1.0.2-jdk17-preview-20261218/spring-ai-alibaba-bom-2.1.0.2-jdk17-preview-20261218.pom) · [阿里云](https://maven.aliyun.com/repository/public/cn/iocoder/spring-ai-alibaba/spring-ai-alibaba-bom/2.1.0.2-jdk17-preview-20261218/spring-ai-alibaba-bom-2.1.0.2-jdk17-preview-20261218.pom) |
| `main-jdk8` | Boot 2.7.18／JDK 8 | `2.1.0.2-jdk8-preview-20261218` | [Central](https://repo.maven.apache.org/maven2/cn/iocoder/spring-ai-alibaba/spring-ai-alibaba-bom/2.1.0.2-jdk8-preview-20261218/spring-ai-alibaba-bom-2.1.0.2-jdk8-preview-20261218.pom) · [阿里云](https://maven.aliyun.com/repository/public/cn/iocoder/spring-ai-alibaba/spring-ai-alibaba-bom/2.1.0.2-jdk8-preview-20261218/spring-ai-alibaba-bom-2.1.0.2-jdk8-preview-20261218.pom) |

主 BOM 按 Graph 核心版本发布，并管理 DashScope 等扩展的版本。

阿里云镜像可能延迟同步。如有依赖暂时无法解析，可先使用 Maven Central。

本分支的发版提交和变更见 [Git tag](https://github.com/yudaocode/yudao-spring-ai-alibaba/tree/v2.1.0.2-jdk8-preview-20261218) 与 [CHANGELOG-YUDAO.md](CHANGELOG-YUDAO.md)。

yudao-spring-ai-alibaba 是 [Spring AI Alibaba](https://github.com/alibaba/spring-ai-alibaba) 的芋道社区兼容维护版本，并非官方发布。补齐 **Spring AI 2.x** 的 API 和依赖适配，让 **Spring Boot 2.x、Spring Boot 3.x、Spring Boot 4.x** 项目选择对应兼容版本。

## 仓库与版本线

| 平台 | 仓库地址 |
| --- | --- |
| Gitee | [yudao-spring-ai-alibaba](https://gitee.com/yudaocode/yudao-spring-ai-alibaba) |
| GitHub | [yudao-spring-ai-alibaba](https://github.com/yudaocode/yudao-spring-ai-alibaba) |

| 分支 | 已验证 Spring Boot | 运行 JDK | 源码开发版本 | Maven Central |
| --- | --- | --- | --- | --- |
| [`main`](https://github.com/yudaocode/yudao-spring-ai-alibaba/tree/main) | 4.2.0 | 17+（业务消费使用25） | `1.1.2.2-jdk25-SNAPSHOT` | [2.1.0.2-jdk25-preview-20261218](https://central.sonatype.com/artifact/cn.iocoder.spring-ai-alibaba/spring-ai-alibaba-bom/2.1.0.2-jdk25-preview-20261218) |
| [`main-jdk17`](https://github.com/yudaocode/yudao-spring-ai-alibaba/tree/main-jdk17) | 3.5.15 | 17+ | `1.1.2.2-jdk17-SNAPSHOT` | [2.1.0.2-jdk17-preview-20261218](https://central.sonatype.com/artifact/cn.iocoder.spring-ai-alibaba/spring-ai-alibaba-bom/2.1.0.2-jdk17-preview-20261218) |
| [`main-jdk8`](https://github.com/yudaocode/yudao-spring-ai-alibaba/tree/main-jdk8) | 2.7.18 | 8+ | `2.1.0.2-jdk8-SNAPSHOT` | [2.1.0.2-jdk8-preview-20261218](https://central.sonatype.com/artifact/cn.iocoder.spring-ai-alibaba/spring-ai-alibaba-bom/2.1.0.2-jdk8-preview-20261218) |

版本保留上游源码基线编号，以 JDK 路线隔离 Boot 依赖；发布时追加北京时间日期，不增加同日序号。当前分支：**`main-jdk8`**。

Maven groupId 为 **`cn.iocoder.spring-ai-alibaba`**，artifactId 和 Java 包名沿用官方。同一个应用只选择一条版本线，扩展模块的版本由 BOM 管理；替换已有依赖时，也要移除对应官方 groupId 下的同类模块，避免重复类。

Boot 2 / JDK 8 兼容版 [2.1.0.2-jdk8-preview-20261218](https://central.sonatype.com/artifact/cn.iocoder.spring-ai-alibaba/spring-ai-alibaba-bom/2.1.0.2-jdk8-preview-20261218) 已发布到 Maven Central。下面的 Maven 示例直接使用发布坐标。 AgentScope starter 和 sandbox 作为可选模块暂缓发布。Admin Start 按源码提供独立应用。发布版本按 `官方版本[-jdk数字][-preview]-YYYYMMDD` 命名；共用制品省略 JDK，未发布上游基线增加 preview，无同日序号。

## 如何使用

如需构建 SNAPSHOT 源码，先安装相同版本线的 [yudao-spring-ai](https://github.com/yudaocode/yudao-spring-ai)，再使用 JDK 17.0.19+ 构建本仓库。Java 8 分支的产物可在 JDK 8 运行。AgentScope SDK 从 Maven Central 解析。

```bash
git clone -b main-jdk8 https://github.com/yudaocode/yudao-spring-ai-alibaba.git
cd yudao-spring-ai-alibaba
bash ./mvnw -DskipTests -Dmaven.javadoc.skip=true install
```

保留应用原有的 Spring Boot parent 或 BOM，导入匹配版本的 Spring AI 和 Alibaba BOM，再引入 DashScope starter：

```xml
<properties>
    <yudao-spring-ai-alibaba.version>2.1.0.2-jdk8-preview-20261218</yudao-spring-ai-alibaba.version>
</properties>
<dependencyManagement>
    <dependencies>
        <dependency>
            <groupId>cn.iocoder.spring-ai</groupId>
            <artifactId>spring-ai-bom</artifactId>
            <version>2.1.2-jdk8-preview-20261218</version>
            <type>pom</type>
            <scope>import</scope>
        </dependency>
        <dependency>
            <groupId>cn.iocoder.spring-ai-alibaba</groupId>
            <artifactId>spring-ai-alibaba-bom</artifactId>
            <version>${yudao-spring-ai-alibaba.version}</version>
            <type>pom</type>
            <scope>import</scope>
        </dependency>
    </dependencies>
</dependencyManagement>
<dependencies>
    <dependency>
        <groupId>cn.iocoder.spring-ai-alibaba</groupId>
        <artifactId>spring-ai-alibaba-starter-dashscope</artifactId>
    </dependency>
</dependencies>
```

```yaml
spring:
  ai:
    dashscope:
      api-key: ${DASHSCOPE_API_KEY}
      chat:
        options:
          model: qwen-plus
```

配置环境变量后，通过 Spring AI 的 `ChatModel` / `ChatClient.Builder` 调用；Java 导入仍为 `com.alibaba.cloud.ai.*`、`org.springframework.ai.*`。本分支提供可选 AgentScope starter 与 sandbox，均使用公开 AgentScope `2.1.2-jdk8-preview-20261218`。两个模块可从 Alibaba 源码安装，具体见 [兼容说明](COMPATIBILITY.md#runtime-sandbox-optional)。 DashScope starter 可单独使用。

需要 AgentScope 时，从源码构建本仓库并引入 `cn.iocoder.spring-ai-alibaba:spring-ai-alibaba-starter-agentscope`。它使用 `cn.iocoder.agentscope:agentscope-core:2.1.2-jdk8-preview-20261218`，通过 `AgentScopeAgent.fromBuilder(...).stateStore(store)` 接入新版状态存储；Java 包名仍沿用官方。Boot 2.7 parent 下请将 `httpclient5.version` 设为 `5.6.5`、`httpcore5.version` 设为 `5.4.4`。完整配置见 [Java 8 使用说明](https://github.com/yudaocode/yudao-agentscope-java/blob/main-jdk8/JAVA8-COMPATIBILITY.md)。

详细构建、源码基线、API 差异及当前支持边界见 [COMPATIBILITY.md](COMPATIBILITY.md)。

下方逐字保留官方项目原始 README，其中的官方 Maven 坐标和发布状态仅针对上游项目；使用本兼容版时，以本节坐标、版本线和支持范围为准。

Admin runtime DTO/JSON 工具库已接入当前版本线：在现有 Alibaba BOM 下添加 `cn.iocoder.spring-ai-alibaba:spring-ai-alibaba-admin-server-runtime`。
版本为 `2.1.0.2-jdk8-SNAPSHOT`，须先源码安装；保留 `com.alibaba.cloud.ai.studio.runtime.*` 包名。
上一检查点完整35模块构建在原生JDK8通过8590项测试，零失败/错误、286项条件跳过；三路线安装包在Boot2/JDK8、Boot3/4×JDK17/25均完成真实HTTP文本/多模态验证。
Boot4已补Jackson3转换器适配，Boot2/3继续使用Jackson2。Core类库已经纳入默认构建；Start 已纳入默认构建，本批不代表完整管理平台可部署。
依赖示例、验证命令和边界见 [Admin runtime 使用说明](spring-ai-alibaba-admin/spring-ai-alibaba-admin-server-runtime/README-COMPATIBILITY.md)。

## Admin Core / Java8 JS、Python

Core类库已纳入Boot2默认构建和BOM，现有两份兼容BOM下添加`cn.iocoder.spring-ai-alibaba:spring-ai-alibaba-admin-server-core`。
JDK8版已接入GraalJS/GraalPython22.0.0.2及JGraphT1.5.2兼容依赖；Core42项、JS/Python各3项，独立Boot2/H2/MyBatis消费4项全部通过，零跳过。
独立消费同时在macOS与Linux/Corretto8验证通过。三个Boot分支都已完成Core类库，Start 已纳入默认构建。
Python为3.8.5解释执行，不支持LLVM/原生C扩展，不代表完整Admin平台或所有第三方API路径可用。
使用方式、依赖审计限制和验证命令见[Core说明](spring-ai-alibaba-admin/spring-ai-alibaba-admin-server-core/README-COMPATIBILITY.md)、
[GraalJS说明](compatibility/graaljs/README-COMPATIBILITY.md)、[GraalPython说明](compatibility/graalpython/README-COMPATIBILITY.md)。

## Java8 图依赖（JGraphT 1.5.2）

为继续移植Admin Core，Java8分支已增加完整JGraphT1.5.2 core回迁模块，未将原依赖降为旧版。
上一检查点为35模块，native8全量8590项，零失败/错误、286条件跳过；图模块上游默认选择6621项及独立Boot2消费2项通过。
在现有Alibaba BOM下添加`cn.iocoder.spring-ai-alibaba:spring-ai-alibaba-jgrapht-compat`即可使用，包名org.jgrapht不变。
移除同一应用中的原版org.jgrapht:jgrapht-core；具体接入、许可证和排除边界见[图依赖说明](compatibility/jgrapht-core/README-COMPATIBILITY.md)。
Core/Python类库已通过独立Java8消费；Start 已纳入默认构建，完整管理平台尚待验收。

## Admin OpenAPI检查点

OpenAPI控制器/鉴权类库已加入当前版本线的默认reactor/BOM，可按需引入`cn.iocoder.spring-ai-alibaba:spring-ai-alibaba-admin-server-openapi`。
上一检查点完整35模块全量8590项，零失败/错误、286条件跳过；OpenAPI十项MVC测试及独立安装jar真实HTTP消费均通过本路线目标JVM。
三路线已验证JSON/SSE错误响应与Unicode；Boot4另修复Jackson3缺省布尔字段构造器选择。
运行 Start 的中间件配置和验证范围见下文；用法与边界见[OpenAPI说明](spring-ai-alibaba-admin/spring-ai-alibaba-admin-server-openapi/README-COMPATIBILITY.md)。

Boot2 Admin Core 的 Elasticsearch 客户端升级至 8.19.11，原生 Java 8 已验证 OpenTelemetry 搜索请求体采集。使用 Boot2 parent 时请设置 `elasticsearch.version=8.19.11`。详见 [Core 说明](spring-ai-alibaba-admin/spring-ai-alibaba-admin-server-core/README-COMPATIBILITY.md)。

## Admin Start

本路线的默认构建会生成 Admin 可执行包，运行于 Spring Boot 2.7.18 / JDK 8。使用隔离的真实 MySQL、Redis、Nacos、RocketMQ 和 Elasticsearch 复验通过，覆盖健康检查、全局配置、OpenAPI 文档和 API Key 缺失时的 401 响应。启动命令、中间件配置、测试范围见 [Admin Start 说明](spring-ai-alibaba-admin/spring-ai-alibaba-admin-server-start/README-COMPATIBILITY.md)。

当前默认构建共 36 个模块，原生 JDK8 计 8595 项测试，0 失败、0 错误、288 条件跳过。Docker 不可用时，使用 Testcontainers 的 PostgreSQL 用例按条件跳过。

## Graph Checkpoint Saver

2026-11-19 在 Docker 中用 Testcontainers 复验 `spring-ai-alibaba-graph-core`。每组执行 MySQL 7 项、PostgreSQL 11 项、Oracle 8 项和 Redis Saver 18 项，共 44 项，零失败、零错误、零跳过。容器使用 MySQL 8.0、PostgreSQL 16（pgvector 镜像）、Oracle Free 23.7 和 Valkey 8.1.2。

| 分支 | Spring Boot | 测试 JVM | 通过 |
| --- | --- | --- | ---: |
| `main-jdk8` | 2.7.18 | 1.8.0_472 | 44/44 |
| `main-jdk17` | 3.5.15 | 17.0.21 | 44/44 |
| `main-jdk17` | 3.5.15 | 25.0.3 | 44/44 |
| `main` | 4.1.2 | 17.0.21 | 44/44 |
| `main` | 4.1.2 | 25.0.3 | 44/44 |

Boot 4 的 Graph Core 测试统一使用 Boot BOM 管理的 Testcontainers 2.0.5。共享 PostgreSQL 测试依赖的 DatabaseStore 也在 JDK 17 和 25 上各通过 2 项。

Graph `DatabaseStore` 已补 MySQL 8.0、Oracle Free 23.7 的 Docker 集成测试。Boot 2 / JDK 8、Boot 3 和 Boot 4 / JDK 17 与 25 五组各通过 2 项，覆盖写入、更新、重开、查询和删除。

Boot 2.7.18 / 原生 JDK 8 补跑 `DatabaseStorePostgreSqlIntegrationTest`，使用独立的 PostgreSQL 17 Docker 容器，首次写入及覆盖更新两个用例均通过。

<!-- YUDAO-COMPATIBILITY-INTRO-END -->

---

# [Spring AI Alibaba](https://java2ai.com)

[![License](https://img.shields.io/badge/license-Apache%202-4EB1BA.svg)](https://www.apache.org/licenses/LICENSE-2.0.html)
[![CI Status](https://github.com/alibaba/spring-ai-alibaba/actions/workflows/build-and-test.yml/badge.svg?branch=main)](https://github.com/alibaba/spring-ai-alibaba/actions/workflows/build-and-test.yml)
[![Maven Central](https://img.shields.io/maven-central/v/com.alibaba.cloud.ai/spring-ai-alibaba-bom?label=Maven%20Central)](https://central.sonatype.com/artifact/com.alibaba.cloud.ai/spring-ai-alibaba-bom)
[![gitleaks badge](https://img.shields.io/badge/protected%20by-gitleaks-blue)](https://github.com/gitleaks/gitleaks)

<html>
    <h3 align="center">
      A production-ready framework for building Agentic, Workflow, and Multi-agent applications.
    </h3>
    <h3 align="center">
      <a href="https://java2ai.com/en/docs/quick-start/">Getting Started</a>,
      <a href="https://java2ai.com/en/docs/frameworks/graph-core/quick-start/" target="_blank">Graph Core</a>,
      <a href="https://docs.spring.io/spring-ai/reference/index.html" target="_blank">Spring AI</a>,
      <a href="https://github.com/alibaba/spring-ai-alibaba/tree/main/examples" target="_blank">Examples</a>.
    </h3>
</html>

## Getting Started

- [Build your first agent](https://java2ai.com/en/docs/quick-start/) with ReactAgent, a model, and tools.
- [Build a graph workflow](https://java2ai.com/en/docs/frameworks/graph-core/quick-start/) with explicit state, nodes, and routing.
- [Choose versions and dependencies](https://java2ai.com/en/docs/versions/) for Spring AI Alibaba, Extensions, Spring AI, and Spring Boot.

## Spring AI Alibaba 2.1.0.1

This release uses Spring AI 2.1.0, Spring Boot 4.2.0, Spring AI Alibaba Extensions 2.1.0.1, MCP Java SDK 2.2.0, and Nacos 3.3.0. [Release notes](https://github.com/alibaba/spring-ai-alibaba/releases/tag/v2.1.0.1)

- Reduce checkpoint size by offloading selected state keys and loading their payloads on demand. Save incremental message changes and keep reconstructable, runtime-only values out of durable state.
- Managed checkpoints support PostgreSQL, MySQL/InnoDB, Oracle, MongoDB replica sets, Redis single primary, local files, and in-memory testing. Externalization, deltas, and untracked values are opt-in per key. Blob garbage collection starts in observation mode. Redis Cluster managed checkpoints are deferred.
- Preserve saved conversations, historical branches, and paused parallel tasks. Upgraded apps can read the previously released bare-state format. During a rolling upgrade, an existing store keeps writing in the old format until operators switch it to `checkpoint-v1`. Supported fresh stores use `checkpoint-v1` by default.
- Graph workflows add durable parallel execution, historical forks and subgraph state boundaries, typed streaming events, and pluggable document retrieval with a Bailian example.
- Agent Framework adds declarative and conditional tool approval, deferred tool discovery, structured output negotiation, model and context recovery, and scoped memory with versioned preferences.

[Large checkpoints](./docs/postgres-checkpoint-operations.md) · [Rolling upgrade and migration](https://github.com/spring-ai-alibaba/website/blob/main/docs/frameworks/graph-core/core/checkpoint-rolling-upgrade.md)

## Architecture

**Agent Framework** provides `ReactAgent` and built-in patterns for composing agents. It runs on **Graph Core**, which provides state management, checkpointing, and streaming.

Use Graph Core directly when the application needs to define its own control flow, such as conditional routing, parallel branches, or nested workflows.

## Core Features

- **Multi-agent orchestration** — Compose agents with sequential, parallel, routing, loop, and supervisor patterns. [Multi-agent guide](https://java2ai.com/en/docs/frameworks/agent-framework/advanced/multi-agent/)
- **Context engineering and memory** — Manage model context, reuse conversation history, and retrieve long-term memory. [Context engineering](https://java2ai.com/en/docs/frameworks/agent-framework/advanced/context-engineering/) · [Memory](https://java2ai.com/en/docs/frameworks/agent-framework/advanced/memory/)
- **RAG** — Retrieve evidence in agent or graph workflows. [RAG guide](https://java2ai.com/en/docs/frameworks/agent-framework/advanced/rag/) · [Bailian RAG example](./examples/bailian-rag)
- **Tool permissions and human approval** — By default, ReactAgent allows tool calls, including MCP tools. Configure a policy to deny calls or require approval. [Human-in-the-loop guide](https://java2ai.com/en/docs/frameworks/agent-framework/advanced/human-in-the-loop/) · [Permission defaults and configuration](./examples/documentation#tool-permissions)
- **Checkpoints and recovery** — Continue conversations and paused workflows, or inspect earlier state. [Checkpoint guide](https://java2ai.com/en/docs/frameworks/graph-core/core/persistence/)
- **Streaming** — Stream model output, tool progress, and workflow events. [Streaming guide](https://java2ai.com/en/docs/frameworks/graph-core/core/streaming/) · [Typed events](./docs/streaming-events.md)
- **Multimodal and voice agents** — Work with images and audio, or build a real-time voice agent. [Multimodal example](./examples/multimodal) · [Voice agent example](./examples/voice-agent)
- **A2A, models, and MCP** — Connect distributed agents with Nacos and integrate model providers and tools. [A2A](https://java2ai.com/en/docs/frameworks/agent-framework/advanced/a2a/) · [DashScope models](https://java2ai.com/en/integration/chatmodels/dashScope/) · [MCP client](https://java2ai.com/en/integration/mcps/mcp-client-boot-starter-docs/)

## Documentation

- [Framework overview](https://java2ai.com/en/docs/overview/)
- [Agent Framework tutorials](https://java2ai.com/en/docs/frameworks/agent-framework/tutorials/agents/)
- [Graph Engineering with Spring AI Alibaba](./docs/graph-engineering.md) and [Lightweight RepoOps](./docs/graph-engineering-repoops-lightweight.md)
- [Spring AI concepts](https://docs.spring.io/spring-ai/reference/concepts.html) and [Session Memory migration](https://docs.spring.io/spring-ai/reference/2.1-SNAPSHOT/upgrading/session-memory.html)

## Project Structure

This project consists of several core components:

* spring-ai-alibaba-agent-framework: A multi-agent framework designed for building intelligent agents with built-in context engineering best practices.
* spring-ai-alibaba-graph-core — The graph runtime for checkpointing, streaming, and stateful workflows. Use it directly for custom control flow.
* spring-boot-starters: Starters integrating Agent Framework with Nacos to provide A2A and dynamic config features.
* examples/graphengineering: Runnable Graph Engineering examples. The current RepoOps issue workflow shows how Spring AI Alibaba Graph owns state and routing while AgentScope Java implements specialist nodes.

## Spring AI Alibaba Ecosystem
 Repository | Description | ⭐
  --- | --- | ---
| [Spring AI Alibaba Graph](https://github.com/alibaba/spring-ai-alibaba/tree/main/spring-ai-alibaba-graph-core) | A low-level orchestration framework and runtime for building, managing, and deploying long-running, stateful agents. | ![GitHub Repo stars](https://img.shields.io/github/stars/alibaba/spring-ai-alibaba?style=for-the-badge&label=)
| [Spring AI Extensions](https://github.com/spring-ai-alibaba/spring-ai-extensions) | Extended implementations for Spring AI core concepts, including DashScopeChatModel, MCP registry, etc. |  ![GitHub Repo stars](https://img.shields.io/github/stars/spring-ai-alibaba/spring-ai-extensions?style=for-the-badge&label=)
| [Spring AI Alibaba Examples](https://github.com/spring-ai-alibaba/examples) | Spring AI Alibaba Examples. |  ![GitHub Repo stars](https://img.shields.io/github/stars/spring-ai-alibaba/examples?style=for-the-badge&label=)
| [JManus](https://github.com/spring-ai-alibaba/jmanus) | A Java implementation of Manus built with Spring AI Alibaba, currently used in many applications within Alibaba Group. | ![GitHub Repo stars](https://img.shields.io/github/stars/spring-ai-alibaba/jmanus?style=for-the-badge&label=)
| [DataAgent](https://github.com/spring-ai-alibaba/dataagent) | A natural language to SQL project based on Spring AI Alibaba, enabling you to query databases directly with natural language without writing complex SQL. | ![GitHub Repo stars](https://img.shields.io/github/stars/spring-ai-alibaba/dataagent?style=for-the-badge&label=)
| [DeepResearch](https://github.com/spring-ai-alibaba/deepresearch) | Deep research workflows built with Spring AI Alibaba Graph. | ![GitHub Repo stars](https://img.shields.io/github/stars/spring-ai-alibaba/deepresearch?style=for-the-badge&label=)

## Contact Us

* Dingtalk Group (钉钉群), search `182255021470` and join.

<img src="./docs/imgs/dingding-group.png" style="width: 260px; height: auto"/>

* WeChat Group (微信公众号), scan the QR code below and follow us.

<img src="./docs/imgs/wechat-account.jpg" style="width: 260px; height: auto"/>

## Resources
* [AI-Native Application Architecture White Paper](https://developer.aliyun.com/ebook/8479): Co-authored by 40 frontline engineers and endorsed by 15 industry experts, this 200,000+ word white paper is the first comprehensive guide dedicated to the full DevOps lifecycle of AI-native applications. It systematically breaks down core concepts and key challenges, offering practical problem-solving approaches and architectural insights.


## Star History

[View star history](https://www.star-history.com/#alibaba/spring-ai-alibaba&Date)

---

<p align="center">
    Made with ❤️ by the Spring AI Alibaba Team
</p>
