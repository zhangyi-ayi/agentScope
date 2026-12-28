# 学习进度

- 已完成 10 / 40 课，实验 0 / 5。第 09 课 Reactor 的 9.1 至 9.9、第 10 课的 10.1 至 10.2 均已通过。
- 当前在第二篇 · 第三阶段「执行机制」· 第 11 课 11.3 模型配置。11.1 和 11.2 已通过，待学员预测交换两个 `model(...)` 重载的调用顺序后，Agent 保存的模型实例和标识。
- 已讲：第 01 课模型基础；第 02 课 HTTP 调用、请求/响应、Temperature、usage、流式协议；第 03 课用 Java `List<Message>` 维护多轮历史、对比完整历史与仅最新消息，并观察输入文本增长。 第 04 课讲解 Prompt、Context、Tool、Memory、RAG、Agent 与 Workflow 的职责边界。 第 05 课已核对 AgentScope Java 模块边界，并从根 POM 抽取顶层模块及代表性依赖。 第 05 课已区分根 POM 聚合模块树、代表性模块代码依赖、BOM 版本管理的观察点。 第 05 课阅读 `agentscope-java/AGENTS.md` 与根 POM，梳理模块层级、职责、依赖方向及 BOM 管理边界。 第 06 课定位到 quickstart 示例，初步查看 builder、system prompt、model、Toolkit 与 streamEvents 入口。 第 06 课从 `BasicChatExample.java` 观察 ReActAgent builder、用户消息入口和流式文本事件。 第 07 课初读 AgentScope Java 的 Msg/UserMessage/ContentBlock 结构及代表性行为测试。第 09 课对比 `Mono`、`Flux`，追踪 `Model.stream()` 和 DashScope 流式/非流式实现，结合响应解析对比 `Flux.map` 与 `Flux.flatMap`。
- 已验证：第 01、02 课验收通过。第 03 课验收通过：学员正确维护并解释 user → assistant → user 的历史顺序，说明只发最新消息会丢失标题上下文；本地程序运行得到完整历史 `String.length()` 合计 48、仅最新消息 12；能说明该值是 Java UTF-16 代码单元长度，不能当作模型 prompt_tokens，模型 tokenizer 和消息格式开销会影响实际用量。代码经检查修复后 Java 17 源码模式运行通过。 第 04 课分类题通过：A–G 分别映射到 Prompt、Context、Tool、Memory、RAG、Agent、Workflow；能说明 Prompt 与 Context 有包含关系、Memory 的相关内容按需进入 Context。 第一阶段综合验收通过：学员能说明 Java HttpClient 通过 HTTP POST 调用模型并解析响应；模型只能看到应用提供的信息；Agent 系统可协调工具调用和后续处理，实际工具由应用/运行时执行。 第 05 课证据：根 POM packaging=pom，列出 7 个顶层 modules；已确认 Harness→Core、模型扩展→Core、Durable Worker→Durable Runtime 等直接依赖，并确认 BOM 通过 dependencyManagement 导入。尚待学员区分 `<modules>`、`<dependencies>` 与 `<dependencyManagement>`。 依据已核对：根 POM `<modules>` 列有 7 个顶层模块；代表性依赖为 Harness→Core、OpenAI 模型扩展→Core、Durable Worker→Durable Runtime、Paw 示例→Harness/模型/渠道扩展。根 `dependencyManagement` 导入两个 BOM；其含义待学员解释。 学员已正确解释：根 `<modules>` 表示 Reactor 聚合而非根代码依赖；导入 `agentscope-bom` 管理版本而非加入运行时；实际模块依赖声明在对应 POM 的 `<dependencies>`。 第 05 课验收通过：学员正确区分 `<modules>` 聚合、子模块 `<dependencies>` 代码依赖与 `dependencyManagement` 版本管理；写出 Harness→Core、OpenAI 模型扩展→Core、Durable Worker→Durable Runtime，并准确概括 Core、Harness、Extensions、Durable、Examples、BOM、Distribution 职责。补充区分 `agentscope-dependencies-bom`（第三方依赖版本）与 `agentscope-bom`（AgentScope 模块版本）。 第 06 课源码证据：`agentscope-examples/documentation/src/main/java/io/agentscope/examples/documentation2/quickstart/BasicChatExample.java` 第 61–67 行组装 agent；第 47–53 行检查 `DASHSCOPE_API_KEY`；第 66 行传入空 `Toolkit`，未注册具体工具；第 83 行创建 `UserMessage`，第 86 行进入 `streamEvents`，第 89–90 行打印 `TextBlockDeltaEvent` 的增量。只读核对，未运行。 第 06 课源码题通过：学员正确说明 builder 的名称、系统提示、模型和 Toolkit 配置；识别空 Toolkit 未注册工具；定位 `UserMessage` 构造、`streamEvents` 调用和 `TextBlockDeltaEvent` 增量打印（第 83、86、89–90 行）。源码仅阅读，未运行。 第 07 课源码位置已核对（不代表概念已验收）：`Msg.java:67` 保存 role、ContentBlock 列表、metadata 等；`UserMessage.java:39–71` 将 String 包成 TextBlock 或接收多个块并固定 USER；`ContentBlock.java:60` 为 sealed 类型层级；`Msg.getTextContent()` 只拼接文本块。已读相关测试源码，未运行测试。
- 7.1 已验证：学员正确区分 2 条消息与各自的 3、1 个内容块，并说明内容块列表能区分类型、保留顺序、便于扩展。
- 7.2 已验证：学员预测输出 USER，说明 `Msg` 是变量声明类型，`UserMessage` 通过 `super` 传入 `MsgRole.USER`，并正确改用 `AssistantMessage` 保存助手回复。
- 7.3 已验证：学员正确预测三行输出，说明 `getTextContent()` 按原顺序提取 `TextBlock` 的文字，用 `
` 拼接，跳过图片但不修改原列表，因此 `getContent().size()` 仍是 4。
- 7.4 已验证：学员识别 `TOOL` 和 `ToolResultBlock`，按 `call-3` 将 86 次阅读对应到《Redis 缓存实践》，指出 `call-2` 的结果尚未知；能区分模型的请求及参数与 Java 应用执行后的返回数据。
- 7.5 已验证：学员为 86 次阅读正确填写消息 ID `msg-9`、调用 ID `call-3`、消息时间 `2026-12-16 10:05:00.000` 和来源 `mock`。能说明一条消息可含多项工具结果，调用 ID 用于配对具体请求；将来源放入 `metadata` 便于独立读取和扩展，不必混入正文。

