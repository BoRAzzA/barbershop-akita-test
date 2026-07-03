# Barbershop Akita Test — Execution Plan

## Your Mission

Создать автоматизированные BDD-смоук-тесты для oldboybarbershop.com с использованием Java-фреймворка Akita (alfa-laboratory), Cucumber и Selenide. Проект изначально пустой — весь стек создаётся с нуля.

**Plan File:** `.tasks/execution-plan/PLAN.md`
**Tasks Directory:** `.tasks/execution-plan/`

---

## Execution Steps

### 1. Read This Plan
Review this file for the next incomplete task, key decisions, and information from previous agents.

### 2. Understand Your Task
Read your task file from `.tasks/execution-plan/`.
- **Goal** — What you are trying to achieve
- **Key Points** — Important considerations
- **Done When** — Objective acceptance criteria

### 3. Execute the Task
- Make necessary code changes
- Ensure code compiles without errors
- Verify all Done When criteria are met

### 4. Update This Plan
- Mark the task as completed in `## Task Plan`
- Add a 1-2 sentence outcome summary in `## Shared Context`
- Document only critical decisions that affect future tasks

### 5. Await Approval (MANDATORY)
Wait for user confirmation before proceeding to the next task.

### 6. Review Task List (MANDATORY)
Analyze remaining tasks based on what you learned:
- Did you encounter unexpected complexity?
- Should any tasks be split, merged, removed, or reordered?
- Are there missing tasks?

### 7. Present Review Findings (MANDATORY)
Always present your findings — even if no changes are needed — and await user approval before proceeding.

### 8. Update Task Files (if approved)
- Modify/create task files as needed
- Update `## Task Plan` in PLAN.md accordingly

---

## Task Plan

### Phase 1 — Analysis (can run in parallel)
- [ ] [task-01-features.md](task-01-features.md): Study site and create docs/features.md
- [ ] [task-02-akita-study.md](task-02-akita-study.md): Study Akita and create docs/overview.md

### Phase 2 — Documentation (depends on Phase 1)
- [ ] [task-03-gherkin-cases.md](task-03-gherkin-cases.md): Create Gherkin test cases in docs/test-cases.md
- [ ] [task-04-skill-autotester.md](task-04-skill-autotester.md): Create skill autotester (.veai/skills/autotester/SKILL.md)
- [ ] [task-05-automation-plan.md](task-05-automation-plan.md): Create AUTOMATION_PLAN.md

### Phase 3 — Implementation (depends on Phase 2)
- [ ] [task-06-gradle-project.md](task-06-gradle-project.md): Create Gradle/Java project with Akita
- [ ] [task-07-implement-tests.md](task-07-implement-tests.md): Implement BDD tests

### Phase 4 — Verification & Finalization (depends on Phase 3)
- [ ] [task-08-run-tests-report.md](task-08-run-tests-report.md): Run tests and generate report
- [ ] [task-09-finalize.md](task-09-finalize.md): .gitignore, Agents.md, docs, branch, PR, Kaiten

---

## Dependency Graph

```
T01 ──→ T03 ──→ T05 ──→ T06 ──→ T07 ──→ T08 ──→ T09
       ↑                 ↑
T02 ──→ T04 ────────────┘
```

- **T01 + T02** могут выполняться параллельно (независимы)
- **T03** зависит от T01 (нужна структура сайта)
- **T04** зависит от T02 (нужно знание Akita)
- **T05** зависит от T03 + T04 (нужны и тест-кейсы, и архитектура)
- **T06** зависит от T05 (нужен план автоматизации)
- **T07** зависит от T06 (нужен компилируемый проект)
- **T08** зависит от T07 (нужны реализованные тесты)
- **T09** зависит от T07 по структуре, может частично выполняться параллельно с T08

---

## Shared Context

### Overview
Проект создаёт smoke-тесты для oldboybarbershop.com (сеть барбершопов) с BDD-подходом на Java, используя фреймворк Akita (alfa-laboratory) с Cucumber и Selenide. Это демо-проект для воркшопа.

### Project Context
- **Сайт:** https://oldboybarbershop.com — главная страница с навигацией, услугами (стрижки, бритьё, тату), косметикой, франчайзингом, картой филиалов, мобильным приложением
- **Стартовое состояние:** Пустой Git-репозиторий, только README.md, PLAN.md, .mcp.json, .idea/ конфиги
- **Фреймворк:** Akita (https://github.com/alfa-laboratory/akita) — Java BDD-фреймворк для автоматизации тестирования, построен на Cucumber + Selenide + Allure
- **Build system:** Gradle (планируется multi-module: root + autotester/)
- **Язык:** Java 11+
- **Учётная запись Kaiten:** yuliakovalevaleti, карточка 66766654
- **MCP доступны:** GitHub, Kaiten

### Key Architectural Decisions
1. **Multi-module Gradle** — корневой проект + модуль `autotester` для тестов
2. **Akita подключается как Gradle-зависимость** (не fork) — приоритет: искать в Maven Central/GitHub Packages последнюю версию. Если Akita недоступна как зависимость — использовать raw Cucumber + Selenide + JUnit 5
3. **Page Object паттерн** — каждый функциональный блок сайта → отдельный класс Page Object
4. **Структура пакетов:** `com.oldboybarbershop.{pages, steps, hooks}`
5. **Feature файлы** — в `autotester/src/test/resources/features/`
6. **Ветка:** `test/participant_<5случ.цифр>`
7. **Allure** для отчётов (если Akita настроен)

### Key Decisions
- **Akita availability:** T02 должен проверить, доступен ли Akita как Maven/Gradle-зависимость. Если нет — T06 переходит на raw Cucumber + Selenide + JUnit 5 + Allure
- **Browser:** По умолчанию Chrome. Если headless-режим — конфигурируется в akita.properties или через системные свойства
- **Структура /docs:** `docs/features.md`, `docs/overview.md`, `docs/test-cases.md`, `docs/AUTOMATION_PLAN.md`, `docs/reports/test-report.md`

### Caveats & Problems
- **Akita может быть недоступен** как публичная Maven-зависимость — это блокер для прямого использования. В этом случае использовать эквивалентный стек: Cucumber-JVM + Selenide + JUnit Platform Suite + Allure
- **Сайт может использовать JavaScript/SPA** — Selenide должен корректно ожидать рендеринг
- **Headless-браузер** на CI может отличаться от локального — потребуется chromedriver
- **Могут быть CAPTCHA или защита от ботов** — для smoke-тестов это редкость, но стоит учитывать

### Technology Stack Reference
| Component | Technology |
|-----------|-----------|
| Build | Gradle (Groovy DSL) |
| Language | Java 11+ |
| BDD | Cucumber JVM (cucumber-java, cucumber-junit-platform-engine) |
| UI Testing | Selenide |
| Assertions | JUnit 5 + AssertJ |
| Reporting | Allure (allure-cucumber7-jvm) |
| Akita (if available) | com.alfa-laboratory:akita |
