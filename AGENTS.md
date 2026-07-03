# Агенты Veai в проекте barbershop-akita-test

## Общее описание

Veai-агенты — это AI-ассистенты, встроенные в IntelliJ IDEA. Они помогают автоматизировать задачи разработки, тестирования и документирования в рамках проекта.

---

## Используемые агенты и навыки

### 1. General Agent (основной)
- **Навык**: kaiten-plan-maker
- **Назначение**: Создание плана работ (PLAN.md) на основе карточки из Kaiten
- **Как вызвать**: Упомянуть «сделай план по карточке из Kaiten» или выполнить навык kaiten-plan-maker

### 2. General Agent (тестирование)
- **Навык**: autotester
- **Назначение**: Написание UI-автотестов с Cucumber 7 + Selenide + JUnit5 + Allure
- **Как вызвать**: Выполнить навык autotester

### 3. Подключаемые MCP-серверы
- **Kaiten MCP** (`@theyahia/kaiten-mcp`) — 63 инструмента для работы с карточками, досками, спринтами Kaiten
- **GitHub MCP** (`@modelcontextprotocol/server-github`) — работа с репозиториями, PR, issues

---

## Навыки (.veai/skills/)

| Навык | Описание | Файл |
|-------|----------|------|
| kaiten-plan-maker | Запрашивает карточку из Kaiten и формирует PLAN.md | `.veai/skills/kaiten-plan-maker/SKILL.md` |
| autotester | Пишет UI-автотесты на Cucumber + Selenide | `.veai/skills/autotester/SKILL.md` |

---

## Конфигурация MCP

MCP-серверы настроены в файле `.mcp.json` в корне проекта:
- **Kaiten**: домен `yuliakovalevaleti`, подключение по API-токену
- **GitHub**: подключение по GitHub-токену

---

## Структура проекта

```
barbershop-akita-test/
├── .mcp.json              # MCP-серверы (Kaiten, GitHub)
├── .gitignore             # Игнорируемые файлы
├── AGENTS.md              # Документация агентов (этот файл)
├── AUTOMATION_PLAN.md     # План автоматизации тестов
├── PLAN.md                # Текущий план работ по карточке
├── README.md              # Описание проекта
├── build.gradle.kts       # Сборка Gradle (Java + тесты)
├── settings.gradle.kts    # Настройки Gradle
├── gradle.properties      # Версии зависимостей
├── docs/                  # Документация
│   ├── akita-overview.md  # Обзор фреймворка Akita
│   ├── features.md        # Функциональные блоки сайта
│   ├── overview.md        # Архитектурные решения
│   └── test-cases.md      # Gherkin-тест-кейсы
├── src/                   # Исходный код тестов
│   └── test/
│       ├── java/com/oldboy/barbershop/
│       │   ├── config/    # Конфигурация
│       │   ├── hooks/     # Cucumber Hooks
│       │   ├── pages/     # Page Objects
│       │   ├── runner/    # Test Runners
│       │   └── steps/     # Step Definitions
│       └── resources/
│           ├── config/    # test.properties
│           ├── features/  # Gherkin .feature файлы
│           ├── allure.properties
│           └── junit-platform.properties
├── .veai/skills/          # Навыки Veai
│   ├── kaiten-plan-maker/SKILL.md
│   └── autotester/SKILL.md
└── .tasks/                # Задачи выполнения
```