- 8.1 已验证：学员补全 `case "mock" -> new MockClient(name);`，正确区分声明类型 `Model` 和实际类型 `MockClient`，预测 `m.name()` 返回 `qwen-plus`。带教用 JShell 运行该分支，结果一致。
- 8.2 已验证：学员依次预测 `true`、`create: mock:qwen-max`、`factory`，说明第一次直接返回已注册的 `ready`，第二次未命中实例和缓存，执行匹配的工厂。能区分 `==` 的引用身份判断与可重写的 `equals()`。
- 8.3 已验证：学员正确预测 `alpha`、`beta`、`alpha` 三次解析只调用两次工厂，输出两条创建日志后为 `true`、`false`；理解相同标识第三次命中缓存。只核对源码并口头推导，未运行测试。
- 8.4 已验证：学员正确预测 `false`、`true`、`false` 和两次工厂调用。能说明在 `ENABLED`、仅标准字段且未指定 `cacheId` 时，配置对象引用不同但字段相同可得到相同指纹；同一模型标识下更换 API Key 则缓存键不同。
- 8.5 已验证：学员正确预测未设置 `stream` 时传给 DashScope Builder 的 `modelName=qwen-plus、stream=true`，显式 `stream(false)` 时为 `modelName=qwen-plus、stream=false`；能解释 `Boolean` 的 `null` 表示未设置，区别于显式 `false`。只读核对 `ModelCreationContext.java:50、103、238` 和 `DashScopeModelProvider.java:74、84、93`，未运行框架测试。
- 8.6 已验证：学员正确说明 `UserMessage` 是框架内部消息，直接序列化不符合 DashScope 请求结构；需先转换成 `DashScopeMessage`，再结合模型名和生成参数组装 `DashScopeRequest`。此前已反馈角色拼写及一条纯文本消息内两个文本块的换行拼接规则。
- 第二阶段综合验收通过：学员能从用户输入追踪到 `UserMessage` → `ReActAgent.streamEvents` → `Model.stream`（由 `DashScopeChatModel` 实现）→ `DashScopeMessage` → `DashScopeRequest` → JSON → HTTP POST。能说明直接注入实现 `Model` 的本地 `MockModel` 后，可保留 `UserMessage` 和 `ReActAgent`，无需 DashScope 的 Provider、格式化器和 HTTP 客户端。
- 9.1 已验证：学员为按 ID 查询单篇文章选择 `Mono`（0 或 1 个元素），为分段回答选择 `Flux`；能解释 `Model.stream()` 统一返回 `Flux<ChatResponse>`，关闭流式时用 `Flux.just(chatResponse)` 发出单个结果。带教用本地 Reactor 3.8.6 和已编译 `ChatResponse` 在 JShell 验证空、单元素 `Mono` 和三响应、单响应 `Flux` 的信号顺序。
- 9.2 已验证：学员能区分 `map` 保留内层 `Mono` 和 `flatMap` 展开内层信号，说明 `Mono.empty()` 与发出空字符串的差别。
- 9.3 已验证：学员正确预测计数器输出，并说明 `Mono.just` 在组装时捕获参数值，`Mono.defer` 每次订阅才调用 Supplier。
- 9.4 已验证：学员正确预测两次 `block()` 触发两次订阅，以及 `Mono.just(1).subscribe(...)` 的同步输出顺序，区分回调接收结果和阻塞取值。
- 9.5 已验证：学员预测标题日志顺序及回调次数正确，补答 ID 8 的 `onNext` 为 0 次。空完成不触发 `doOnNext`，`result=null` 中的 `null` 是 `block()` 的返回值。
- 9.6 已验证：学员准确预测 `9 error=数据库连接失败`、`8 complete`，知道 ID 9 异常终止后不会再正常完成，也不影响下一轮对 ID 8 的独立订阅。
- 9.7 已验证。学员能区分主动停止与自然完成，正确解释两段空流均未发出数据且都正常完成，最终订阅者收到 0 次 `onNext` 和 1 次 `onComplete`。
- 9.8 已验证。学员正确预测 `next=第一段 → stop → hide=CANCEL → after`，`onComplete`、`onError` 均为 0 次，`doFinally` 收到一次 `SignalType.CANCEL`。
- 9.9 已验证。学员预测 `log=A → log=B → log=未设置`，`deferContextual` 回调执行 3 次，并说明三次订阅的上下文相互独立。
- 10.1 已验证。学员正确预测 A 在 ① `call`、B 在 ② `block`，能解释 `this::doCall` 传递方法引用。实测普通调用分支在订阅后由 `flatMap` 收到消息列表时调用 `doCall`。
- 10.2 消息传递题已验证。学员正确预测 `msgs` 里是「用三句话总结文章」，并定位到 `AgentBase.executeCallBody()` 第 474 行 `.flatMap(doCallFn)`。`this::doCall` 绑定当前实例，调用参数由 `notifyPreCall` 发出的列表提供。
- 第 10 课综合验收已通过。学员正确说明应重写 `doCall(List<Msg>)` 返回固定回复，父类的 `final call(List<Msg>)` 保留公共生命周期，`this::doCall` 在订阅执行阶段通过多态调用具体子类实现。
- 11.1 已验证。学员正确预测 `true`、`摘要助手`、`标题助手`，指出 `build()` 通过副本创建对象。补充区分引用和字段：`name()` 返回 `this`，改名不改变 `b == alias`；每个 Agent 构造时保存自己的名称。
- 11.2 已验证。学员正确预测只传 `MockModel` 时构建成功、`getName()` 为 `null`，此例中的 `"ReActAgent"` 是 `defaultSessionId` 的兜底值。学员也正确说明 `agentId("blog helper")` 只赋值并返回 `this`，在 `build()` 期间由父类构造器调用 `AgentBase.normalizeAgentId()`，中间空格导致 `IllegalArgumentException`，没有进入打印语句。

## 下次从这里开始

第 11 课 11.3 模型配置。先收取并逐项反馈下方两组预测，再对照 `ReActAgent.java` 的 `Builder.model(Model)` 第 7005–7009 行、`Builder.model(String)` 第 7029–7033 行、构造器第 443–444 行、无参 getter 第 6176–6177、6186–6187 行。用本地 `MockModel` 验证并对照 `ReActAgentModelSelectionTest.java` 第 209–220 行。进入框架前先读 `agentscope-java/AGENTS.md`。只看构建，不调用 `call()`。

第 11 课 11.3 聊天练习。令 `var m = new MockModel("ok");`，在同一个 try 的资源列表中依次构建 `var a = ReActAgent.builder().model(m).model("mock:summary").build();` 和 `var b = ReActAgent.builder().model("mock:summary").model(m).build()`。分别预测 a、b 的 `(getModel(), getModelIdentity())`，用 `m` 表示原实例，说明两次配置如何影响这两个字段。

## 过往练习与源码入口

第 11 课 11.2 校验题：`var b = ReActAgent.builder().model(new MockModel("ok"));` ① `b.agentId("blog helper");` ② `try (var agent = b.build()) { System.out.println(agent.getAgentId()); }`。ID 中间有一个空格，预测执行结果；若抛异常，指出最先出错的步骤和真正校验的方法。

第 11 课 11.2 聊天练习：`try (var agent = ReActAgent.builder().model(new MockModel("ok")).build()) { System.out.println(agent.getName()); }`。只传模型，不调用 `name()`，预测 `build()` 能否成功；如果成功，`getName()` 会打印什么？

第 11 课 11.1 聊天练习：`var b = ReActAgent.builder().model(new MockModel("ok")); var alias = b.name("摘要助手");` 然后按顺序在 `try` 的资源列表中执行 `var first = b.build(); var second = alias.name("标题助手").build()`。在 `try` 中依次打印 `b == alias`、`first.getName()`、`second.getName()`。请预测三行输出，并解释第二次 `name()` 是否会影响 `first`。

第 10 课 10.2 聊天练习只看 `AgentBase.executeCallBody()` 第 473–475 行的普通调用分支。假设原始用户消息为「总结文章」，调用前的钩子替换了这条消息，`notifyPreCall` 发出的列表中只有「用三句话总结文章」。在 `ReActAgent.doCall` 第 1929 行停住时，`msgs` 里的文本是什么？哪行代码决定了传入的参数？

第 10 课 10.1 聊天练习基于 `ReActAgentNewLoopReplyTest.callResolvesToFinalAssistantMsg()` 第 207–223 行的本地模拟模型。把第 213 行在纸上拆开，先令 `Agent a = agent;`，再看 ① `Mono<Msg> reply = a.call(List.of(userMsg));` 与 ② `Msg result = reply.block();`。`AgentBase.java` 第 245 行和 `ReActAgent.java` 第 1929 行分别会在哪一步首次命中？用一句话解释 `this::doCall` 的作用。

第 09 课 9.9 聊天练习用 `Flux<String> summary = Flux.deferContextual(ctx -> { String id = ctx.getOrDefault("requestId", "未设置"); System.out.println("log=" + id); return Flux.just("第一段"); });`。用 `summary.contextWrite(ctx -> ctx.put("requestId", "A"))` 得到 `a`，同样从 `summary` 写入 `"B"` 得到 `b`。依次执行 `a.subscribe()`、`b.subscribe()`、`summary.subscribe()`。

第 09 课 9.9 的 Reactor Core 3.8.6 断点建议保留在 `reactor/core/publisher/FluxContextWrite.java` 的 `subscribeOrReturn()` 第 42 行和 `FluxDeferContextual.java` 的 `subscribe()` 第 48–50 行，便于对照每次订阅的上下文。

