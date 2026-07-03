# Akita Framework — Обзор

**Akita** — BDD-библиотека шагов для тестирования веб-приложений на основе **Cucumber JVM** и **Selenide**. Разработана в Альфа-Банке (alfa-laboratory). Тесты пишутся на **русском языке** в Gherkin-нотации и одновременно служат пользовательской документацией.

> Репозиторий: https://github.com/alfa-laboratory/akita  
> Шаблон проекта: https://github.com/alfa-laboratory/akita-testing-template  
> Последняя версия: **4.1.4** (August 2021, архивный репозиторий)  
> Лицензия: Apache-2.0

---

## Архитектура

Akita построена по модульному принципу на стеке:

```
┌─────────────────────────────────────┐
│         Feature-файлы (.feature)    │  ← Gherkin-сценарии на русском
├─────────────────────────────────────┤
│      Cucumber-JVM (runtime)         │  ← Парсинг сценариев, связка шагов
├─────────────────────────────────────┤
│  DefaultSteps / DefaultApiSteps     │  ← Готовые библиотеки шагов Akita
├─────────────────────────────────────┤
│  AkitaPage / AkitaScenario          │  ← PageObject + хранилище переменных
├─────────────────────────────────────┤
│        Selenide (WebDriver)         │  ← Управление браузером
├─────────────────────────────────────┤
│    CustomDriverProvider / Proxy     │  ← Кастомные настройки драйвера
└─────────────────────────────────────┘
```

### Зависимости (автоматически подтягиваются с Akita)

| Компонент | Назначение |
|-----------|------------|
| **Selenide** | Управление браузером, поиск элементов |
| **Cucumber-JVM** | BDD-движок (cucumber-java, cucumber-core) |
| **Rest-Assured** | REST API-тестирование |
| **Guice** | Dependency Injection |
| **WireMock** | Мокирование HTTP-сервисов |
| **Lombok** | Генерация кода (геттеры, сеттеры) |
| **Gradle** | Система сборки |

---

## Ключевые компоненты

### 1. AkitaPage (Page Object Model)

Базовый класс для описания страниц. Каждая страница наследуется от `AkitaPage`.

**Принципы:**
- Страница описывается как Java-класс с аннотацией `@Name("Русское название")`
- Элементы страницы — поля типа `SelenideElement` или `List<SelenideElement>` с аннотациями `@FindBy` (Selenide) и `@Name` (русское имя)
- При инициализации проверяется загрузка всех обязательных (не `@Optional`) элементов

```java
@Name("Депозиты")
public class DepositsPage extends AkitaPage {

    @FindBy(css = ".deposit_open")
    @Name("Открыть депозит")
    private SelenideElement depositOpenButton;

    @Optional
    @FindBy(css = ".deposit_close")
    @Name("Закрыть депозит")
    private SelenideElement depositCloseButton;

    @Hidden
    @FindBy(css = ".deposit_list")
    @Name("Список депозитов")
    private List<SelenideElement> depositList;
}
```

**Аннотации элементов:**

| Аннотация | Назначение |
|-----------|------------|
| `@Name("текст")` | Русскоязычное имя для поиска по шагам |
| `@Optional` | Элемент НЕ обязателен для загрузки страницы |
| `@Hidden` | Элемент НЕ должен отображаться при загрузке |

**Инициализация страницы:**
```java
// Установка текущей страницы
DepositsPage page = (DepositsPage) getCurrentPage();
akitaScenario.setCurrentPage(page.initialize().appeared());

// Получение страницы без смены текущей
DepositsPage page = akitaScenario.getPage(DepositsPage.class);

// withPage — лямбда-стиль
withPage(TestPage.class, page -> {
    // действия с page
});
```

**Доступ к элементам:**
```java
// По русскому имени (из аннотации @Name)
akitaScenario.getCurrentPage().getElement("Открыть депозит");
akitaScenario.getCurrentPage().getElementsList("Список депозитов");
```

### 2. AkitaScenario (хранилище сценария)

**Singleton** на каждый сценарий. Хранит:
- Текущую страницу
- Переменные (хранилище `key-value` для передачи данных между шагами)

```java
AkitaScenario akitaScenario = AkitaScenario.getInstance();

// Сохранить значение
akitaScenario.setVar("username", "test_user");

// Прочитать значение
String username = (String) akitaScenario.getVar("username");
```

### 3. DefaultSteps (UI-шаги)

Готовые шаги для взаимодействия с веб-интерфейсом. С их помощью можно писать сценарии **без единой строки Java-кода**.

```gherkin
Функционал: Страница депозитов
  Сценарий: Открытие депозита
    Допустим совершен переход на страницу "Депозиты" по ссылке "depositsUrl"
    Когда выполнено нажатие на кнопку "Открыть депозит"
    Тогда страница "Открытие депозита" загрузилась
```

### 4. DefaultApiSteps (API-шаги)

Готовые шаги для тестирования REST API: GET, POST, PUT, DELETE.

```gherkin
Когда отправлен GET запрос "/api/users"
Тогда код ответа равен 200
```

### 5. InitialSetupSteps (хуки)

Управление жизненным циклом браузера:
- Создание браузера перед сценарием
- Закрытие после сценария
- Снятие скриншотов

### 6. CustomDriverProvider (кастомный драйвер)

Запуск с кастомными настройками браузера:

