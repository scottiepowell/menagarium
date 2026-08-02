# Menagarium repository instructions

These instructions apply to the entire repository.

## Learning-first Java

- Keep Java, XML, Markdown, and PlantUML files conventionally formatted and readable.
- Never collapse a class, test, POM, or diagram onto one line.
- Prefer explicit code over code-generation shortcuts so Java and OOP mechanics remain visible.
- When behavior changes, add or update focused tests and explain the relevant OOP concept in the matching learning documentation.

## Inbox and outbox workflow

- Execute one numbered inbox task at a time on its named feature branch.
- Treat the inbox acceptance criteria as the delivery contract.
- Create the matching outbox response before completion.
- The outbox must include files changed, design decisions, validation results, endpoint evidence when applicable, deferred work, rollback guidance, the exact commit SHA, and remote verification status.

## PlantUML architecture contract

The authoritative class diagram is:

`docs/architecture/menagarium-domain.puml`

Whenever a task adds, removes, renames, or materially changes a production class, interface, enum, record, inheritance relationship, composition relationship, package boundary, controller dependency, or architectural extension point:

1. Update the PlantUML source in the same change.
2. Keep the diagram consistent with implemented code. Show unimplemented ideas only in notes explicitly labeled as future work.
3. Update `docs/architecture/plantuml-review.md` if rendering or review instructions change.
4. Keep `PlantUmlDocumentationTest` enabled and passing. Do not weaken its production-type coverage to make a change pass.
5. Render or preview the diagram with PlantUML when available and report the result. If PlantUML is unavailable, state that syntax/rendering was not visually verified.
6. Include a `PlantUML impact` section in the outbox response. If no diagram change was needed, state why.

The automated test proves that every production Java type is mentioned by the diagram. Human review must still confirm that arrows, multiplicities, stereotypes, packages, and notes accurately describe the design.

## Completion checks

On Windows:

```powershell
.\mvnw.cmd clean test
```

On Linux or macOS:

```bash
./mvnw clean test
```

For web changes, start the application, verify the affected endpoints, and stop it afterward. Do not claim completion when tests fail, the PlantUML synchronization test fails, or required validation was not performed.
