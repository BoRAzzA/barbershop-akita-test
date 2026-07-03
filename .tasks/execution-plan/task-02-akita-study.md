# Task 02: Study Akita Framework and Create docs/overview.md

**Type:** Exploration

## Goal

Study the Akita testing framework (https://github.com/alfa-laboratory/akita) and create a comprehensive overview document that describes its architecture, key components, and usage patterns.

## What to Do

- Explore the Akita GitHub repository architecture
- Understand its build system (Gradle multi-module)
- Study core components: AkitaScenario, DomainUnit, Action, Assertion, AkitaModule, Suite
- Understand the BDD approach: how Akita wraps Cucumber + Selenide
- Study test structure: features, step definitions, hooks, configuration
- Document the patterns used: Page Object, business oriented testing, readability-first approach
- Create `docs/overview.md` with the analysis

## Files/Areas

- `docs/overview.md` — create this file

## Key Points

- Focus on what makes Akita different from raw Cucumber/Selenide
- Document how AkitaScenario works as a shared state container
- Note the Domain/Unit/Action/Assertion pattern
- Include a section on project setup and dependency configuration
- Focus on version compatibility: Java 11+, Gradle

## Done When

- [ ] `docs/overview.md` exists with clear architecture description
- [ ] Key Akita components are documented
- [ ] Setup instructions for a new project are included
- [ ] The BDD/test lifecycle is explained