第 09 课 9.8 聊天练习中，`showSummary(Flux<String> summary)` 返回 `summary.doFinally(reason -> System.out.println("hide=" + reason.name())).subscribe(...)`，订阅的三个回调分别打印 `"next=" + text`、`"error"`、`"complete"`。执行 `Disposable task = showSummary(Flux.just("第一段").concatWith(Flux.never()));`，随后依次打印 `stop`、调用 `task.dispose()`、打印 `after`。

第 09 课 9.7 聊天练习：`Flux<String> summary = Flux.just("第一段").concatWith(Flux.never()).doOnCancel(() -> System.out.println("cancel"));`。用 `Disposable task = summary.subscribe(...)` 订阅，三个回调分别打印 `"next=" + text`、`"error"`、`"complete"`。随后依次打印 `stop`、调用 `task.dispose()`、打印 `after`。9.7 验收题用 `Flux.<String>empty().concatWith(Flux.empty())`，统计一次订阅中最终订阅者收到的数据信号与完成信号。

第 09 课 9.6 聊天练习：`for (int id : new int[]{9, 8})` 中，`Mono<String> query = id == 9 ? Mono.error(new IllegalStateException("数据库连接失败")) : Mono.empty();`。每轮调用一次 `query.subscribe(...)`，三个回调分别打印 `id + " next=" + title`、`id + " error=" + e.getMessage()`、`id + " complete"`。

第 09 课 9.5 聊天练习：依次遍历 ID 7、8，每轮用 `Mono.defer` 打印 `query=<id>`，7 返回 `Mono.just("Java 线程池")`，8 返回 `Mono.empty()`。对 `query.doOnNext(title -> System.out.println("log=" + title))` 调用一次 `block()`，打印 `result=<返回值>`。

第 09 课 9.2 聊天练习：`var ids = Flux.just(7, 8);`，`Function<Integer, Mono<String>> findTitle = id -> id == 7 ? Mono.just("Java") : Mono.empty();`。比较 `var a = ids.map(findTitle);` 和 `var b = ids.flatMap(findTitle);`。请写出 `a`、`b` 的完整泛型类型，各订阅一次时最外层分别收到几次 `onNext`，并说明 ID 8 对两者的影响。

源码入口：`agentscope-java/agentscope-extensions/agentscope-extensions-model/agentscope-extensions-model-dashscope/` 下的 `DashScopeChatModel.java:362` 和 `formatter/DashScopeChatFormatter.java:315`。可在 `DashScopeChatFormatterTest.testParseResponseSimpleText` 第 634 行打断点，单步查看返回类型。

已完成的本地实验在 `labs/lesson-02-model-http/ModelHttpDemo.java`：POST 请求经 `mockSend` 返回固定响应；运行验证过状态码 200、回复文本和 usage。它没有访问 `blog.invalid`。 第 03 课代码在 `labs/lesson-03-mini-chat/MiniChatDemo.java`，展示完整历史和仅最新消息的输入长度对比。

## 实验里程碑

- [ ] Lab 01 MiniChat
- [ ] Lab 02 MiniAgent
- [ ] Lab 03 MiniRAG
- [ ] Lab 04 KnowledgeAgent
- [ ] Lab 05 Code Space AI

## 学习日志

每次追加：日期｜课号与状态｜实际完成及验证依据｜实验路径｜未解决问题｜下次起点。同步更新顶部摘要。