```bash
./gradlew clean test -Pbrowser=chrome -PbrowserVersion=64.0 -PremoteUrl=http://remote/url -Pwidth=1200 -Pheight=800 -Pheadless=true
```

- Если `remoteUrl` не указан — локальный запуск
- Если `headless=true` — Chrome/Firefox в headless-режиме

### 7. Блоки (Page Elements)

Поддержка вложенных блоков на странице:

```java
@FindBy(className = "header")
@Name("Шапка страницы")
public HeaderBlock header;
```

Блоки учитываются при проверке загрузки страницы.

---

## Используемые паттерны

| Паттерн | Реализация в Akita |
|---------|-------------------|
| **Page Object Model** | `AkitaPage` — каждая страница = класс |
| **Page Element** | Блоки (вложенные объекты страниц) |
| **Scenario Context** | `AkitaScenario` — хранилище переменных сценария |
| **Singleton** | `AkitaScenario.getInstance()` |
| **Fluent/Chain** | `page.initialize().appeared()` |
| **Lazy Proxy** | Selenide-элементы (поиск при обращении) |
| **Repository** | YAML-файлы для тестовых данных |
| **Builder** | Page Object через аннотации |

---

## Работа с данными

### Application Properties

Файл `src/main/resources/application.properties`:
```properties
waitingAppearTimeout=150000
har=some.test.har
trustAllServers=true
```

### YAML-данные

Хранение тестовых данных в YAML-файлах:

```java
// Чтение в JsonNode
JsonNode data = YamlDataLoader.readDataToJsonNode("testData.yml", "alfabank");
String inn = data.at("/details/inn").asText();

// Десериализация в POJO
BankInfo bankInfo = YamlDataLoader.readDataToClassType("testData.yml", BankInfo.class, "alfabank");

// Слияние нескольких YAML-файлов
JsonNode common = YamlDataLoader.readDataToJsonNode("testData.yml", "settings");
JsonNode dev = YamlDataLoader.readDataToJsonNode("testData_dev.yml", "settings");
dev = YamlDataLoader.mergeNodes(common, dev);
```

### Переменные сценария

```gherkin
Тогда верно что "amountToPay == amountMonthly + penalty + 100"
```

---

## Пример структуры тестового проекта

```
project-root/
├── build.gradle
├── settings.gradle
├── gradle.properties
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   ├── pages/           ← Page Object классы
│   │   │   │   └── MainPage.java
│   │   │   ├── steps/           ← Пользовательские шаги (опционально)
│   │   │   │   └── CustomSteps.java
│   │   │   └── restBodies/      ← Тела REST-запросов (файлы)
│   │   └── resources/
│   │       ├── application.properties
│   │       └── testData.yml     ← YAML-данные
│   └── test/
│       └── java/
│           └── features/        ← .feature файлы
│               └── main-page.feature
├── specs/                       ← Galen Framework (верстка)
│   └── images/
└── gradle/wrapper/
```

---

## Подключение зависимостей (Gradle)

```groovy
// build.gradle
plugins {
    id 'java'
    id 'ru.alfalab.gradle.cucumber-reporting' version '0.1.0'
    id 'ru.alfalab.gradle.cucumber-parallel-test' version '0.3.1'
}

repositories {
    mavenCentral()
}

dependencies {
    // Akita — BDD библиотека шагов
    implementation 'ru.alfabank:akita:4.1.4'

    // Cucumber
    implementation 'info.cukes:cucumber-java:1.2.5'
    implementation 'info.cukes:cucumber-core:1.2.5'

    // Selenide (управление браузером)
    implementation 'com.codeborne:selenide:5.11.1'

    // REST-assured
    implementation 'io.rest-assured:rest-assured:4.2.0'

    // Lombok
    compileOnly 'org.projectlombok:lombok:1.18.12'
    annotationProcessor 'org.projectlombok:lombok:1.18.12'

    // Test engine
    testImplementation 'junit:junit:4.13'
    testImplementation 'info.cukes:cucumber-junit:1.2.5'
}

// Настройка генератора раннеров
generateRunner {
    glue = ["ru.alfabank.steps", "steps"]
}
```

**Важно:** Akita — архивный проект, последняя версия 4.1.4 использует устаревшие `info.cukes` (Cucumber 1.x). Для новых проектов рекомендуется использовать современный стек: **Cucumber 7.x + Selenide 6.x** без Akita, либо форкнуть Akita и обновить зависимости.

---

## Запуск тестов

```bash
# Локальный запуск в Chrome
./gradlew clean test -Dbrowser=chrome

# Headless-режим
./gradlew clean test -Dbrowser=chrome -Pheadless=true

# С генерацией Allure-отчёта (при наличии плагина)
./gradlew clean test generateCucumberReport
```

---

## Готовые шаги (примеры использования)

```gherkin
# UI-шаги (DefaultSteps)
Допустим совершен переход на страницу "Главная" по ссылке "https://oldboybarbershop.com"
Когда выполнено нажатие на кнопку "Записаться"
Тогда страница "Услуги" загрузилась
И элемент "Стоимость" содержит текст "от 2000 ₽"
И checkbox "Согласие" отмечен
И страница соответствует ожидаемой спецификации "main-page.spec"

# API-шаги (DefaultApiSteps)
Когда отправлен GET запрос "/api/services"
Тогда код ответа равен 200
И в ответе содержится строка "haircut"

# Проверка выражений
Тогда верно что "totalPrice == servicePrice * discountRate"
```
