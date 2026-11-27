<!-- YUDAO-COMPATIBILITY-INTRO-BEGIN -->

源码已对齐官方 `3d4fdfdc5`，本分支依赖 Spring AI `2.1.1-jdk25-SNAPSHOT`。Boot 4.2.0／JDK 25 的 Graph Checkpoint Saver 真库测试 44 项通过。

本轮验证 Graph 执行事件、检查点、结构化输出和 Nacos／AgentScope starter。Extensions 继续使用本仓内的兼容制品 `1.1.2.2-jdk25-SNAPSHOT`。

> 版本命名：保留当前源码基线的官方版本号；共用现代制品不加 JDK 后缀，隔离维护的兼容路线添加 `jdk8` / `jdk17` / `jdk25`。开发版本使用 SNAPSHOT。JDK 路线后缀不等于最低字节码版本，框架依赖仍按 Boot 版本选择。
> 完整版本规则与预览命名见 [VERSIONING.md](VERSIONING.md)。

# yudao-spring-ai-alibaba

## Maven 最新发布（2026-11-28）

导入 `cn.iocoder.spring-ai-alibaba:spring-ai-alibaba-bom` 时按宿主选择版本。

| 分支 | 目标环境 | 版本 | Maven 仓库 |
| --- | --- | --- | --- |
| `main` | Boot 4.2.0／JDK 17、25 | `2.1.0.0-jdk25-preview-20261128` | [Central](https://repo.maven.apache.org/maven2/cn/iocoder/spring-ai-alibaba/spring-ai-alibaba-bom/2.1.0.0-jdk25-preview-20261128/spring-ai-alibaba-bom-2.1.0.0-jdk25-preview-20261128.pom) · [阿里云](https://maven.aliyun.com/repository/public/cn/iocoder/spring-ai-alibaba/spring-ai-alibaba-bom/2.1.0.0-jdk25-preview-20261128/spring-ai-alibaba-bom-2.1.0.0-jdk25-preview-20261128.pom) |
| `main-jdk17` | Boot 3.5.15／JDK 17、25 | `2.1.0.0-jdk17-preview-20261128` | [Central](https://repo.maven.apache.org/maven2/cn/iocoder/spring-ai-alibaba/spring-ai-alibaba-bom/2.1.0.0-jdk17-preview-20261128/spring-ai-alibaba-bom-2.1.0.0-jdk17-preview-20261128.pom) · [阿里云](https://maven.aliyun.com/repository/public/cn/iocoder/spring-ai-alibaba/spring-ai-alibaba-bom/2.1.0.0-jdk17-preview-20261128/spring-ai-alibaba-bom-2.1.0.0-jdk17-preview-20261128.pom) |
| `main-jdk8` | Boot 2.7.18／JDK 8 | `2.1.0.0-jdk8-preview-20261128` | [Central](https://repo.maven.apache.org/maven2/cn/iocoder/spring-ai-alibaba/spring-ai-alibaba-bom/2.1.0.0-jdk8-preview-20261128/spring-ai-alibaba-bom-2.1.0.0-jdk8-preview-20261128.pom) · [阿里云](https://maven.aliyun.com/repository/public/cn/iocoder/spring-ai-alibaba/spring-ai-alibaba-bom/2.1.0.0-jdk8-preview-20261128/spring-ai-alibaba-bom-2.1.0.0-jdk8-preview-20261128.pom) |

主 BOM 管理 Graph 和 extensions。需要单独导入扩展 BOM 时，使用 `cn.iocoder.spring-ai-alibaba:spring-ai-alibaba-extensions-bom:1.1.2.2-jdk25-20261128`。 [扩展 BOM](https://repo.maven.apache.org/maven2/cn/iocoder/spring-ai-alibaba/spring-ai-alibaba-extensions-bom/1.1.2.2-jdk25-20261128/spring-ai-alibaba-extensions-bom-1.1.2.2-jdk25-20261128.pom)

本分支的构建提交和变更记录见 [Git tag](https://github.com/yudaocode/yudao-spring-ai-alibaba/tree/v2.1.0.0-jdk25-preview-20261128) · [主 BOM tag](https://github.com/yudaocode/yudao-spring-ai-alibaba/tree/v2.1.0.0-jdk25-preview-20261128-bom) 与 [CHANGELOG-YUDAO.md](CHANGELOG-YUDAO.md)。

yudao-spring-ai-alibaba 是 [Spring AI Alibaba](https://github.com/alibaba/spring-ai-alibaba) 的芋道社区兼容维护版本，并非官方发布。补齐 **Spring AI 2.x** 的 API 和依赖适配，让 **Spring Boot 2.x、Spring Boot 3.x、Spring Boot 4.x** 项目选择对应兼容版本。

## 仓库与版本线

| 平台 | 仓库地址 |
| --- | --- |
| Gitee | [yudao-spring-ai-alibaba](https://gitee.com/yudaocode/yudao-spring-ai-alibaba) |
| GitHub | [yudao-spring-ai-alibaba](https://github.com/yudaocode/yudao-spring-ai-alibaba) |

| 分支 | 已验证 Spring Boot | 运行 JDK | 源码开发版本 | Maven Central |
| --- | --- | --- | --- | --- |
| [`main`](https://github.com/yudaocode/yudao-spring-ai-alibaba/tree/main) | 4.2.0 | 17+（业务消费使用25） | `2.1.0.0-jdk25-SNAPSHOT` | [2.1.0.0-jdk25-preview-20261128](https://central.sonatype.com/artifact/cn.iocoder.spring-ai-alibaba/spring-ai-alibaba-bom/2.1.0.0-jdk25-preview-20261128) |
| [`main-jdk17`](https://github.com/yudaocode/yudao-spring-ai-alibaba/tree/main-jdk17) | 3.5.15 | 17+ | `1.1.2.2-jdk17-SNAPSHOT` | [2.1.0.0-jdk17-preview-20261128](https://central.sonatype.com/artifact/cn.iocoder.spring-ai-alibaba/spring-ai-alibaba-bom/2.1.0.0-jdk17-preview-20261128) |
| [`main-jdk8`](https://github.com/yudaocode/yudao-spring-ai-alibaba/tree/main-jdk8) | 2.7.18 | 8+ | `1.1.2.2-jdk8-SNAPSHOT` | [2.1.0.0-jdk8-preview-20261128](https://central.sonatype.com/artifact/cn.iocoder.spring-ai-alibaba/spring-ai-alibaba-bom/2.1.0.0-jdk8-preview-20261128) |

版本保留上游源码基线编号，以 JDK 路线隔离 Boot 依赖；发布时追加北京时间日期，不增加同日序号。当前分支：**`main`**。

Maven groupId 为 **`cn.iocoder.spring-ai-alibaba`**，artifactId 和 Java 包名沿用官方。同一个应用只选择一条版本线，扩展模块的版本由 BOM 管理；替换已有依赖时，也要移除对应官方 groupId 下的同类模块，避免重复类。

Boot 4 / JDK 25 路线已发布 [2.1.0.0-jdk25-preview-20261128](https://central.sonatype.com/artifact/cn.iocoder.spring-ai-alibaba/spring-ai-alibaba-bom/2.1.0.0-jdk25-preview-20261128)，搭配 Spring AI `2.1.1-jdk25-preview-20261128`。公开制品包含 DashScope starter、Graph 和 Admin Runtime/Core。AgentScope starter、runtime-sandbox 与独立 Admin Start 可从源码构建。 发布版本按 `官方版本[-jdk数字][-preview]-YYYYMMDD` 命名；共用制品省略 JDK，未发布上游基线增加 preview，无同日序号。

## 如何使用

需要安装 `2.1.0.0-jdk25-SNAPSHOT` 时，先安装相同版本线的 [yudao-spring-ai](https://github.com/yudaocode/yudao-spring-ai)，再使用 JDK 17.0.19+ 构建本仓库。Java 8 分支同样使用 JDK 17 构建，产物供 JDK 8 运行。 默认源码构建包含 AgentScope 与 sandbox 模块，还需先安装 [yudao-agentscope-java](https://github.com/yudaocode/yudao-agentscope-java) 的对应依赖：Boot 2 选择 `main-jdk8`，Boot 3/4 选择 `main`；模块构建命令见 [COMPATIBILITY.md](COMPATIBILITY.md#runtime-sandbox-optional)。

```bash
git clone -b main https://github.com/yudaocode/yudao-spring-ai-alibaba.git
cd yudao-spring-ai-alibaba
bash ./mvnw -DskipTests -Dmaven.javadoc.skip=true install
```

保留应用原有的 Spring Boot parent 或 BOM，导入匹配版本的 Spring AI 和 Alibaba BOM，再引入 DashScope starter：

```xml
<properties>
    <yudao-spring-ai-alibaba.version>2.1.0.0-jdk25-preview-20261128</yudao-spring-ai-alibaba.version>
</properties>
<dependencyManagement>
    <dependencies>
        <dependency>
            <groupId>cn.iocoder.spring-ai</groupId>
            <artifactId>spring-ai-bom</artifactId>
            <version>2.1.1-jdk25-preview-20261128</version>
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

配置环境变量后，通过 Spring AI 的 `ChatModel` / `ChatClient.Builder` 调用；Java 导入仍为 `com.alibaba.cloud.ai.*`、`org.springframework.ai.*`。三个分支的源码均已适配可选 AgentScope starter，Boot 3/4 使用 `cn.iocoder.agentscope:agentscope-core:2.1.0-SNAPSHOT`，Boot 2 使用 `2.1.1-jdk8-SNAPSHOT`。先安装对应的 AgentScope 和 Alibaba 源码开发版，再使用同一路线的 SNAPSHOT BOM，引入 `cn.iocoder.spring-ai-alibaba:spring-ai-alibaba-starter-agentscope`。状态存储使用 `stateStore(AgentStateStore)`。详细示例见下方兼容说明。三个分支均提供可选 sandbox 模块，具体接入见兼容说明。AgentScope 集成不会成为 DashScope starter 的强制依赖。

详细构建、源码基线、API 差异及当前支持边界见 [COMPATIBILITY.md](COMPATIBILITY.md)。

下方逐字保留官方项目原始 README，其中的官方 Maven 坐标和发布状态仅针对上游项目；使用本兼容版时，以本节坐标、版本线和支持范围为准。

Admin runtime DTO/JSON 工具库已接入当前版本线：在现有 Alibaba BOM 下添加 `cn.iocoder.spring-ai-alibaba:spring-ai-alibaba-admin-server-runtime`。
发布版本为 `1.1.2.2-jdk25-20261128`。源码开发版本为 `2.1.0.0-jdk25-SNAPSHOT`。Java 包名为 `com.alibaba.cloud.ai.studio.runtime.*`。
上一检查点完整25模块构建在原生JDK17通过1913项测试，零失败/错误、288项条件跳过；三路线安装包在Boot2/JDK8、Boot3/4×JDK17/25均完成真实HTTP文本/多模态验证。
Boot4已补Jackson3转换器适配，Boot2/3继续使用Jackson2。Boot3/4 的 Core 类库已纳入默认构建；Start 已纳入默认构建。Boot2 的 Core/JS/Python 也已完成Java8类库检查点，本批不代表完整管理平台可部署。
依赖示例、验证命令和边界见 [Admin runtime 使用说明](spring-ai-alibaba-admin/spring-ai-alibaba-admin-server-runtime/README-COMPATIBILITY.md)。

## Admin Core（Boot 3 / Boot 4）

现代分支的 `spring-ai-alibaba-admin-server-core` 已加入默认 reactor 和 Alibaba BOM。
上一检查点 27 模块 clean install：1966 项，0 失败/错误，288 条件跳过；
Core 自身 42 项在 JDK17/25 均零失败/错误/跳过。
每个 JVM 另有 4 项独立安装 jar 消费测试，实际启动 Boot、H2/MyBatis、JS/Python，并验证同步/流式/向量调用的 HTTP 错误映射。

在前述 BOM 下按需添加：

```xml
<dependency>
    <groupId>cn.iocoder.spring-ai-alibaba</groupId>
    <artifactId>spring-ai-alibaba-admin-server-core</artifactId>
</dependency>
```

这是 Core 类库，不是完整 Admin 服务。检索扩展已迁入 Admin 自己的包，不再覆盖 Spring AI 官方类；
Boot4 的 Elasticsearch JSON 映射、GraalPy 标准库和 OpenAI SDK 业务错误映射已有实际回归。
Boot2 Core/JS/Python 已完成34模块、8580项原生Java8全量及macOS/Linux独立Boot2消费检查点；Start 已加入默认构建，外部后端按部署环境验证。
接入、测试和边界见 [Core 使用说明](spring-ai-alibaba-admin/spring-ai-alibaba-admin-server-core/README-COMPATIBILITY.md)。

## Admin OpenAPI检查点

OpenAPI控制器/鉴权类库已加入当前版本线的默认reactor/BOM，可按需引入`cn.iocoder.spring-ai-alibaba:spring-ai-alibaba-admin-server-openapi`。
上一检查点完整27模块全量1966项，零失败/错误、288条件跳过；OpenAPI十项MVC测试及独立安装jar真实HTTP消费均通过本路线目标JVM。
三路线已验证JSON/SSE错误响应与Unicode；Boot4另修复Jackson3缺省布尔字段构造器选择。
运行 Start 的中间件配置和验证范围见下文；用法与边界见[OpenAPI说明](spring-ai-alibaba-admin/spring-ai-alibaba-admin-server-openapi/README-COMPATIBILITY.md)。

## Admin Start

本路线的默认构建会生成 Admin 可执行包，运行于 Spring Boot 4.1.2 / JDK 17/25。使用隔离的真实 MySQL、Redis、Nacos、RocketMQ 和 Elasticsearch 复验通过，覆盖健康检查、全局配置、OpenAPI 文档和 API Key 缺失时的 401 响应。启动命令、中间件配置、测试范围见 [Admin Start 说明](spring-ai-alibaba-admin/spring-ai-alibaba-admin-server-start/README-COMPATIBILITY.md)。

当前默认构建共 28 个模块，原生 JDK17 计 1969 项测试，0 失败、0 错误、290 条件跳过。Docker 不可用时，使用 Testcontainers 的 PostgreSQL 用例按条件跳过。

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
      <a href="#getting-started">Getting Started</a>,
      <a href="https://java2ai.com/docs/frameworks/graph-core/quick-start/" target="_blank">Graph Docs</a>,
      <a href="https://docs.spring.io/spring-ai/reference/index.html" target="_blank">Spring AI</a>,
      <a href="https://github.com/alibaba/spring-ai-alibaba/tree/main/examples" target="_blank">Examples</a>.
    </h3>
</html>

## Spring AI Alibaba 2.1.0.0

This release uses Spring AI 2.1.0, Spring Boot 4.2.0, Spring AI Alibaba Extensions 2.1.0.0, MCP Java SDK 2.2.0, and Nacos 3.3.0. [Release notes](https://github.com/alibaba/spring-ai-alibaba/releases/tag/v2.1.0.0)

- ReactAgent checks tool calls against the final request and supports human approval, edited arguments, and checkpoint resume. The default per-turn limits are 40 calls per tool and 150 calls across all tools.
- Graph and Studio preserve ordered Message Parts, including reasoning, media, and tool results. The workflow LLM node can use Spring AI Session Memory, and the question classifier can use `DecisionModel` for typed routing decisions.
- The workflow MCP node and Nacos gateway support Modern MCP (2026-07-28), Streamable HTTP, and SSE.
- Extensions update Bailian chat, image, video, audio, and workspace RAG integrations. AnalyticDB, OceanBase, Alibaba OpenSearch, Tablestore, and Tair support writes and searches with precomputed vectors. [Extensions release notes](https://github.com/spring-ai-alibaba/spring-ai-extensions/releases/tag/v2.1.0.0)
- Spring AI 2.1 also adds OpenAI Responses API support, turn-aware session compaction and recall, and normalized model finish reasons. [Spring AI 2.1.0 announcement](https://spring.io/blog/2026/11/20/spring-ai-2-1-0-GA-available-now/)

## Architecture

<p align="center">
    <img src="./docs/imgs/architecture-new.png" alt="architecture" style="max-width: 740px; height: auto" />
</p>

**Spring AI Alibaba Admin** is a one-stop Agent platform that supports visualized Agent development, observability, evaluation, and MCP management, etc. It also integrates with open-source low-code platforms like Dify, enabling rapid migration from DSL to Spring AI Alibaba project.

**Spring AI Alibaba Agent Framework** is an agent development framework that can quickly develop agents with built-in **Context Engineering** and **Human In The Loop** support. For scenarios requiring more complex process control, Agent Framework offers built-in workflows like `SequentialAgent`, `ParallelAgent`, `RoutingAgent`, `LoopAgent`.

**Spring AI Alibaba Graph** serves as the underlying runtime of the Agent Framework, providing essential capabilities such as persistence, workflow orchestration, and streaming required for long-running stateful agents. Compared to the Agent Framework, users can build more flexible multi-agent workflows based on the Graph API.

## Core Features

* **[Multi-Agent Orchestration](https://github.com/alibaba/spring-ai-alibaba/tree/main/examples/multiagent-patterns)**: Compose multiple agents with built-in patterns including `SequentialAgent`, `ParallelAgent`, `RoutingAgent`, and `LoopAgent` for complex task execution.

* **[Multimodal Support](https://github.com/alibaba/spring-ai-alibaba/tree/main/examples/multimodal)**: ReactAgent with text and media input (image understanding). ReactAgent with tool based image or audio generation.

* **[Voice Agent](https://github.com/alibaba/spring-ai-alibaba/tree/main/examples/voice-agent)**: WebSocket-based real-time voice agent that supports streaming audio or text input and responds with generated audio.

* **[Context Engineering](https://java2ai.com/docs/frameworks/agent-framework/tutorials/hooks)**: Built-in best practices for context engineering policies to improve agent reliability and performance, including human-in-the-loop, context compaction, context editing, model & tool call limit, tool retry, planning, dynamic tool selection.

* **[Graph-based Workflow](https://java2ai.com/docs/frameworks/graph-core/quick-start)**: Graph based workflow runtime and api for conditional routing, nested graphs, parallel execution, and state management. Export workflows to PlantUML and Mermaid formats.

* **[Graph Engineering](./docs/graph-engineering.md)**: Compose specialized agents or deterministic steps into explicit nodes, edges, shared state, verifier nodes, and distributed A2A handoffs when a single `ReactAgent` loop is no longer enough.

* **[A2A Support](https://java2ai.com/docs/frameworks/agent-framework/advanced/a2a)**: Agent-to-Agent communication support with Nacos integration, enabling distributed agent coordination and collaboration across services.

* **[Rich Model, Tool and MCP Support](https://java2ai.com/integration/chatmodels/dashScope)**: Leveraging core concepts of Spring AI, supports multiple LLM providers (DashScope, OpenAI, etc.), tool calling, and Model Context Protocol (MCP).

* **[One-stop Agent Platform](https://java2ai.com/ecosystem/admin/quick-start)**: Build agent in a visualized way, deploy agent without code or export as a standalone java project.

<p align="center">
    <img src="./docs/imgs/saa-admin.png" alt="architecture" style="max-width: 740px; height: auto" />
</p>

## Getting Started

### Run the Chatbot

Use JDK 17 or later and a DashScope API key. The repository includes the Maven Wrapper. [Get a Bailian API key](https://bailian.console.aliyun.com/?apiKey=1&tab=api#/api)

```shell
git clone --depth=1 https://github.com/alibaba/spring-ai-alibaba.git
cd spring-ai-alibaba
export AI_DASHSCOPE_API_KEY=your-api-key
./mvnw -f examples/chatbot/pom.xml spring-boot:run
```

Open the embedded Chat UI once the application starts. [Chatbot UI](http://localhost:8080/chatui/index.html)

<p align="center">
    <img src="./docs/imgs/chatbot-chat-ui.gif" alt="Chatbot UI" style="max-width: 740px; height: auto" />
</p>

### Add Spring AI Alibaba to Your Project

Use Spring Boot 4.2.0 and import these BOMs. Add the Agent Framework and DashScope starter dependencies to build a ReactAgent with a DashScope chat model. [Chatbot example POM](./examples/chatbot/pom.xml)

```xml
<dependencyManagement>
  <dependencies>
    <dependency>
      <groupId>org.springframework.ai</groupId>
      <artifactId>spring-ai-bom</artifactId>
      <version>2.1.0</version>
      <type>pom</type>
      <scope>import</scope>
    </dependency>
    <dependency>
      <groupId>com.alibaba.cloud.ai</groupId>
      <artifactId>spring-ai-alibaba-extensions-bom</artifactId>
      <version>2.1.0.0</version>
      <type>pom</type>
      <scope>import</scope>
    </dependency>
    <dependency>
      <groupId>com.alibaba.cloud.ai</groupId>
      <artifactId>spring-ai-alibaba-bom</artifactId>
      <version>2.1.0.0</version>
      <type>pom</type>
      <scope>import</scope>
    </dependency>
  </dependencies>
</dependencyManagement>

<dependencies>
  <dependency>
    <groupId>com.alibaba.cloud.ai</groupId>
    <artifactId>spring-ai-alibaba-agent-framework</artifactId>
  </dependency>
  <dependency>
    <groupId>com.alibaba.cloud.ai</groupId>
    <artifactId>spring-ai-alibaba-starter-dashscope</artifactId>
  </dependency>
</dependencies>
```

The runnable example also includes Studio to serve the embedded Chat UI. [Chatbot agent source](./examples/chatbot/src/main/java/com/alibaba/cloud/ai/examples/chatbot/ChatbotAgent.java) · [Studio setup](./spring-ai-alibaba-studio/README.md)

## 📚 Documentation
* [Overview](https://java2ai.com/docs/overview) - High level overview of the framework
* [2.1.0.0 Getting Started](#getting-started) - Run the Chatbot or add the Maven dependencies
* [Agent Framework Tutorials](https://java2ai.com/docs/frameworks/agent-framework/tutorials/agents) - Step by step tutorials
* [Graph Core Quick Start](https://java2ai.com/docs/frameworks/graph-core/quick-start/) - Build a stateful workflow with the Graph API
* [Graph Engineering with Spring AI Alibaba](./docs/graph-engineering.md) - Positioning guide for nodes, edges, shared state, verifier nodes, A2A, and external-agent orchestration
* [Lightweight RepoOps Graph Engineering](./docs/graph-engineering-repoops-lightweight.md) - Single-application RepoOps lifecycle design using Spring AI Alibaba Graph, local agents, tools, and optional A2A
* [Graph Engineering Examples](./examples/graphengineering) - Runnable RepoOps issue workflow using Spring AI Alibaba Graph with AgentScope Java nodes
* [Spring AI Concepts](https://docs.spring.io/spring-ai/reference/concepts.html) - Models, prompts, embeddings, RAG, and tool calling
* [Session Memory migration](https://docs.spring.io/spring-ai/reference/2.1-SNAPSHOT/upgrading/session-memory.html) - Move from `ChatMemory` to Spring AI Session Memory

## Project Structure

This project consists of several core components:

* spring-ai-alibaba-agent-framework: A multi-agent framework designed for building intelligent agents with built-in context engineering best practices.
* spring-ai-alibaba-graph-core — The graph runtime for checkpointing, streaming, and stateful workflows. Use it directly for custom control flow.
* spring-ai-alibaba-admin: A one-stop Agent platform that supports visualized Agent development, observability, evaluation, and MCP management, etc.
* spring-ai-alibaba-studio: The embedded ui for quickly debugging agent in a visualized way.
* spring-boot-starters: Starters integrating Agent Framework with Nacos to provide A2A and dynamic config features.
* examples/graphengineering: Runnable Graph Engineering examples. The current RepoOps issue workflow shows how Spring AI Alibaba Graph owns state and routing while AgentScope Java implements specialist nodes.

## Spring AI Alibaba Ecosystem
 Repository | Description | ⭐
  --- | --- | ---
| [Spring AI Alibaba Graph](https://github.com/alibaba/spring-ai-alibaba/tree/main/spring-ai-alibaba-graph-core) | A low-level orchestration framework and runtime for building, managing, and deploying long-running, stateful agents. | ![GitHub Repo stars](https://img.shields.io/github/stars/alibaba/spring-ai-alibaba?style=for-the-badge&label=)
| [Spring AI Alibaba Admin](https://github.com/spring-ai-alibaba/spring-ai-alibaba-admin) |  Local visualization toolkit for the development of agent applications, supporting project management, runtime visualization, tracing, and agent evaluation. | ![GitHub Repo stars](https://img.shields.io/github/stars/spring-ai-alibaba/spring-ai-alibaba-admin?style=for-the-badge&label=)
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
