# OVERVIEW: Проект barbershop-akita-test

> Архитектурные решения, технологический стек и структура проекта для автоматизации
> UI-тестирования сайта https://oldboybarbershop.com

---

## 1. Цель проекта

Автоматизировать смоук-тестирование главной страницы сайта OldBoy Barbershop
с использованием BDD-подхода. Тесты должны проверять:

- Загрузку страницы и отображение ключевых блоков
- Корректность навигации и ссылок
- Наличие всех заявленных услуг и разделов
- Отсутствие критических ошибок (404, 500, битые ресурсы)

---

## 2. Технологический стек

### 2.1. Выбор стека: Cucumber 7 + Selenide 6 вместо Akita

| Компонент | Версия | Назначение |
|-----------|--------|------------|
| **Java** | 11 / 17 | Язык реализации |
| **Gradle** | 8.x | Система сборки |
| **Cucumber-JVM** | 7.x | BDD-движок (Gherkin) |
| **Selenide** | 6.x | Управление браузером (WebDriver wrapper) |
| **JUnit5** | 5.10.x | Тестовый раннер |
| **Allure** | 2.24+ | Репортинг |
| **WebDriverManager** | 5.x | Автоматическое управление драйверами |

**Почему не Akita (alfa-laboratory/akita):**

Akita — отличный фреймворк, но:

1. **Архивный проект** — последняя версия 4.1.4 от August 2021, репозиторий
   заархивирован (только чтение).
2. **Устаревшие зависимости** — использует Cucumber 1.x (info.cukes),
   который давно не поддерживается. Современный Cucumber 7.x переехал
   в `io.cucumber`.
3. **Избыточность** — Akita предоставляет готовые шаги на русском (DefaultSteps),
   но для тестирования одного сайта проще и прозрачнее написать свои steps
   под конкретные страницы.
4. **Совместимость** — Akita 4.1.4 несовместима с Selenide 6.x и Java 17+.

**Итоговый выбор:** Cucumber 7.x + Selenide 6.x + JUnit5 — современный,
поддерживаемый и широко распространённый стек.

### 2.2. Зависимости (build.gradle)

```groovy
plugins {
    id 'java'
    id 'io.qameta.allure' version '2.11.2'
}

repositories {
    mavenCentral()
}

dependencies {
    testImplementation 'io.cucumber:cucumber-java:7.14.0'
    testImplementation 'io.cucumber:cucumber-junit-platform-engine:7.14.0'
    testImplementation 'com.codeborne:selenide:6.19.0'
    testImplementation 'org.junit.platform:junit-platform-suite:1.10.0'
    testImplementation 'io.qameta.allure:allure-cucumber7-jvm:2.24.0'
    testImplementation 'io.github.bonigarcia:webdrivermanager:5.6.2'
}

test {
    useJUnitPlatform()
    systemProperty 'cucumber.plugin', 'pretty, io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm'
}
```

---

## 3. Структура проекта

```
barbershop-akita-test/
├── build.gradle                          # Сборка
├── settings.gradle                       # Настройки Gradle
├── gradlew / gradlew.bat                # Gradle Wrapper
├── .gitignore                            # Исключения
├── PLAN.md                               # План работ (текущий)
├── docs/                                 # Документация
│   ├── features.md                       #   Фичи сайта
│   ├── overview.md                       #   Этот документ
│   ├── akita-overview.md                 #   Обзор Akita
│   └── test-cases.md                     #   Тест-кейсы (Gherkin)
├── .veai/
│   ├── skills/
│   │   ├── autotester/SKILL.md           #   Навык автотестера
│   │   └── kaiten-plan-maker/SKILL.md    #   Навык планов из Kaiten
│   └── memory/                           #   Memory Bank
└── src/
    └── test/
        ├── java/
        │   └── com/
        │       └── oldboy/
        │           ├── pages/            # Page Objects
        │           │   ├── BasePage.java
        │           │   └── MainPage.java
        │           ├── steps/            # Step Definitions
        │           │   └── MainPageSteps.java
        │           ├── hooks/            # Cucumber Hooks
        │           │   └── WebHooks.java
        │           └── runner/           # Test Runner
        │               └── CucumberRunnerTest.java
        └── resources/
            ├── features/                 # Gherkin-файлы
            │   ├── main-page.feature
            │   └── services.feature
            └── cucumber.properties       # Настройки Cucumber
```

---

## 4. Паттерны

### 4.1. Page Object Model

Каждая страница описывается отдельным классом с Selenide lazy-элементами.

```java
public class MainPage extends BasePage {
    // Lazy-инициализация через Selenide $$ / $
    public static final String URL = "https://oldboybarbershop.com";

    public static SelenideElement logo()        { return $(".header .logo"); }
    public static ElementsCollection services() { return $$(".services .service-item"); }

    public static boolean isLoaded() {
        return logo().isDisplayed();
    }
}
```

### 4.2. Step Definitions (Cucumber)

```java
public class MainPageSteps {
    @Дано("пользователь открыл главную страницу OldBoy Barbershop")
    public void openMainPage() {
        open(MainPage.URL);
    }

    @Тогда("страница загружена и отображается логотип")
    public void checkLogo() {
        MainPage.logo().shouldBe(visible);
    }
}
```

### 4.3. Hooks

```java
public class WebHooks {
    @Before
    public void setUp() {
        Configuration.browser = "chrome";
        Configuration.headless = true;
        Configuration.timeout = 10000;
    }

    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed()) {
            Selenide.screenshot(scenario.getName());
        }
        closeWebDriver();
    }
}
```

### 4.4. Data-Driven тесты

Для проверки всех услуг используем Scenario Outline:

```gherkin
Функционал: Услуги барбершопа
  Структура сценария: Проверка услуги "<Название>"
    Допустим пользователь открыл главную страницу OldBoy Barbershop
    Тогда блок услуг содержит пункт "<Название>" со ссылкой "<Ссылка>"

    Примеры:
      | Название              | Ссылка                                            |
      | Мужские стрижки       | https://oldboybarbershop.com/services/haircut      |
      | Стрижка усов и бороды | https://oldboybarbershop.com/services/beard        |
      | Бритьё бороды и головы| https://oldboybarbershop.com/services/shaving      |
      | Королевское бритьё    | https://oldboybarbershop.com/services/royal-shaving|
```

---

## 5. Правила именования и конвенции

| Элемент | Правило | Пример |
|---------|---------|--------|
| Feature-файл | `kebab-case`, отражает блок | `main-page.feature`, `services.feature` |
| Page Object | `PascalCase` + суффикс `Page` | `MainPage.java`, `ServicesPage.java` |
| Step Definition | `PascalCase` + суффикс `Steps` | `MainPageSteps.java` |
| Gherkin-текст | Русский | `Функционал:`, `Сценарий:`, `Допустим` |
| Cucumber-аннотации | Русские через `cucumber-java-ru` | `@Дано`, `@Когда`, `@Тогда` |
| Пакеты | `com.oldboy.*` | `com.oldboy.pages`, `com.oldboy.steps` |

---

## 6. Запуск тестов

```bash
# Все тесты
./gradlew clean test

# Allure отчёт
./gradlew allureServe

# Определённый feature
./gradlew test --tests "CucumberRunnerTest" -Dcucumber.features="src/test/resources/features/main-page.feature"
```

---

## 7. CI/CD (рекомендация)

- GitHub Actions при создании PR автоматически запускает `gradlew test`
- Allure-отчёт публикуется на GitHub Pages
- В Kaiten статус карточки обновляется после прогона
