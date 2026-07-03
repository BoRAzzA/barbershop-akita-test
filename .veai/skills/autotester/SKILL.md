---
name: "autotester"
schemaVersion: "v0.1"
description: >
  Пишет UI-автотесты на стеке Cucumber 7 + Selenide 6 + JUnit5 + Allure.
  Создаёт feature-файлы в Gherkin, step-definitions, page objects,
  настраивает проект и запускает тесты. Используй, когда пользователь
  просит «напиши автотесты», «создай BDD-тесты», «добавь тесты для
  страницы», «настрой автоматизацию тестирования» или аналогично.
agent: General
---

# Autotester Skill

Создаёт и поддерживает UI-автотесты на стеке Cucumber + Selenide + JUnit5 + Allure.
Предназначен для проектов веб-тестирования, в том числе barbershop-akita-test
(тестирование https://oldboybarbershop.com).

## Критические ограничения

- Не использовать архивный Akita (alfa-laboratory/akita) — только современный стек
  Cucumber 7.x + Selenide 6.x + JUnit5.
- Feature-файлы писать на русском языке в Gherkin-нотации.
- Все page object classes наследовать от базового класса с lazy-инициализацией Selenide.
- Не создавать тесты, которые реально отправляют данные (формы, бронирование) —
  использовать assertVisibility / assertText для проверки наличия элементов.
- Если в проекте нет build-файла — не создавать Gradle/Java структуру,
  а сообщить пользователю, что проект не инициализирован.

## Входные данные

- **Тип тестов**: smoke, regression, critical-path (по умолчанию smoke).
- **Страница/раздел**: какой блок сайта тестировать (главная, услуги, франшиза и т.д.).
- **Существующая структура проекта**: путь к build.gradle, src/test/java, src/test/resources.
- **Описание фич**: если есть docs/features.md — использовать как источник тест-кейсов.

## Алгоритм

1. **Определить состояние проекта**
   - Проверить наличие build.gradle / build.gradle.kts.
   - Если нет — сообщить: «Проект не инициализирован. Сначала создай Gradle-проект.»
     и завершить.
   - Проверить наличие src/test/java и src/test/resources.
   - Проверить наличие cucumber.properties или junit-platform.properties.

2. **Создать/обновить feature-файлы**
   - Определить функциональные блоки из docs/features.md или из запроса пользователя.
   - Для каждого блока создать отдельный .feature-файл в
     `src/test/resources/features/<block>.feature`.
   - Писать на русском языке: `Функционал:`, `Сценарий:`, `Допустим`, `Когда`, `Тогда`, `И`.
   - Каждый сценарий проверяет: загрузку страницы, наличие ключевых элементов,
     корректность текста/ссылок.

3. **Создать конфигурацию Cucumber**
   - Создать/обновить `src/test/resources/cucumber.properties`:
     ```
     cucumber.publish.enabled=false
     cucumber.glue=com.oldboy.steps
     cucumber.features=src/test/resources/features
     cucumber.plugin=pretty,html:build/reports/cucumber.html,json:build/reports/cucumber.json
     ```

4. **Создать Page Objects**
   - Пакет: `src/test/java/com/oldboy/pages/`
   - Каждая страница — класс с аннотациями `@FindBy` (Selenide) и константами.
   - Базовый класс `BasePage` с методом `isLoaded()`.
   - Использовать lazy-инициализацию Selenide (`$`, `$$`).

5. **Создать Step Definitions**
   - Пакет: `src/test/java/com/oldboy/steps/`
   - Классы с Cucumber-аннотациями (`@Дано`, `@Когда`, `@Тогда`).
   - Использовать русские аннотации: `@Дано("...")` через cucumber-java-ru или
     английские `@Given("...")` с русским текстом внутри.

6. **Создать Hooks**
   - Пакет: `src/test/java/com/oldboy/hooks/`
   - `@BeforeAll` / `@Before` — настройка браузера (Chrome headless).
   - `@After` — скриншот при падении, закрытие браузера.

7. **Создать Test Runner**
   - Пакет: `src/test/java/com/oldboy/runner/`
   - Класс `CucumberRunnerTest` с аннотациями `@Suite`, `@SelectClasspathResource("features")`,
     `@ConfigurationParameter`.

8. **Настроить Allure (опционально)**
   - Если в build.gradle есть зависимость allure-cucumber7-jvm — добавить
     `cucumber.plugin=io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm`.

9. **Запустить тесты**
   - Выполнить `gradlew clean test` или через IDE run configuration.
   - Сообщить результаты: сколько сценариев прошло/упало.

10. **Сообщить результат**
    - Список созданных файлов.
    - Количество feature-файлов, сценариев, шагов.
    - Результат запуска (PASS/FAIL).

## Формат вывода

- Созданные/обновлённые файлы в `src/test/`.
- Сообщение в чат:
  «✅ Тесты созданы: N feature-файлов, M сценариев. Результат запуска: P (passed) / F (failed)»

## Приёмочный чек-лист

- [ ] Feature-файлы написаны в Gherkin-нотации на русском языке.
- [ ] Каждый функциональный блок покрыт минимум одним сценарием.
- [ ] Page Objects используют Selenide lazy-инициализацию.
- [ ] Step definitions корректно связаны с feature-файлами.
- [ ] Hooks настроены (браузер открывается/закрывается).
- [ ] Test Runner сконфигурирован.
- [ ] Тесты запускаются и дают результат.
- [ ] В тестах нет операций, реально изменяющих данные на сайте.
