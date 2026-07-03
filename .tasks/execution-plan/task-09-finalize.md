# Task 09: Finalize Project — gitignore, Agents.md, docs Structure, Branch, PR, Kaiten

**Type:** Plan Management

## Goal

Complete the project by creating `.gitignore`, `Agents.md`, organizing `/docs`, creating a Git branch, opening a Pull Request, and updating the Kaiten card.

## What to Do

1. **Create `.gitignore`** for Java/Gradle project:
   - Ignore: `build/`, `.gradle/`, `*.class`, `*.jar`, `*.log`, `allure-results/`, `.idea/` (optional), `*TestReport/`, `gradle/wrapper/gradle-wrapper.jar` (keep wrapper jar by convention? — check team preference)
2. **Create `Agents.md`** in project root:
   - List all Veai agents used in the project
   - Describe their roles and capabilities (autotester, QA agent, etc.)
3. **Organize `/docs`**:
   - Move documentation MD files to `/docs`
   - Ensure `Agents.md` stays in root
   - Structure: `docs/features.md`, `docs/overview.md`, `docs/test-cases.md`, `docs/AUTOMATION_PLAN.md`, `docs/reports/`
4. **Create Git branch**:
   - Branch name: `test/participant_<5 случайных цифр>`
   - Commit all changes
5. **Create Pull Request** to `main`:
   - PR title describing the work
   - PR description: summary of work done, test results, highlights
   - Add comment to the PR with the test report summary
6. **Move Kaiten card** to «Готово»:
   - Card ID: 66766654
   - Use Kaiten MCP if available (`.mcp.json` has kaiten config)

## Files/Areas

- `.gitignore` — create/update
- `Agents.md` — create in root
- `docs/` — organize files
- Git: create branch, commit, push, PR
- Kaiten: move card 66766654

## Key Points

- Use the Kaiten MCP tool for card operations if available (configured in `.mcp.json`)
- The branch naming convention from PLAN.md: `test/participant_<5случ.цифр>`
- PR should include the test report as a comment
- All documentation must be in `/docs` except `Agents.md` (root) and `PLAN.md` (root)

## Done When

- [ ] `.gitignore` exists and covers Java/Gradle/Akita artifacts
- [ ] `Agents.md` exists in project root
- [ ] All documentation MD files are in `/docs`
- [ ] Branch created, all changes committed and pushed
- [ ] PR created with description and test report comment
- [ ] Kaiten card 66766654 moved to «Готово»