- 2026-12-15｜第 01 课进行中｜四道概念题已作答并逐条反馈｜无实验文件｜Java 分类和证据边界待验收｜下次直接继续本页的 Java 类比练习。
- 2026-12-15｜第 01 课已验收｜五项 A–E 归类正确；判断缺少博客输入且无法访问博客数据库时不能可靠回答，理由包括外部数据不可得和模型知识不会自动更新｜无实验文件｜无｜下次从第 02 课的 HTTP 请求与响应预测题开始。
- 2026-12-15｜第 02 课进行中｜已开始第 02 课，提出 HTTP 请求与响应预测题，等待作答｜无实验代码｜请求与响应字段待验证｜下次先收取预测答案，再用模拟 JSON 对照讲解。
- 2026-12-15｜第 02 课进行中｜预测题已反馈；讲解消息角色、最小请求与响应 JSON、usage，并纠正地址位置与历史归属｜无实验代码｜待完成第二轮消息构造练习｜下次从该练习继续。
- 2026-12-15｜第 02 课进行中｜第二轮消息构造回答漏掉第一轮 user 与 assistant；能判断只发最新消息会丢失上下文，token 增长的原则正确但要先确保历史被重发｜无实验代码｜待重做消息顺序｜下次先重做练习，通过后进入不联网的 Java 模拟 HTTP。
- 2026-12-16｜第 02 课进行中｜复盘第二轮请求的消息构造与 token 用量，重新布置练习；无新增验收｜无实验代码｜待学员作答｜下次先逐条反馈，通过后进入不联网的 Java 模拟 HTTP。
- 2026-12-16｜第 02 课进行中｜按学员要求跳过消息构造题（未验收）；提供本地模拟调用骨架，带教以 Java 17 源码模式验证初始 GET 返回 405｜`labs/lesson-02-model-http/ModelHttpDemo.java`｜学员修改 POST 和读取回复待验证｜下次从 `buildRequest` 的 TODO 和运行结果继续。
- 2026-12-16｜第 02 课进行中｜学员完成 POST 请求并运行验证：状态码 200，回复内容为 `Your First Java HTTP Request`，usage 总数 23；已确认这是本地 mock，不是真实网络调用｜`labs/lesson-02-model-http/ModelHttpDemo.java`｜响应 JSON 字段尚未由 Java 代码读取；消息构造题仍未验收｜下次练习从固定响应中读取 content 和 usage 字段。
- 2026-12-16｜第 02 课进行中｜学员提交了从固定响应提取 content 与 usage 的方法；静态检查确认字段键名与当前 fixture 对应，但运行编译发现实验文件缺少 `Pattern`、`Matcher` 导入，并留有无效的 `response.body().get` 表达式，因此尚未运行验收｜`labs/lesson-02-model-http/ModelHttpDemo.java`｜需修正编译问题并核对运行输出；正则不按 JSON 层级定位，字符串转义边界待讨论｜下次补导入、删无效表达式并运行 Java 17 源码模式。
- 2026-12-16｜第 02 课进行中｜学员补充 `Matcher`、`Pattern` 导入并删除无效表达式后运行成功，输出 prompt_tokens=18、completion_tokens=5、assistant content=`Your First Java HTTP Request`、total_tokens=23；固定 mock 字段提取验收通过｜`labs/lesson-02-model-http/ModelHttpDemo.java`｜正则只按键名搜索，JSON 转义字符串的行为待确认｜下次用带转义引号的 content 预测提取结果并讨论适用范围。
- 2026-12-16｜第 02 课进行中｜学员正确预测正则遇到转义引号时会提前结束匹配并留下反斜杠；正则边界理解通过｜无代码改动｜Temperature、流式协议和第 02 课整体验收仍待完成｜下次从 Temperature 参数与固定 mock 行为开始。
- 2026-12-16｜第 02 课进行中｜学员正确指出 Temperature 应与 model、messages 同级，且当前 mock 对 0.2/0.9 返回相同固定回复与 usage；已反馈 Temperature 调节生成采样随机性，不表示想象力或知识量变化｜无代码改动｜需通过打印请求体并对比 0.2/0.9 巩固概念；流式协议和整体验收待完成｜下次修改请求体参数并运行两次。
- 2026-12-16｜第 02 课进行中｜学员分别使用 temperature=0.2 和 0.9 打印并运行请求，确认请求体参数变化而 mock 回复和 usage 不变；Temperature 参数位置与本地 mock 行为验收通过｜`labs/lesson-02-model-http/ModelHttpDemo.java`｜流式响应的事件格式、片段拼接和 `[DONE]` 仍待理解｜下次先做三段 SSE 事件的预测题。
- 2026-12-16｜第 02 课进行中｜学员正确总结 SSE 最终文本、按序拼接 `delta.content` 并维护累计文本，且识别 `[DONE]` 是非 JSON 的流结束标记；流式协议概念验收通过｜无代码改动｜第 02 课整体验收待完成｜下次做请求、响应、Temperature、mock 与 SSE 的整合复盘。
- 2026-12-16｜第 02 课已完成｜学员完成整合验收：正确说明 POST URL、请求体字段、mockSend 不发真实 HTTP、固定 200/回复/usage、Temperature 未被 mock 处理，并区分非流式 `message.content` 与 SSE `delta.content` 片段拼接｜`labs/lesson-02-model-http/ModelHttpDemo.java`｜第二轮消息构造题按学员要求跳过，未单独验收｜下次从第 03 课手写多轮聊天的历史保留与重发问题开始。
- 2026-12-16｜第 03 课进行中｜已定位到多轮聊天的第一个小目标，并提出新的虚构对话思考题，尚未收到回答｜无代码改动｜消息历史顺序、只发最新消息的后果及 token 变化待学员预测｜下次先逐条反馈，再动手维护 Java 消息列表。
- 2026-12-16｜第 03 课进行中｜学员正确预测第二轮应重发第一轮 user、assistant 与当前 user，理解省略历史会丢失标题上下文，并说明历史增加时 prompt_tokens 通常增加｜无代码改动｜Java 消息列表实现及完整/省略历史对比待完成｜下次手写 `List<Message>` 并验证第二轮角色顺序。
- 2026-12-16｜第 03 课进行中｜学员提交 `record Message` 与 `ArrayList` 代码；静态检查确认角色顺序及追加方式正确，未运行；指出占位 content 不足以验证历史上下文｜无文件改动｜用真实虚构对话内容构造完整历史/仅最新消息并比较，及 token 变化待验证｜下次先完成该对比，再继续 MiniChat 小实验。
- 2026-12-16｜第 03 课进行中｜学员报告已替换占位内容并打印完整历史与仅第二轮 user 的列表；正确说明完整历史保留标题上下文，输入变长时 prompt_tokens 通常更多｜未提供代码或具体输出，尚未独立核对｜需统计两种列表的 content 字符数，并区分字符数与精确 token 数；第 02 课 mock usage 固定｜下次实现字符数对比。
- 2026-12-16｜第 03 课进行中｜学员表示暂时不会统计列表文本长度；已给出 `for` 循环与累计变量提示，任务缩小为填写 Message 内容访问表达式｜无代码改动｜循环空位及两组长度输出待完成｜下次先检查填写的表达式，再完成打印。
- 2026-12-16｜第 03 课进行中｜学员正确补出 `m.content()`，累计表达式为 `m.content().length()`｜无代码改动，未运行｜两组列表的统计调用与输出待完成｜下次分别打印完整历史和仅最新消息的字符串长度。
- 2026-12-16｜第 03 课进行中｜按学员请求创建 `labs/lesson-03-mini-chat/MiniChatDemo.java` 骨架，提供 `Message` record、`totalContentLength` 累计方法及 `main` 中的 TODO；未运行未完成骨架｜实验路径已建立｜待补完整历史与 latest-only 列表、打印并运行｜下次在骨架的 `main` 中完成列表构造和输出。
- 2026-12-16｜第 03 课进行中｜按学员请求审查并优化 `labs/lesson-03-mini-chat/MiniChatDemo.java`：移除重复局部 record、定义 latest-only 列表、使用实际对话文本、打印角色与内容、明确统计的是 `String.length()`；Java 17 源码模式运行通过，长度输出 48 与 12｜工具捕获的中文显示乱码（JVM stdout 为 GBK，工具输出解码不一致），源码和数值检查正常｜需说明字符串长度不是精确模型 token 用量｜下次从该区别及第 03 课验收开始。
- 2026-12-16｜第 03 课已完成｜学员解释 `String.length()` 与 prompt_tokens 的区别；理解 Java 统计 UTF-16 代码单元，模型使用自身 tokenizer，消息结构也可能增加 token。结合列表对比、48/12 长度输出及代码运行，课内验收通过｜`labs/lesson-03-mini-chat/MiniChatDemo.java`｜Lab 01 MiniChat 扩展实验尚未完成，里程碑未勾选｜下次开始第 04 课「从 LLM 到 Agent」。
- 2026-12-16｜第 04 课进行中｜核对第 03 课已验收记录并开始第 04 课；提出虚构博客问答场景的概念辨析题，尚待学员作答｜无代码改动｜Prompt、Context、Tool、Memory、RAG、Agent、Workflow 的职责边界待验证｜下次先逐项反馈，再给 Java 类比。
- 2026-12-16｜第 04 课已完成｜学员正确将 A–G 映射到 Prompt、Context、Tool、Memory、RAG、Agent、Workflow，并说明 Memory 保存跨轮信息、按需选入当前 Context；已反馈 Prompt 常是 Context 的一部分，RAG 包含检索结果增强上下文并生成｜无代码改动｜第一阶段综合验收尚待完成；Lab 01 MiniChat 仍未完成｜下次完成不用框架调用、博客数据访问边界、Agent 与普通聊天区别的综合题。
- 2026-12-16｜第一阶段综合验收通过｜学员说明 Java HttpClient POST 调用与响应解析、模型仅处理应用提供的信息，并区分 Agent 工具流程与普通直接回复；补充澄清实际工具由应用/Agent 运行时执行｜无代码改动｜Lab 01 MiniChat 扩展实验未完成｜下次开始第 05 课前读取 `agentscope-java/AGENTS.md`，再梳理根 POM 模块。
- 2026-12-16｜第 05 课进行中｜已读 `agentscope-java/AGENTS.md` 并核对根 POM：顶层 packaging=pom、7 个聚合模块；对照子 POM 确认 Harness→Core、OpenAI 模型扩展→Core、Durable Worker→Runtime 等实际依赖；根 POM 有继承测试依赖并在 dependencyManagement 导入两个 BOM｜无代码改动｜学员对 modules/dependencies/dependencyManagement 的区别待验证｜下次先完成 POM 辨析题，再整理模块图。
- 2026-12-16｜第 05 课进行中｜按用户要求先重读 `agentscope-java/AGENTS.md`，再核对根 POM：packaging=pom，7 个顶层模块；检查子 POM 确认 Harness→Core、OpenAI 扩展→Core、Durable Worker→Runtime、Paw 示例→Harness/模型/渠道扩展；根 dependencyManagement 导入项目 BOM 与第三方依赖 BOM｜无代码改动，仅静态阅读 XML｜尚待学员解释 modules、dependencies、dependencyManagement 三者区别｜下次答 POM 辨析题后绘制简化模块图。
- 2026-12-16｜第 05 课进行中｜学员正确说明 `<modules>` 是 Reactor 聚合而非代码依赖、BOM import 管理版本而非加入运行时，实际模块依赖声明于相应 POM 的 `<dependencies>`｜无代码改动｜简化模块图及模块职责待验收｜下次标出三条已核对依赖方向并概括七类模块职责。
- 2026-12-16｜第 05 课已完成｜学员正确给出 Harness→Core、OpenAI 模型扩展→Core、Durable Worker→Durable Runtime，并概括模块职责；已补充区分第三方 `agentscope-dependencies-bom` 与项目模块 `agentscope-bom`｜根及代表性子 POM 已核对，无代码改动｜无课内待验收；Lab 01 MiniChat 扩展实验未完成｜下次开始第 06 课并按 `agentscope-java/AGENTS.md` 定位 `BasicChatExample.java`。
- 2026-12-16｜第 06 课进行中｜先按续课流程读 `agentscope-java/AGENTS.md`，定位并只读检查 `BasicChatExample.java`：builder 配置位于 61–67 行；空 Toolkit 无具体注册工具；输入在 83 行构造，86 行进入 `streamEvents`，89–90 行打印增量文本；源码检查发现运行依赖 `DASHSCOPE_API_KEY`，因此未运行｜`agentscope-java/agentscope-examples/documentation/src/main/java/io/agentscope/examples/documentation2/quickstart/BasicChatExample.java`｜builder 项及事件流路径待学员复述｜下次回答四个源码定位问题，不运行、不申请密钥。
- 2026-12-16｜第 06 课已完成｜学员正确说明 BasicChatExample 的 builder 配置、空 Toolkit 无实际注册工具，并定位 UserMessage、streamEvents 与 TextBlockDeltaEvent 增量输出；源码只读，未运行｜`agentscope-java/agentscope-examples/documentation/src/main/java/io/agentscope/examples/documentation2/quickstart/BasicChatExample.java`｜无课内待验收；阶段 2 总验收留到第 08 课｜下次开始第 07 课，定位 Msg/UserMessage/内容块及测试。
- 2026-12-16｜第 07 课进行中｜先读 `agentscope-java/AGENTS.md`，再定位并只读核对 Msg/UserMessage/ContentBlock/MsgRole 定义和 MsgTest、MsgSubclassesTest、RoleContentValidationTest、ContentBlockEqualityTest；确认 UserMessage(String) 包装 TextBlock、ContentBlock 为 sealed 类型、getTextContent 只拼 TextBlock｜未改源码、未运行测试｜需理解有序多模态块与纯文本提取的区别｜下次回答 text+image UserMessage 的 getContent/getTextContent 预测题。
- 2026-12-16｜第 07 课进行中｜学员反馈前一轮用类名、路径和行号堆信息，难以理解；已调整讲法为先 Java DTO 类比、每次一个概念、再核对少量对应源码｜未改源码或运行测试｜Msg 外壳、ContentBlock 类型化内容和文本提取仍待理解｜下次先说明为何消息内容建模为有序类型列表。
- 2026-12-16｜第 07 课重讲，进行中｜从 `labs/lesson-03-mini-chat/MiniChatDemo.java` 的 `Message` 和 `fullHistory` 对照单条图文消息，用 `UserMessage(String)` 和 `MsgSubclassesTest.userMessage_text` 核对纯文本也用一个块表示｜只读源码和测试，未运行｜学员尚未作答｜下次先反馈消息条数与每条内容块数。
- 2026-12-16｜第 07 课 7.1 通过，7.2 进行中｜学员正确回答 2 条消息、用户的 TextBlock/ImageBlock/ImageBlock、助手的 TextBlock，并解释类型、顺序和扩展性。从 `BasicChatExample.java:83` 讲解 `Msg` 和两个角色子类，对照 `UserMessage.java:47`、`AssistantMessage.java:45` 和 `MsgSubclassesTest` 两个角色断言｜只读源码和测试，未运行；无新增实验｜下次先反馈助手回复误用 UserMessage 的判断题。
- 2026-12-16｜第 07 课 7.2 通过，7.3 进行中｜学员准确说明角色的构造来源并改用 AssistantMessage。沿用架构图消息，对照 `Msg.java:327`、`Msg.java:569` 和 `MsgTest.java:131` 的混合内容测试，讲解完整内容列表与文本提取｜只读源码和测试，未运行；无新增实验｜下次先反馈先读文字再数内容块的输出预测题。
- 2026-12-16｜第 07 课 7.3 通过｜学员预测控制台依次输出「请对比下面两张架构图。」「重点看部署方式。」「4」，并解释文本按序换行拼接、图片被跳过且原列表不变｜口头推导，未运行测试，无新增实验｜本次仅更新记录；下次从 7.4 工具请求与结果开始。
- 2026-12-16｜第 07 课 7.4 进行中｜用《Java 线程池实践》模拟查询 128 次阅读，对照 `AssistantMessage` 中的 `ToolUseBlock` 和 `ToolResultMessage` 中的 `ToolResultBlock`，说明调用 ID 的作用｜只读核对 `ToolUseBlock.java:83`、`ToolResultMessage.java:39` 和 `MsgSubclassesTest.java:93、127`；未运行测试、未访问博客，无新增实验｜待学员回答两次同名工具调用的结果配对题。
- 2026-12-16｜第 07 课 7.4 通过，7.5 进行中｜学员正确区分工具请求和实际结果，按调用 ID 配对并识别尚未返回的查询。用一条消息携带两项结果讲解消息 ID、时间戳、元数据及调用 ID｜只读核对 `Msg.java:300、336、345`、`ToolResultMessage.java:122` 和 `MsgSubclassesTest.java:283`；未运行测试，无新增实验｜下次先反馈 86 次阅读的日志题。
- 2026-12-16｜第 07 课已完成，7.1 至 7.5 全部通过｜学员正确填写 86 次阅读的四个日志字段，解释消息与工具调用的标识范围，以及元数据与正文分离的用途。已复盘角色、内容块、文本提取、工具配对与消息附加信息｜概念与代码推导验收，未运行框架测试，无新增实验｜本课无待验收项，阶段 2 综合验收待第 08 课后进行｜下次从第 08 课模型标识如何对应到实例开始。
- 2026-12-17｜第 08 课 8.1 进行中｜从 Java 简单工厂对照 `BasicChatExample.java:65`：`ReActAgent.java:7030` 保存标识，运行时 `getModel` 第 6227 行交给注册表。首次创建且无自定义匹配时，`ModelRegistry.java:508` 调用提供方，`DashScopeModelProvider.java:75` 提取模型名，第 93 行调用构建器，`DashScopeChatModel.java:864` 创建对象。只读核对 `DashScopeModelProviderTest.java:76` 及类型和名称断言，未运行框架测试｜带教在本地 JShell 运行教学版工厂，两个标识分别得到 `DashClient: qwen-plus` 和 `DashClient: qwen-max`；无新增实验文件，未调用模型服务｜学员对实现类和构造参数的区分待验收｜下次先反馈 `mock:qwen-plus` 分支和 `m.name()` 预测。
- 2026-12-17｜第 08 课 8.1 通过，8.2 进行中｜学员正确补全模拟工厂分支、区分声明类型与实际类型并预测模型名。带教在 JShell 实测 `MockClient` 和 `qwen-plus`。对照 `ModelRegistry.java:405、505` 与 `ModelRegistryTest.java:75` 讲解现成实例和创建规则｜JShell 临时示例，无新增实验文件；未运行框架测试｜两次解析的输出顺序及工厂执行时机待验收｜下次先反馈 `mock:qwen-plus` 和 `mock:qwen-max` 的输出预测。
- 2026-12-17｜第 08 课 8.2 通过，8.3 预测题待答｜学员正确解释已注册实例优先、工厂执行时机及 `==` 的用途。只读核对 `ModelRegistry.java:405、505`、`ModelRegistryTest.java:75、116`，从 `assertSame` 引出重复解析问题｜无新增实验文件，未运行框架测试｜实例缓存与注册实例的区别待验收｜下次先反馈 `alpha → beta → alpha` 的输出与工厂执行次数。
- 2026-12-17｜第 08 课 8.3 通过，8.4 进行中｜学员正确预测 `create: local:alpha`、`create: local:beta`、`true`、`false`，说明 `alpha`、`beta` 分别首次创建，而第三次 `alpha` 命中缓存；仅源码阅读与口头推导，未运行测试。只读核对 `ModelCreationContext` API key 字段、`ModelRegistry.resolve(modelId, context)` 和 `ModelRegistryTest.resolve_withEnabledCachePolicyAndStandardFields_derivesSafeCacheKey`，开始讲解创建上下文与缓存键｜无新增实验文件。发现工作区中 `agentscope-java/agentscope-core/src/test/java/io/agentscope/core/model/ModelRegistryTest.java` 有未提交修改，已将原 `assertSame` 改成控制台输出；带教未修改、未运行。后续练习应在聊天或 `labs/` 中完成，不改上游测试｜上下文相同/不同 API key 时的实例身份待验收；不使用真实密钥｜下次先预测相同模型标识与两个虚构 API key 的解析是否复用实例。
- 2026-12-17｜第 08 课 8.4 通过，8.5 进行中｜学员正确区分配置对象引用、配置指纹和模型实例，解释两次工厂调用。对照 `ModelRegistryTest.java:494` 与 `ModelRegistry.java:892` 核对缓存条件，再从 `ModelRegistry.java:508` 追踪到 `DashScopeModelProvider.java:75、84、93`。`DashScopeModelProviderTest.java:60` 检查类型、模型名和上下文窗口，未直接断言 `stream`｜聊天预测题，无新增实验文件；只读核对，未运行框架测试｜模型名与流式默认值的推导待验收｜下次先反馈未设置 `stream` 和显式 `false` 的对照题。
- 2026-12-17｜第 08 课 8.5 通过｜学员正确区分 `stream` 未设置和显式关闭，解释 `Boolean` 的三态以及 `qwen-plus` 的来源｜聊天预测题，无新增实验文件｜无 8.5 待验收项｜下次从 8.6 模型适配器开始。
- 2026-12-17｜第 08 课 8.6 进行中｜本地 `2.1.0-SNAPSHOT`：从 `UserMessage.java:39` 和 `Model.java:34` 追到 `DashScopeChatModel.java:316、323`；核对 `DashScopeMessageConverter.java:271、287、315` 的角色和文本转换、`DashScopeChatFormatter.java:425` 的请求组装、`DashScopeHttpClient.java:689、312` 的序列化与流式传输。对照 `DashScopeChatFormatterTest.java:70` 的单条纯文本断言｜只读源码与测试，未运行框架测试或访问模型服务，无新增实验文件｜待验证消息条数与请求字段归属｜下次先反馈一条消息含两个文本块的预测题。
- 2026-12-17｜第 08 课 8.6 进行中｜学员回答 `qwen-plus`、`usre`、两文本块内容和两条消息；已确认模型名正确，纠正角色应为 `user`、两个块属于一条 `DashScopeMessage` 且内容按 `
` 拼接。已解释 `UserMessage` 与 DashScope 请求 DTO 的协议边界，待学员用一句话复述 formatter 的必要性｜无新增实验文件；只读源码与测试，未运行框架测试或访问模型服务｜8.6 适配器职责待验收｜下次补答“内部消息对象为何不能直接作为服务商请求”。
- 2026-12-17｜第 08 课 8.6 通过，阶段 2 综合验收待答｜学员正确区分单条消息转换与完整请求组装，说明直接序列化内部对象无法满足服务商协议。只读核对 `DashScopeChatFormatter.java:99、425` 和 `DashScopeHttpClient.java:689`｜聊天补答，无新增实验文件；未运行框架测试或访问模型服务｜从示例到适配层的消息路径和依赖替换待验收｜下次先反馈「什么是线程池？」箭头图和本地模拟模型替换方案。
- 2026-12-17｜第 08 课完成，第二阶段综合验收通过｜学员口头推导「什么是线程池？」从输入到 DashScope HTTP POST 的路径，并说明本地模拟模型的替换范围。只读核对 `Model.java:34、42`、`ReActAgent.java:7005` 的实例注入及 `BasicChatExample.java:47` 的示例启动检查｜无新增实验文件，未运行框架测试或访问真实模型服务｜本阶段无待验收项｜下次从第 09 课 Reactor 的 `Mono` 与 `Flux` 开始。
- 2026-12-17｜第 09 课 9.1 进行中｜讲解 `Mono` 与 `Flux` 的元素数量差别，核对 AgentScope `2.1.0-SNAPSHOT` 中 `Model.stream`、`ChatModelBase`、DashScope 流式与非流式分支，以及 SSE 测试断言。JShell 本地演示输出为空 Mono 完成、单条 Mono 一次 `onNext`、三条 Flux 三次 `onNext`、非流式单结果 Flux 一次 `onNext`｜使用本机 Reactor Core `3.8.6` 和框架已编译类，无新增实验文件；未运行框架测试或访问模型服务｜等待学员解释两类场景的类型选择和统一 `Flux` 返回契约｜下次先按 9.1 练习反馈，再讲 `map` 与 `flatMap`。
- 2026-12-17｜第 09 课 9.1 通过，9.2 进行中｜学员正确解释查询与流式回答的元素数量及非流式 `Flux.just` 的用途。纠正带教示例：对 `Mono<Article>` 再调用 `Mono.just` 会嵌套。对照 `DashScopeChatModel.java:362`、`DashScopeChatFormatter.java:315`、`DashScopeChatFormatterTest.java:634`，JShell 实测文章标题直接映射、嵌套和展开的区别｜聊天和本地 JShell，无新增实验文件；只读测试源码，未运行框架测试或访问模型服务｜待验证内层为空时的泛型与元素数量｜下次先反馈 ID 7、8 的标题查询题。
- 2026-12-24｜第 09 课 9.2 通过｜学员正确说明 `map` 得到 `Mono<Mono<String>>`，`flatMap` 将其展开为 `Mono<String>`；命中时发出一次 `onNext` 后完成，未命中时没有 `onNext` 但仍正常 `onComplete`；正确区分 `Mono.empty()` 与发出空字符串 `""`｜聊天中的 Reactor 语义预测题；未新增实验文件、未运行代码或框架测试｜9.2 无待验收项｜下次进入 9.3 `defer`，先预测组装阶段与订阅阶段的执行时机。

