# Task 07: Implement BDD Tests

**Type:** Code Modification

## Goal

Implement all smoke test scenarios from `docs/test-cases.md` following `docs/AUTOMATION_PLAN.md` using the project structure from Task 06.

## What to Do

- Create `.feature` files in `autotester/src/test/resources/features/`
  - One file per section: navigation.feature, services.feature, cosmetics.feature, contact.feature, etc.
  - Copy Gherkin scenarios from `docs/test-cases.md`
- Create Page Objects in `com.oldboybarbershop.pages`:
  - `HomePage.java` — main page with hero, services, cosmetics sections
  - `HeaderNavigationPage.java` — nav bar with logo, menu links
  - `FooterPage.java` — footer with contacts, social links
- Create Step Definitions in `com.oldboybarbershop.steps`:
  - `CommonSteps.java` — navigation, page loading, common assertions
  - `HomePageSteps.java` — home page specific steps
- Create Hooks in `com.oldboybarbershop.hooks`:
  - `AkitaHooks.java` — browser setup, scenario context via AkitaScenario
- All tests should verify positive cases (existing elements, correct text, working links)

## Files/Areas

- `autotester/src/test/resources/features/*.feature` — feature files
- `autotester/src/test/java/com/oldboybarbershop/pages/` — Page Objects
- `autotester/src/test/java/com/oldboybarbershop/steps/` — Step Definitions
- `autotester/src/test/java/com/oldboybarbershop/hooks/` — Hooks

## Key Points

- Use Selenide `$()`, `$$()`, `open()`, `shouldBe()` for element interactions
- Use AkitaScenario or direct Selenide for shared state
- Ensure all selectors match the actual site (use data-* attributes, CSS classes, or element text)
- Follow Page Object pattern: each page = one class with element definitions and actions
- Step definitions should be thin — delegate to Page Objects

## Done When

- [ ] All feature files from `docs/test-cases.md` are implemented
- [ ] All Page Objects are created with necessary element selectors
- [ ] All Step Definitions are implemented
- [ ] Project compiles without errors: `./gradlew autotester:compileTestJava`
