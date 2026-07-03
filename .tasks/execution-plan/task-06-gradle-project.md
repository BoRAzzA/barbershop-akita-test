# Task 06: Create Gradle/Java Project with Akita

**Type:** Code Modification

## Goal

Create the complete Gradle/Java project structure with Akita framework, Cucumber, and Selenide dependencies configured. The project should compile cleanly and be ready for test implementation.

## What to Do

- Create root project files:
  - `settings.gradle` — include `autotester` module
  - `build.gradle` (root) — minimal root config
- Create `autotester/build.gradle` with dependencies:
  - `com.alfa-laboratory:akita:<version>` (or Alfa Laboratory BOM)
  - `io.cucumber:cucumber-java`
  - `io.cucumber:cucumber-junit-platform-engine`
  - `com.codeborne:selenide`
  - `org.junit.jupiter:junit-jupiter`
  - `org.junit.platform:junit-platform-suite`
  - `io.qameta.allure:allure-cucumber7-jvm`
- Create `autotester/src/test/java/com/oldboybarbershop/` base package
- Create `autotester/src/test/resources/features/` directory
- Create `autotester/src/test/resources/akita.properties` with default settings
- Create `gradlew`, `gradlew.bat`, `gradle/wrapper/gradle-wrapper.properties`
- Create `autotester/src/test/java/com/oldboybarbershop/CucumberRunner.java` — JUnit Platform Suite runner
- Create `autotester/src/test/resources/junit-platform.properties`
- Verify the project compiles: `./gradlew build`

## Files/Areas

- `settings.gradle` — root settings
- `build.gradle` — root build
- `autotester/build.gradle` — module build with all dependencies
- `autotester/src/test/resources/akita.properties`
- `autotester/src/test/resources/junit-platform.properties`
- `autotester/src/test/java/.../CucumberRunner.java`
- Gradle wrapper files

## Key Points

- Use Java 11 or 17 as target
- Akita is a proprietary framework from alfa-laboratory — check the latest version in Maven Central or their docs. If not available, use a comparable setup with raw Cucumber + Selenide + JUnit
- The `akita.properties` should configure: base URL (https://oldboybarbershop.com), browser (chrome), timeout settings
- CucumberRunner must scan `features/` and glue `com.oldboybarbershop.steps`

## Done When

- [ ] `./gradlew autotester:build` compiles without errors
- [ ] All required dependency files exist
- [ ] `akita.properties` is configured
- [ ] CucumberRunner runs without errors (even if no features yet)
