# 从大模型原理到 Code Space AI

最终目标：用 AgentScope Java 构建博客知识助手，能检索全部授权内容、跨文章整合答案、给出可追溯引用、调用只读业务能力，并正确处理权限、更新、撤回和无依据的问题。先覆盖公开文章，再按权限扩展。不是为了学完所有框架 API。

按每周 5～8 小时估算 14～18 周，按掌握程度调整。前八阶段用模拟数据和框架源码，后两阶段才进入真实博客。阅读源码分四层：如何调用、为何有效、代码在哪、设计如何取舍。

## 第一篇 · 大模型与 Agent 基础

### 阶段 1：从大语言模型开始（1 周）

01. 大语言模型到底是什么：Token、逐步生成、上下文窗口、训练与推理、幻觉、知识和记忆边界。
02. 脱离框架调用模型：Java HTTP 客户端、角色、请求与响应、Temperature、用量、流式协议。先模拟响应。
03. 手写多轮聊天：维护历史消息，比较传入与省略历史的差异，观察上下文增长。**Lab 01 MiniChat**。
04. 从 LLM 到 Agent：区分 Prompt、Context、Tool、Memory、RAG、Agent 与 Workflow。

验收：解释不用框架如何对话、模型为何不能直接访问博客、Agent 和普通聊天的区别。

## 第二篇 · AgentScope 核心源码

### 阶段 2：框架基础组件（1 周）

05. 整体架构：从根 POM 画 Maven 依赖关系，区分 Core、Extensions、Harness、Durable、Examples 与发布模块。
06. 第一个 ReActAgent：从 `BasicChatExample.java` 理解 builder、系统提示、模型、工具和事件入口。
07. 消息体系：`Msg`、`UserMessage`、角色、文本与多模态内容块、工具请求与结果、元数据。为什么不用 String？
08. 模型适配：追踪模型标识如何变成实例，阅读 `ModelRegistry`、`ModelCreationContext`，理解工厂、注册表和适配器。

验收：画出一条消息从示例到模型适配层的路径，指出哪些依赖可替换。

### 阶段 3：执行机制（2 周）

09. Reactor：Mono、Flux、map、flatMap、defer、订阅、block、doOnNext、异常、取消、doFinally 和 Context。
10. `Agent`、`AgentBase`、`ReActAgent`：模板方法、公共生命周期与子类扩展点。
11. 构建过程：追踪 builder 到 build，检查默认值、校验、模型、工具、中间件和状态初始化。
12. 一次 call：用断点核对 callInternal、runLifecycle、doCall、上下文准备、状态保存与资源释放的真实顺序。

验收：解释组装与订阅的区别，能定位一次调用的入口、终点和清理逻辑。

### 阶段 4：工具调用与 ReAct（1～2 周）

13. Function Calling：从原始协议观察模型如何选工具、生成参数、接收执行结果。
14. Toolkit：注解、反射、JSON Schema、参数转换、工具注册表；手写简化注册器。
15. ReAct 循环：模型决策、执行、观察、多次调用、并发、失败与迭代上限。
16. **Lab 02 MiniAgent**：不调用框架执行引擎，以模拟模型和只读工具手写循环，再对照源码。

验收：验证直接回答、工具后回答、工具失败和迭代到达上限四种路径。

### 阶段 5：上下文、记忆与状态（1 周）

17. 上下文工程：系统提示、历史、工具、外部知识和当前问题如何共享 Token 预算。
18. RuntimeContext：区分 User、Session、Thread、Run、AgentState；设计两个用户的并发隔离实验。
19. 持久化：State Store、Journal、Checkpoint、状态一致性与重启恢复。
20. 短期与长期记忆：裁剪、摘要、压缩、工具结果卸载；区分记忆与知识库。

验收：演示同会话延续、不同用户隔离和重启恢复；说明哪些内容不应进入长期记忆。

## 第三篇 · RAG 与知识增强

### 阶段 6：从零理解 RAG（2 周）

21. 比较 Prompt、微调、RAG、工具和长期记忆；说明动态博客知识的更新要求。
22. Embedding：向量、维度、余弦相似度、欧氏距离、内积、TopK、阈值。用 Java 手算并验证排序。
23. 文档分块：Document、Chunk、Metadata；比较固定、重叠、标题、语义与父子分块，保护 Markdown 代码块。
24. **Lab 03 MiniRAG**：文章分块 → 向量化 → 内存存储 → 问题检索 → 上下文 → 回答，先不使用完整 RAG 框架。

验收：能独立查看召回片段，区分没检索到与模型回答错误，并解释向量库不是 RAG 本身。

### 阶段 7：AgentScope RAG 与 Agentic RAG（2 周）

25. 从 `agentscope-java/docs/dev/zh/integration/rag/` 对照 Knowledge、SimpleKnowledge、Document、EmbeddingModel、VDBStoreBase、InMemoryStore 和 RetrieveConfig。
26. 入库：追踪 addDocuments，确认解析、分块、批量向量化、存储、标识与元数据各自所在层，处理失败。
27. 检索：追踪 retrieve；实验稠密、稀疏、BM25、混合检索、RRF、重排序、查询改写、元数据过滤。区分内置与自建能力。
28. **Lab 04 KnowledgeAgent**：对比固定检索、Agent 自主检索和受业务约束的检索；校验可见性、证据与引用。

验收：用固定问题集验证单篇、跨篇、无依据、引用、更新和删除；分别记录召回与回答质量。

## 第四篇 · 工程化与博客实战

### 阶段 8：高级框架能力（1～2 周）

29. MiddlewareBase 与 MiddlewareChain：扩展点、责任链、模型及工具拦截、耗时和 Token 统计。
30. HarnessAgent：与 ReActAgent 的关系，Workspace、Skills、长期记忆、文件系统、压缩、子智能体。判断哪些不需要。
31. 事件与流式响应：call 与 streamEvents 的结果一致性、AgentEvent、TextBlockDeltaEvent、SSE、取消和断开连接。
32. 生产设计：生命周期、并发、超时、成本、权限、日志、可观测性、测试；了解 DurableRuntime 定位。

验收：说明高级能力选用依据，验证流式结果、取消与异常清理。

### 阶段 9：博客架构设计（1 周）

33. 重新检查 code-space 实际分支与依赖，梳理正文、内容块、分类标签、身份、状态、缓存、收藏和评论。区分知识与实时业务数据。
34. 确定语料边界、解析与分块、向量模型、存储、混合检索、索引版本、增量同步和撤回策略。数据库是可见性的权威来源。
35. 比较 ReActAgent 与 HarnessAgent、固定与自主检索、单体与独立服务、普通 HTTP 与 SSE、会话存储及同步方式。不要预设旧雏形必须保留。
36. 定义对话、会话、引用、元数据、权限、前端协议与错误契约，确认方案后再实施。

验收：给出架构图、接口示例、选型依据与测试标准。确保 AI 读取不增加浏览量，用户身份由服务端确认。

### 阶段 10：博客智能体实战（2～4 周）

37. 博客知识库：全量初始化、解析分块、向量化、来源、增量更新、失效与删除。
38. 博客智能体：模型、检索与只读工具、提示词、上下文管理、会话隔离和引用。
39. Vue 交互：流式 Markdown、代码高亮、停止生成、历史会话、来源卡片与原文跳转。
40. **Lab 05 Code Space AI**：测问答准确性、召回率、引用、无依据响应、用户隔离、撤回、延迟、并发与 Token 成本。

毕业验收：用真实博客授权数据演示可追溯的跨文章问答、实时业务查询、多轮追问和撤回生效；说明失败边界与优化方向。
