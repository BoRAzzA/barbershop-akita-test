# Task 03: Create Gherkin Test Cases in docs/test-cases.md

**Type:** Exploration

## Goal

Based on the site structure from Task 01, create a comprehensive set of test cases in Gherkin notation (`.feature` style format) for smoke testing oldboybarbershop.com.

## What to Do

- Analyze the features documented in `docs/features.md`
- Write smoke test scenarios for each major section:
  - Navigation: header links work, logo leads to home, menu items navigate correctly
  - Hero section: content loads, CTA buttons work
  - Services: all service cards present, links go to correct pages
  - Cosmetics/products: product grid renders, links work
  - Franchise map: map section loads, region info displays
  - Mobile app: app store links work
  - Footer: social links, contacts, legal info
- Write each scenario in proper Given/When/Then Gherkin format
- Focus on positive smoke scenarios (not negative/error cases)

## Files/Areas

- `docs/test-cases.md` — create with full Gherkin scenarios

## Key Points

- Use proper Gherkin syntax: Feature, Scenario, Given, When, Then, And
- 1–3 scenarios per section, ~15–20 scenarios total
- Scenarios should be automatable (can be mapped to Selenide commands)
- Each scenario must have: title, description, steps, expected results

## Done When

- [ ] `docs/test-cases.md` contains smoke test scenarios in Gherkin format
- [ ] All major sections of the site are covered
- [ ] Each scenario has clear, actionable Given/When/Then steps
- [ ] Scenarios are feasible for Selenide automation