- 2026-12-24｜第 09 课 9.3 进行中｜学员对 immediate/defer 计数器题预测 `A=1、I1=1、I2=1、D1=2、D2=3`，结果正确；核对当前 Reactor Core 3.8.6：`MonoDefer.java:25–26、42–54` 将 Supplier 的调用放在 `subscribe()` 中，`MonoDeferTest.java:29–39` 用连续三次 `block()` 断言 1、2、3｜聊天预测题；读取依赖源码和测试源码，未运行框架测试或新增实验文件｜尚待学员用一句话解释 immediate 重放已捕获值、defer 每次订阅重新求值的原因｜下次先收束该解释，再继续 Reactor 订阅语义
- 2026-12-24｜第 09 课 9.3 通过｜学员准确概括 `immediate` 在组装时固定值，而 `defer` 在每次订阅时执行 Supplier；结合前一轮计数器预测，确认理解 `defer` 的订阅时求值语义｜聊天预测题；只读核对 Reactor Core 3.8.6 `MonoDefer.java:42–54` 与 `MonoDeferTest.java:29–39`，未运行测试或新增实验文件｜9.3 无待验收项｜下次学习订阅及 `block()` 的触发行为
- 2026-12-24｜第 09 课 9.4 进行中｜讲解 `Mono.block()` 会发起订阅并在当前调用处等待结果或空完成；每次调用都会新订阅。学员正确预测输出 `A、source=1、B=1、source=2、C=2`，并说明 Supplier 执行两次；同步顺序仅适用于该示例中的同步 Publisher，不代表 Reactor 总会同步执行。核对 Reactor Core 3.8.6 `Mono.java:1768–1773`｜聊天预测题；只读源码与官方 API 文档，未运行代码或测试｜本步预测题通过；第 09 课整体仍在进行｜下次从 `subscribe()` 与执行线程/调度边界继续
- 2026-12-24｜第 09 课 9.4 进行中｜核对 Reactor Core 3.8.6 `Flux.java:8694–8720` 与 Mono subscribe API 文档：`subscribe()` 启动订阅并返回 Disposable，但本身不保证切换线程或异步；同步源可在调用线程发信号，异步性来自源或调度器｜讲解 `Mono.just` 同步订阅日志预测题；只读源码/API，无代码运行或框架测试｜等待学员预测回调与后续语句顺序，并说明 `subscribe()` 是否等同 `block()`｜下次据答复巩固 subscribe、block 与执行线程边界
- 2026-12-24｜第 09 课 9.4 通过｜学员正确预测 `A → value=1 → B`，区分 `subscribe` 用回调接收结果和 `block()` 等待取值。补充：不专门等待异步结果，不等于回调一定在方法返回之后执行｜聊天练习；本地 JShell（Reactor Core 3.8.6）复现输出，并确认回调在调用线程上、方法返回前已执行；无新增实验文件，未运行框架测试｜9.4 无待验收项｜下次从 9.5 `doOnNext` 的文章标题日志题开始。
- 2026-12-24｜第 09 课 9.5 进行中｜讲解 `doOnNext` 将观察回调接入返回的链，不额外订阅；核对 Reactor Core 3.8.6 `Mono.java:2720–2735` 与 AgentScope `2.1.0-SNAPSHOT` 的 `BasicChatExample.main:86–93`、`AgentStreamingTest.testStreamWithIncludeAgentResult:95–115`｜聊天中的 ID 7、8 标题题，JShell 仅检查方法定义，未执行练习或框架测试，无新增实验文件｜有值和空完成时的输出待学员预测｜下次先反馈日志顺序及 ID 8 的原因。
- 2026-12-24｜第 09 课 9.5 进行中｜学员预测 `query=7 → log=Java 线程池 → result=Java 线程池 → query=8 → result=null`，`doOnNext` 回调一次。本地 JShell（Reactor Core 3.8.6）运行练习，五行逐一比对及 `log=` 行数检查均通过｜聊天练习，无新增实验文件，未运行框架测试｜学员尚未解释 ID 8 没有 `log=null` 的原因｜下次先反馈第 3 题的一句话解释。
- 2026-12-24｜第 09 课 9.5 进行中｜输出和回调次数已验证；学员将 ID 8 的现象解释为“默认合并”，已提示区分元素信号与 Java 返回值｜聊天中的标题题及 `Optional` 类比，无新增实验文件，未重跑代码｜空完成的原因待学员说明｜下次只反馈第 3 题填空，不重做预测。
- 2026-12-24｜第 09 课 9.5 进行中｜第 3 题填空 `1、0、block`，后两空正确，第 1 空待修正。用 JShell（Reactor Core 3.8.6）将原题的 `block()` 换成带回调的 `subscribe`，下游实测 ID 7 收到 `onNext` 和 `onComplete`，ID 8 只收到 `onComplete`｜聊天及本地 JShell，无新增实验文件，未运行框架测试｜待区分数据与完成信号｜下次只核对 ID 8 的 `onNext` 次数。
- 2026-12-24｜第 09 课 9.5 通过｜学员将 ID 8 的 `onNext` 次数修正为 0，与上一轮 JShell 信号记录一致；结合此前正确的回调次数及 `block()` 返回值，完成标题日志题｜聊天补答，无新增实验文件，本轮未重跑代码｜9.5 无待验收项｜下次从 9.6 对比空完成与查询失败开始。
- 2026-12-24｜第 09 课 9.6 进行中｜从查不到文章与数据库连接失败对比正常空完成和异常终止，介绍 `subscribe` 的数据、错误、完成回调｜聊天练习；核对 Reactor Core 3.8.6 API，本地 JShell 仅检查 `checkSignals()` 方法定义，未执行题目或框架测试，无新增实验文件｜待学员预测输出并解释终止信号归属｜下次先反馈预测，再运行核对。
- 2026-12-24｜第 09 课 9.6 通过｜三项预测均正确。本地 JShell（Reactor Core 3.8.6）运行标题题，逐行比对输出仅 `9 error=数据库连接失败`、`8 complete`，顺序一致；9 的错误回调只打印，循环下一轮独立订阅 8｜聊天练习，无新增实验文件；核对 `reactor/core/publisher/MonoError.java:54`、`MonoEmpty.java:46` 和 `Operators.java:198、137`；阅读 `MonoErrorTest.normal`、`MonoEmptyTest.normal`，未运行框架测试｜9.6 无待验收项｜下次从 9.7 取消开始。
- 2026-12-24｜第 09 课 9.7 进行中｜用虚构摘要的“停止生成”对比 `onComplete` 与取消请求，区分本地取消订阅与远端是否立即停算｜聊天练习；核对 Reactor Core 3.8.6 API，本地 JShell 仅检查 `checkCancel()` 方法定义，未执行练习或框架测试，无新增实验文件｜待学员预测日志顺序及完成、错误回调次数并解释｜下次先反馈预测，再运行核对。
- 2026-12-25｜第 09 课 9.7 进行中｜学员判断 `error` 为 0 次，误将没有报错推为必有 `complete`，并将 `cancel` 放在订阅前。本地 JShell（Reactor Core 3.8.6）运行原题得到 `next=第一段 → stop → cancel → after`，`complete` 与 `error` 均为 0 次。另在取消回调中观察调用栈，确认 `reactor/core/publisher/LambdaSubscriber.java` 的 `dispose()` 第 194 行调用 `FluxPeek.java` 的 `PeekSubscriber.cancel()` 并在第 149 行执行回调｜聊天练习，无新增实验文件，未运行框架测试｜待学员区分未完成与主动取消｜下次核对仅去掉 `task.dispose()` 的变体。
- 2026-12-25｜第 09 课 9.7 进行中｜学员预测去掉 `task.dispose()` 后输出 `next=第一段 → complete → stop → after`。本地 JShell（Reactor Core 3.8.6）实测仅 `next=第一段 → stop → after`。另加日志确认第一段流完成后已订阅 `Flux.never()`，打印 `after` 后 `task.isDisposed()` 仍为 `false`，整条流未完成｜聊天练习，无新增实验文件，未运行框架测试｜待区分方法返回与整条流完成｜下次核对保持 `dispose()` 已注释并改用 `Flux.empty()` 的预测及原因。
- 2026-12-25｜第 09 课 9.7 进行中｜学员预测 `next=第一段 → complete → stop → after` 正确，误将空完成理解为收到空值。保持 `dispose()` 已注释，用本地 JShell（Reactor Core 3.8.6）验证四行输出，另加日志确认第一段发出一条数据后完成，第二段发出零条数据后完成，最终订阅者收到一次 `onNext` 和一次 `onComplete`｜聊天练习，无新增实验文件，未运行框架测试｜整条流的完成条件待学员解释｜下次核对两段 `empty()` 拼接时最终订阅者的信号次数与原因。
- 2026-12-25｜第 09 课 9.7 通过｜学员正确解释两段空流均无数据且都正常完成，最终 `onNext` 为 0 次、`onComplete` 为 1 次。本地 JShell（Reactor Core 3.8.6）运行原题只打印 `complete`，另加日志和计数确认两段依次完成，最终 `onNext=0`、`onError=0`、`onComplete=1`｜聊天练习，无新增实验文件，未运行框架测试｜9.7 无待验收项｜下次从 9.8 `doFinally` 开始。
- 2026-12-25｜第 09 课 9.8 进行中｜讲解一次订阅结束时用 `doFinally` 统一关闭提示。JShell（Reactor Core 3.8.6）实测正常示例输出 `next=第一段 → complete → hide=ON_COMPLETE`，异常示例输出 `error → hide=ON_ERROR`｜聊天练习，已核对 `FluxDoFinally` 源码和 `FluxDoFinallyTest` 测试源码，未运行框架测试，未新增实验文件｜仅检查 `predictStop()` 方法定义，取消变体待学员预测｜下次先反馈取消题，再实际运行核对。
- 2026-12-25｜第 09 课 9.8 通过｜学员的输出顺序、结束原因及回调次数均正确。用本地 JShell（Reactor Core 3.8.6）运行取消题，逐行核对 `next=第一段 → stop → hide=CANCEL → after`，`complete` 和 `error` 均未打印，`hide=CANCEL` 仅一次｜聊天练习，无新增实验文件。核对本地 `reactor/core/publisher/FluxDoFinally.java` 的 `DoFinallySubscriber.cancel()` 第 133–136 行和 `runFinally()` 第 143–146 行，阅读 `FluxDoFinallyTest.normalCancel()`，未运行框架测试｜9.8 无待验收项｜下次从 9.9 Reactor `Context` 开始。
- 2026-12-25｜第 09 课 9.9 进行中｜区分按线程取值的 `ThreadLocal` 与随订阅传递的 Reactor `Context`，用文章摘要记录请求 ID。JShell（Reactor Core 3.8.6）运行示例得到 `log=R7 → show=第一段`｜聊天练习，核对 `FluxContextWrite`、`FluxDeferContextual` 和 `FluxDeferContextualTest.transformDeferredWithContext()` 源码，未运行框架测试，无新增实验文件｜三次订阅题仅检查 `predict()` 方法定义，待学员预测｜下次先反馈三行日志及最后一行的理由，再运行核对。
- 2026-12-25｜第 09 课 9.9 通过，第 09 课完成｜学员正确预测 `log=A → log=B → log=未设置`、回调执行 3 次，并解释订阅间的上下文隔离。本地 JShell（Reactor Core 3.8.6）运行三次订阅原题，逐行核对日志及次数均正确｜聊天练习，无新增实验文件，未运行框架测试｜第 09 课无待验收项，第三阶段仍在进行｜下次从第 10 课 `Agent`、`AgentBase`、`ReActAgent` 的职责分工开始。
- 2026-12-25｜第 10 课 10.1 进行中｜核对本地 AgentScope Java `2.1.0-SNAPSHOT`，`Agent.java` 第 49 行组合能力，`CallableAgent.java` 第 147 行声明 `call(List<Msg>)`，`AgentBase.java` 第 244–245、473–475、637 行展示公共入口、回调和抽象方法，`ReActAgent.java` 第 251、1544–1551、1658、1928–1949 行展示子类接入公共流程和具体处理｜聊天练习，源码在 `agentscope-java/agentscope-core/src/`。用 JShell 和 JUnit Platform 对本地已编译类运行 `AgentBaseTest.testMultipleMessageInput` 与 `ReActAgentNewLoopReplyTest.callResolvesToFinalAssistantMsg`，两项通过。未重新编译框架，未实际打断点，未访问模型服务，未新增实验文件｜待学员解释方法引用与执行时机｜下次只核对两处断点及理由。
- 2026-12-25｜第 10 课 10.1 通过，10.2 进行中｜学员的两处断点预测和方法引用解释正确。用 `jdb` 直接运行本地已编译的 `ReActAgentNewLoopReplyTest.callResolvesToFinalAssistantMsg()`，实际命中 `AgentBase.call` 第 245 行 → `Mono.block` 第 1769 行 → `ReActAgent.doCall` 第 1929 行。B 的栈中可见 `MonoFlatMap$FlatMapMain.onNext` 第 132 行和 `Mono.block` 第 1772 行，测试断言全部通过｜聊天练习，测试在 `agentscope-java/agentscope-core/src/test/java/io/agentscope/core/agent/ReActAgentNewLoopReplyTest.java` 第 207–223 行。仅使用本地模拟模型，临时启动类已清理，无新增实验文件｜10.2 钩子替换输入为假设情景，未实测｜下次核对 `doCall` 收到的消息和判断依据。
- 2026-12-25｜第 10 课 10.2 消息传递题通过｜学员准确判断修改后的文本与第 474 行。用本地已编译的 AgentScope Java `2.1.0-SNAPSHOT` 和 `agentscope-java/agentscope-core/src/test/java/io/agentscope/core/agent/test/MockModel.java` 做临时验证。调用前用 `PreCallEvent.setInputMessages` 替换列表，在 `ReActAgent.doCall` 第 1929 行用 `jdb` 看到 `msgs.size() = 1`，文本为「用三句话总结文章」。模型收到相同的用户消息，调用方原列表仍是「总结文章」，断言通过｜聊天练习，临时程序已清理，未改框架。`Hook.java` 第 116–122 行注明此接口自 2.0.0 起弃用，源码指向 `MiddlewareBase`｜待验收模板方法与子类扩展点｜下次先核对固定回复题。
- 2026-12-25｜第 10 课完成｜学员正确说明 `FixedReplyAgent` 应重写 `doCall(List<Msg>)`，由父类 `final call(List<Msg>)` 保留调用前后通知，`this::doCall` 传递当前实例的方法行为，并在订阅执行阶段通过多态调用子类实现｜聊天练习，无新增实验文件。源码核对 `AgentBase.java` 第 244–245、473–475、637 行与 `AgentBaseTest.java` 第 64、85–97 行，前置本地测试和断点验证均已通过｜第 10 课无待验收项｜下次开始第 11 课构建过程，先追踪 builder 到 `build()`。
- 2026-12-28｜第 11 课 11.1 进行中｜复盘 `AgentBase.call`、`runLifecycle` 与 `doCall`。基于本地 `2.1.0-SNAPSHOT` 已编译类，用 `jdb` 追踪单次构建，依次命中 `ReActAgent.java` 第 6742、6951、7006、7718、6895、7775、436 行，确认 `buildInstance()` 在 Builder 副本上执行。构建后名称为「文章助手」，与传入的模型是同一实例，`MockModel.stream` 调用 0 次｜聊天练习，源码在 `agentscope-java/agentscope-core/src/`，JUnit Platform 运行 `ReActAgentNewLoopBuilderTest.builderPopulatesAllNewCoreFields()` 第 74–103 行，1 项通过。未重编框架，未访问模型服务，临时启动类已清理，无新增实验文件｜复用构建器题未运行，待学员作答｜下次核对三行输出及理由。
- 2026-12-28｜第 11 课 11.1 通过，11.2 待预测｜学员答对构建器复用题。用 `agentscope-java/agentscope-core/src/test/java/io/agentscope/core/agent/test/MockModel.java` 和本地已编译类运行原题，输出 `true → 摘要助手 → 标题助手`。对照验证改名前后原构建器与别名的 `==` 都是 `true`，通过别名改名后从原变量构建得到新名称，原 Agent 的名称仍不变；同名的 `copy()` 与原构建器不是同一对象。`ReActAgent.java` 第 6950–6953、7717–7719、7775、436 行和 `AgentBase.java` 第 177 行已核对｜聊天练习，临时验证类已清理，无新增实验文件｜已解释引用相等不等于比较字段或物理地址，省略名称的下一题未实测｜下次先核对不调用 `name()` 的结果。
- 2026-12-28｜第 11 课 11.2 省略名称题通过，校验题待预测｜学员正确预测构建成功及 `getName()` 返回 `null`。用本地 `2.1.0-SNAPSHOT` 已编译类和 `MockModel` 运行原题，断言 `getName() == null`、`getDefaultSessionId()` 为 `"ReActAgent"`、模型调用 0 次均通过。核对 `ReActAgent.java` 第 6778、6899、436、470–473 行和 `AgentBase.java` 第 177、220–221 行｜聊天练习，源码在 `agentscope-java/agentscope-core/src/`，临时程序已清理，无新增实验文件。另运行 `ReActAgentNewLoopBuilderTest.builderAppliesDefaultsWhenConfigsOmitted()`，1 项通过；该测试显式设置名称，不是省略名称的验证依据｜查校验不能止于 `buildInstance()`；含空格的 `agentId` 题未实测｜下次先核对校验时机与位置。
- 2026-12-28｜第 11 课 11.2 校验题进行中｜复盘省略名称的结果，核对本地 `2.1.0-SNAPSHOT` 的两处断点入口 `ReActAgent.Builder.agentId()` 第 6971 行和 `build()` 第 7718 行，定位到 `ReActAgentTest.testAgentIdOverride()` 第 122 行｜聊天练习见「下次从这里开始」，无新增实验文件｜学员尚未作答，本轮未运行原题或测试｜收到预测后逐条反馈，再用本地 `MockModel` 核验。
- 2026-12-28｜第 11 课 11.2 已通过，11.3 待预测｜学员三项判断均正确。用 Java 17 和本地重新编译的 `2.1.0-SNAPSHOT` 运行含空格的原题。① 返回原 Builder，② 异常栈从调用方到抛出点依次为 `ReActAgent.java` 第 7718、7775、436 行和 `AgentBase.java` 第 175、204 行。未进入 try 主体，模型调用 0 次。对照组 `"  blog-helper  "` 得到 `"blog-helper"`｜聊天练习，`labs/Lesson112AgentIdProbe.java` 为临时验证程序，已清理。另运行 `agentscope-java/agentscope-core/src/test/java/io/agentscope/core/agent/ReActAgentTest.java` 第 122–166 行的 `testAgentIdOverride()`，1 项通过，其非法输入为 `"../other-agent"`。因已有 `ModelRegistryTest.java` 格式问题，重跑时跳过 Spotless，未改框架源码｜11.3 尚未作答或运行｜下次核对两种配置顺序对模型实例和标识的影响。
