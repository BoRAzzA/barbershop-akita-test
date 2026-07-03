# Task 08: Run Tests and Generate Report

**Type:** Verification

## Goal

Run all automated smoke tests, capture results, and generate a test report in `docs/reports/`.

## What to Do

- Run tests: `./gradlew autotester:test` (or equivalent Cucumber runner)
  - If Selenide tests open a real browser, ensure Chrome/Chromedriver is available
  - If GUI is not available, configure headless mode in `akita.properties`: `selenide.browser=chrome` + headless args
- Capture the test output:
  - Number of scenarios: passed, failed, skipped
  - Execution time
  - Any error messages and stack traces
- Generate `docs/reports/test-report.md` with formatted results
- If Allure is configured and reports are generated, note the report location
- If tests fail, document the failures clearly (but do not fix them in this task)

## Files/Areas

- `docs/reports/test-report.md` — create with test results
- Test runner output (console)

## Key Points

- Use `--info` or `--stacktrace` flags if tests fail, to capture full error details
- Report format: table with scenario name, status, duration, error (if any)
- If tests cannot run (e.g., no browser), document the blocker

## Done When

- [ ] Tests have been executed (all pass or fail is acceptable)
- [ ] `docs/reports/test-report.md` contains formatted results
- [ ] Total scenarios, pass/fail/skip counts are reported
- [ ] Failures (if any) have clear error descriptions
