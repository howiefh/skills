# Skills

Skills 是一个 AI 辅助开发技能集合项目，专注于为 AI 助手提供标准化的开发能力（Skills）和规范。通过 OpenSpec 规范化编码流程，并提供一系列可复用的 Skills 来提升产研效率。

## 项目概述

本项目是一个专门管理 AI 助手技能（Skills）的仓库，用于定义 AI 助手在不同场景下的行为规范和工作流程。每个 Skill 都是一个独立的模块，包含：

- **SKILL.md**: 技能的核心定义和工作流程
- **references/**: 参考文档和详细指南
- **assets/**: 模板文件资源

### 核心设计理念

Skills 基于以下原则设计：

1. **渐进式披露**: 三级加载系统管理上下文效率
   - 元数据（name + description）: 始终加载 (~100 words)
   - SKILL.md 主体: 技能触发时加载 (<5k words)
   - Bundled Resources: 按需加载（无限制）

2. **专业化分工**: 每个 Skill 专注于特定领域
   - 需求分析 → 技术设计 → 代码实现 → 代码评审 → 测试生成 → 验证
   - 完整的工作流程由多个 Skills 协调完成

3. **规范化交付**: 通过 OpenSpec 统一需求和设计规范

## Skills 目录

```
skills/
├── prd-writer/                   # 产品需求文档生成
├── tech-design-writer/           # 技术设计文档生成
├── test-spec-writer/             # 测试规约
├── spec-splitter/                # OpenSpec 拆分
├── spec-coder/                   # Spec 编程 - 主编排技能
├── codegen-skill-creator/        # 代码生成 Skill 创建
├── code-reviewer/                # 代码评审
└── spock-test/                   # Spock 测试生成与验证
```


### 1. prd-writer (产品需求文档生成)

**功能**: 将高层次需求（URL、文件或简单文本描述）转换为详细且结构化的产品需求文档（PRD）。

**工作流程**:
1. 收集并分析需求（识别输入类型并加载内容）
2. 澄清缺失信息（对比模板识别差距，向用户提问确认）
3. 生成 PRD 内容（填充模板，生成流程图 PlantUML/Mermaid，生成 HTML 原型）
4. 创建文件并报告（生成目录结构，保存 PRD 和原型）

**输出**:
- `docs/prds/<version>-<requirement-name>/prd.md`
- `docs/prds/<version>-<requirement-name>/prototypes/<prototype_name>.html`

**触发场景**: 需要从原始需求生成专业的产品需求文档

---

### 2. tech-design-writer (技术设计文档生成)

**功能**: 将原始需求（Markdown 或 URL）转换为标准化的技术设计文档。

**工作流程**:
1. 需求收集（处理 URL 或本地文件）
2. 深度分析与上下文理解（分析代码库、检查 openspec 规范）
3. 交互式澄清（识别模糊点并与用户确认）
4. 文档生成（背景、用例、流程图、数据模型、API 设计）
5. 输出最终文档

**触发场景**: 需要生成技术设计文档

---

### 3. test-spec-writer (测试规约)

**功能**: 从需求或技术文档生成标准化、全面的测试用例。

**核心原则**:
- **全面覆盖**: 功能路径、边界值、错误处理、状态转换
- **标准化分类**: 新增需求 / 修改需求 / 移除需求
- **严格格式**: Given/When/Then (Gherkin-style)
- **可追溯性**: 需求与测试用例的清晰映射

**触发场景**: 需要生成测试用例文档

---

### 4. spec-splitter (Spec 拆分)

**功能**: 将大型技术文档分解为多个独立的 OpenSpec change proposals。

**工作流程**:
1. 收集信息（技术文档 + 测试用例文档）
2. 分析并制定变更单元
3. 为每个变更单元生成完整的 OpenSpec proposal
4. 输出最终摘要

**触发场景**: 大型技术方案需要拆分为可独立执行的变更

---

### 5. spec-coder (Spec 编程)

**功能**: 实现 OpenSpec change 的主编排技能，通过协调 `code-generator` (由 codegen-skill-creator 生成)、`code-reviewer` 和 `spock-test` 完成端到端交付。

**工作流程**:
1. 识别 OpenSpec change
2. 能力评估（检查所需技能是否可用）
3. 制定计划并确认（质量优先工作流）
4. 执行循环（生成 → 评审 → 测试）
5. 最终验证与归档

**触发场景**: 用户要求实现一个完整的 OpenSpec change

---

### 6. codegen-skill-creator (代码生成 Skill 创建)

**功能**: 扫描项目的 Facade 实现，反向工程其架构，生成可复用的"代码生成 Skill"。

**架构术语**:
- **Facade**: 功能单元的最外层暴露层（API/RPC/JMQ/Job）
- **Vertical Slice**: 完整的依赖链（Facade → Service → Manager → Dao）

**工作流程**:
1. 输入收集（参考 Facade 实现类）
2. 深度链式分析（模块结构、命名规范、依赖追溯）
3. 模板抽象（将具体代码转换为通用模板）
4. Skill 生成（创建模板和 SKILL.md）

**触发场景**: 需要创建新的业务代码生成 Skill

---

### 7. code-reviewer (代码评审)

**功能**: 专业的自动化代码评审，结合项目规则（`openspec/`, `coding-guide.md`）和语言最佳实践提供清晰、可操作的反馈。

**工作流程**:
1. 识别范围并准备环境
2. 深度分析（Requirements Adherence, Project Standards, Best Practices, Maintainability）
3. 呈现优先级评审报告（Critical / Improvement / Nitpick）
4. 应用批准的修复

**触发场景**: 需要审查本地 git 变更、检查代码质量

---

### 8. spock-test (Spock 测试生成)

**功能**: 为 Java/Groovy 项目生成 Spock 测试，包含验证循环（执行 → 分析 → 修复）。

**测试策略**:
- **集成测试**: JSF/JMQ/Job/Controller/Service，加载 Spring Context
- **单元测试**: Utils/Helpers，无 Spring Context

**工作流程**:
1. 环境发现（检查 `test-guide.md`）
2. 选择策略（单元测试 vs 集成测试）
3. 生成测试代码
4. 验证与修复（Maven 执行循环）

**触发场景**: 需要为业务代码生成 Spock 测试

---

## 工作流

完整的 AI 辅助开发流程如下：

```
业务需求
    ↓
[prd-writer] → 产品需求文档
    ↓
[tech-design-writer] → 技术设计文档
    ↓
[test-spec-writer] → 测试用例文档
    ↓
[spec-splitter] → 拆分为多个 OpenSpec Changes
    ↓
[spec-coder] → 代码实现
```

## 如何使用

### 1. 安装 OpenSpec（必须）

OpenSpec 是本项目 Skills 的核心依赖，用于规范化编码流程。

确保本地安装 Node.js（需 v20.6+）和 Git，之后安装 OpenSpec：

```bash
npm install -g @fission-ai/openspec@latest
```

### 2. 安装 Skills

根据你的 AI 编程工具选择不同的安装方式：

<details>
<summary><strong>1. AI 编程工具已支持 Skills</strong></summary>

如果你的 AI 编程工具（如 Claude Code、OpenCode、Cursor 等）原生支持 Skills，可以直接通过以下命令安装 Skills。

```bash
npx skills add howiefh/skills --skill '*' -g -a claude-code -y
```

安装后 Skills 会安装到 `~/.agents/skills/` 和 `~/.claude/skills`。
</details>

<details>
<summary><strong>2. AI 编程工具不支持 Skills</strong></summary>

需要安装 OpenSkills 作为桥接层，并配置快捷指令。

**安装 OpenSkills：**

```bash
npm install -g openskills
```

**安装 Skills：**

```bash
openskills install howiefh/skills --global  
```

安装后 Skills 会安装到 `~/.claude/skills`。

**同步 Skill 到工程：**

需要在工程根目录执行以下命令，同步 Skills 信息到 `.agent/AGENTS.md`：

```bash
openskills sync --output .agent/AGENTS.md
```

**配置快捷指令：**

在 AI 编程工具中添加名为 `skills` 的快捷指令，指令提示词配置以下内容：

```markdown
<!-- SKILLS:START -->
**Guardrails**
- Only activate skills listed in`@/.agent/AGENTS.md` when explicitly named (e.g., `<skill_name>`) or when the task clearly matches a skill's description.
- Use the minimal set of skills required for the request; do not carry skills across turns unless re-mentioned.
- Maintain context hygiene: open the skill's `SKILL.md` first, and only load specific files from `references/`, `assets/` or `scripts/` if strictly necessary.
- Prefer running existing scripts or reusing `assets/` templates over rewriting code from scratch.
- If a skill is blocked (e.g., missing files) or ambiguous, briefly state the issue and proceed with the best fallback.

**Steps**
1. Review `<available_skills>` in `@/.agent/AGENTS.md` to identify the correct skill (name, description, path) for the user's request.
2. Announce the chosen skill(s) and the rationale in a single short line before execution.
3. Open the target `SKILL.md` and read instructions using **progressive disclosure** (read only enough to follow the current workflow).
4. Load specific resources from `references/` (selecting only relevant variants for the framework/domain) or `assets/` based on the task needs.
5. Execute or patch files found in `scripts/` to automate tasks instead of manually retyping large code blocks.
6. Coordinate multiple skills by stating the execution order; summarize long sections of context instead of pasting them entirely.

**Reference**
- Open `@/.agent/AGENTS.md` to find the authoritative list of available skills and their locations.
- Invoke Bash("openskills read <skill-name>"), the skill content loads with detailed task completion instructions and provides a base directory for resolving bundled resources like `references/`, `scripts/`, and `assets/`.
<!-- SKILLS:END -->
```

</details>

### 3. 初始化工程

在工程根目录执行以下命令：

```bash
openspec init
```

初始化 OpenSpec 后，在 AI 编程工具中输入以下提示词，填充 `openspec/config.yaml`：

```markdown
Please read openspec/config.yaml and help me fill it out
with details about my project, tech stack, code style guides, test guides, domain knowledge
```

### 4. 使用 Skill

如果 AI 编程工具支持 `skills` 快捷指令，可以通过 `/skills use <skill-name> skill 需求描述` 的方式使用相应的 Skill (有些 AI 编程工具支持 `/<skill-name> 需求描述` 的方式使用 Skill)。

**使用示例**:

```bash
# 生成产品需求文档
/skills use prd-writer skill [需求描述\URL\文件路径]

# 生成技术设计文档
/skills use tech-design-writer skill [URL\需求文档]

# 生成测试用例文档
/skills use test-spec-writer skill [需求文档\技术文档]

# 拆分大型技术方案为多个 OpenSpec Change
/skills use spec-splitter skill [技术文档\测试用例]

# 实现 OpenSpec Change（完整流程）
/skills use spec-coder skill [change名称]
```

**依赖关系**

```
spec-coder
    ├── code-generator (generated by codegen-skill-creator)
    ├── code-reviewer
    └── spock-test
```

以下三个 Skill 也可以单独使用。

```bash
# 创建新的代码生成 Skill
/skills use codegen-skill-creator skill [参考的Facade类]

# 代码评审
/skills use code-reviewer skill [change名称]

# 生成 Spock 测试
/skills use spock-test skill [被测类]
```

## 作用与价值

本项目主要用于：

- **标准化流程**: 为 AI 助手提供标准化的工作流程和行为规范
- **规范化开发**: 通过 OpenSpec 规范化需求澄清、架构设计和代码实现的过程
- **效率提升**: 提供可重用的技能模板（Skills），自动化常见开发任务
- **质量保证**: 代码评审和测试验证确保交付质量
- **知识复用**: 通过 Skill 机制沉淀团队的最佳实践和编码规范
