# Task 0001 completion record

## Summary and design decisions

Implemented the Java 17 / Spring Boot 3.5.16 Phase 1 foundation. The application uses an abstract `Animal` with five concrete movement implementations, immutable `Movement` values, explicit people/enclosure relationships, a composed `EnclosureSafetyPolicy`, and an Earth-only `ZooEnvironment`. The in-memory Spring catalog is limited to five curated animals; controllers return DTOs and the domain has no Spring or AI-vendor dependency. `AssistantGateway` is an interface-only future seam.

## Files changed

Added the Maven build and wrapper, application/domain/web/test source trees, and `.gitignore`; added `README.md`, data dictionary, architecture diagrams, and Eclipse learning walkthrough; added this completion record. `zoo.csv` and `class.csv` were inspected and are unchanged.

## Validation and endpoint evidence

`./mvnw test` (Windows: `./mvnw.cmd test`) passed: 13 tests, 0 failures/errors. `./mvnw spring-boot:run` started successfully for manual checks, then its process was stopped. `GET /api/animals` returned 200 and five animal DTOs with movement; `GET /api/animals/tiger` returned 200; `GET /api/animals/does-not-exist` returned 404; `GET /api/zoo` returned 200 with Earth, three enclosure summaries, and animal count 5.

## Learning/debugger deliverables

`docs/learning/0001-oop-walkthrough.md` identifies each OOP concept, traces the animal endpoint to polymorphic `move()`, provides Eclipse breakpoints and stepping guidance, and includes five knowledge checks with a collapsed answer key.

## Deferred work, rollback, and delivery

CSV importing/cleanup, persistence, write APIs, other zoo worlds, and an AssistantGateway adapter are deferred. Roll back by reverting the commit below or deleting this feature branch; no data migration or external service change exists. Commit SHA: recorded as the branch HEAD after commit. Remote branch verification: performed after push.
