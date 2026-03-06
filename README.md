# Skills

Skills 是一个AI辅助开发技能集合项目，专注于为AI助手提供标准化的开发能力（Skills）和规范。

## 项目概述

本项目是一个专门管理AI助手技能（Skills）的仓库，主要用于定义AI助手在不同场景下的行为规范和工作流程。它通过 OpenSpec 规范化需求、设计和编码流程，并提供一系列可复用的 Skills 来提升开发效率。

## 项目结构

```
skills/                        # 业务开发
├── tech-design-writer         # 技术设计文档生成
├── spec-splitter              # openspec 拆分
├── test-spec-writer           # 测试规约
├── codegen-skill-creator      # 生成可复用的代码生成
├── code-reviewer              # 代码评审
└── spock-test                 # Spock 测试生成与验证
```

## 如何使用

1. **安装OpenSkills**：

   确保本地安装 Node.js（需 v20.6+）和Git，之后安装OpenSkills。
   ```bash
   npm install -g openskills
   ```

2. **安装Skill**：
   ```bash
   openskills install git@coding.jd.com:skills-group/skills.git --global  
   ```
   选择 Skill 全局安装，安装目录在`~/.claude/skills`。

3. **同步Skill到工程中**：

   如果是在JoyCode使用此Skill，需要在工程根目录执行以下命令，同步Skill信息到 `.agent/AGENTS.md`，并第2步设置 JoyCode 快捷指令提示词。
   ```bash
   openskills sync --output .agent/AGENTS.md
   ```

4. **使用Skill**：

    在 JoyCode 中，设置好快捷指令提示词后，可以通过 `/skills Skill 名称` 的方式调用相应的 Skill。例如：

    - 生成技术设计：`/skills use tech-design-writer skill [joyspace地址或需求文档markdown]`
    - 生成测试用例：`/skills use spock-test skill [被测类]`
    - 生成业务代码 Skill：`/skills use codegen-skill-creator skill [用来参考的facade类]`

## 作用

本项目主要用于：

- **标准化流程**：为AI助手提供标准化的工作流程和行为规范。
- **规范化开发**：通过 OpenSpec 规范化需求澄清、架构设计和代码实现的过程。
- **效率提升**：提供可重用的技能模板 (Skills)，自动化常见开发任务（如文档编写、代码生成、测试生成）。
- **知识复用**：通过 Skill 机制沉淀团队的最佳实践和编码规范。