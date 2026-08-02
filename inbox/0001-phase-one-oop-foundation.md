# Task 0001 — Phase 1 OOP foundation and learning scaffold

## Objective

Build the first runnable slice of **Menagarium** as a Java 17 and Spring Boot learning project.

This task establishes:

- a Maven/Spring Boot application;
- a small object-oriented domain model;
- five concrete animal types;
- people and enclosure models;
- a few read-only web endpoints;
- architecture and class diagrams;
- tests and an Eclipse debugger walkthrough;
- extension seams for future zoo worlds and an AI assistant.

Keep this first slice intentionally small. Do not attempt to import every CSV row, add a database, build a frontend, or connect to an AI service.

## Starting evidence

The repository currently contains:

- `zoo.csv` — 101 animal records and binary characteristics;
- `class.csv` — class-number-to-animal-class summary data.

Inspect both files before coding. Treat them as source data, not as a finished domain model. Record useful fields and data-quality observations in `docs/data-dictionary.md`. At minimum, note the duplicate `frog` name with different venomous values and entries that may not belong in a real-world animal catalog. Do not silently edit or delete either CSV file.

## Technology constraints

- Java 17
- Maven Wrapper, plus a standard `pom.xml`
- Spring Boot **3.5.16**
- Spring Web
- Spring Boot Test, JUnit 5, and MockMvc
- No database in Phase 1
- No Lombok; write constructors and accessors explicitly so the Java mechanics remain visible
- No external AI SDK and no network call to an AI provider
- Base package: `com.scottiepowell.menagarium`

## Target package structure

Use this as the intended dependency direction. Minor filename adjustments are allowed when justified in the outbox response.

```text
src/main/java/com/scottiepowell/menagarium/
├── MenagariumApplication.java
├── animal/
│   ├── Animal.java
│   ├── Elephant.java
│   ├── Tiger.java
│   ├── Fox.java
│   ├── Kangaroo.java
│   ├── Sloth.java
│   ├── Movement.java
│   ├── MotionType.java
│   ├── EcologicalRole.java
│   └── ThreatLevel.java
├── enclosure/
│   ├── Enclosure.java
│   ├── OpenEnclosure.java
│   ├── ClosedEnclosure.java
│   ├── EnclosureType.java
│   └── EnclosureSafetyPolicy.java
├── people/
│   ├── Person.java
│   ├── Zookeeper.java
│   └── Visitor.java
├── zoo/
│   ├── Zoo.java
│   ├── ZooEnvironment.java
│   └── EarthZooEnvironment.java
├── assistant/
│   └── AssistantGateway.java
└── web/
    ├── AnimalController.java
    ├── ZooController.java
    └── dto/
```

Mirror the production packages under `src/test/java`.

## OOP design

Implement the following relationships and document them in `docs/architecture/phase-01-oop.md`.

```mermaid
classDiagram
    class Animal {
        <<abstract>>
        -String id
        -String name
        -ThreatLevel threatLevel
        -EcologicalRole ecologicalRole
        +move() Movement
    }

    class Elephant
    class Tiger
    class Fox
    class Kangaroo
    class Sloth

    Animal <|-- Elephant
    Animal <|-- Tiger
    Animal <|-- Fox
    Animal <|-- Kangaroo
    Animal <|-- Sloth

    class Movement {
        +int legCount
        +String pace
        +MotionType motionType
        +String description
    }

    Animal --> Movement : produces
```

```mermaid
classDiagram
    class Person {
        <<abstract>>
        -String id
        -String name
    }
    class Zookeeper
    class Visitor
    Person <|-- Zookeeper
    Person <|-- Visitor

    class Enclosure {
        <<abstract>>
        -String id
        -String name
        -List~Animal~ animals
        +addAnimal(Animal)
    }
    class OpenEnclosure
    class ClosedEnclosure
    Enclosure <|-- OpenEnclosure
    Enclosure <|-- ClosedEnclosure
    Enclosure o-- Animal
    Zookeeper --> Enclosure : responsibleFor
    Visitor --> Enclosure : visits
```

```mermaid
classDiagram
    class Zoo {
        -String name
        -ZooEnvironment environment
        -List~Enclosure~ enclosures
    }
    class ZooEnvironment {
        <<interface>>
        +displayName() String
        +habitatRules() String
    }
    class EarthZooEnvironment
    class FantasyZooEnvironment
    class SpaceZooEnvironment
    Zoo *-- ZooEnvironment
    ZooEnvironment <|.. EarthZooEnvironment
    ZooEnvironment <|.. FantasyZooEnvironment : future
    ZooEnvironment <|.. SpaceZooEnvironment : future
```

For Phase 1, implement `EarthZooEnvironment` only. The FantasyZoo and SpaceZoo classes shown above are architectural extension points, not empty production classes.

### Animal behavior

`Animal` must be abstract. Each concrete animal overrides `move()` and returns a `Movement` value containing leg count, pace, motion type, and a fun description.

Use sensible starting behavior:

| Animal | Legs | Pace | Motion type | Ecological role | Threat |
|---|---:|---|---|---|---|
| Elephant | 4 | steady | WALK | PREY | HIGH |
| Tiger | 4 | fast | PROWL | PREDATOR | EXTREME |
| Fox | 4 | quick | TROT | BOTH | MODERATE |
| Kangaroo | 2 | bounding | HOP | PREY | MODERATE |
| Sloth | 4 | very slow | CLIMB | PREY | LOW |

Model ecological role so an animal such as a fox can be both predator and prey. Validate required constructor arguments and reject negative leg counts. Use immutable values where practical.

### Enclosure behavior

- `Enclosure` owns its animal collection and does not expose a mutable internal list.
- `OpenEnclosure` and `ClosedEnclosure` make the requested enclosure distinction visible through polymorphism.
- `EnclosureSafetyPolicy` is a separate collaborator, demonstrating composition and the Single Responsibility Principle.
- The initial policy must reject placing an `EXTREME`-threat predator in an enclosure that already contains prey, or adding prey to one that already contains such a predator.
- Throw a clear domain exception for an unsafe placement; do not use a generic null-pointer or index error.

## Web slice

Use an in-memory catalog seeded with the five concrete animals. Keep controllers thin and return DTOs rather than exposing domain objects directly.

Provide:

- `GET /api/animals` — list the five animals, including movement information;
- `GET /api/animals/{id}` — return one animal or HTTP 404;
- `GET /api/zoo` — return the zoo name, Earth environment, enclosure summaries, and animal count.

No create, update, or delete endpoint is required in this task.

## CSV boundary

Create `docs/data-dictionary.md` with:

- each column from `zoo.csv`;
- the class-number mapping from `class.csv`;
- proposed mapping from relevant CSV fields to the Phase 1 domain;
- fields that do not yet have a home;
- known anomalies and cleanup questions;
- a short Phase 2 recommendation for a CSV adapter.

Do not force all binary CSV attributes into `Animal`. The domain model should express zoo behavior, while a later adapter translates source data into that model.

## Future AI seam

Create only this interface:

```java
public interface AssistantGateway {
    String ask(String question);
}
```

Place it in the `assistant` package and explain in the architecture document that a future REST or Spring AI adapter can implement it. Domain and controller code must not depend on a vendor SDK. Do not create a chatbot endpoint yet.

## Learning deliverables

Create `docs/learning/0001-oop-walkthrough.md` in plain language. It must:

1. point to exact project examples of abstraction, inheritance, encapsulation, polymorphism, and composition;
2. explain why `Animal` is abstract and why `Zoo` composes `ZooEnvironment`;
3. trace one `GET /api/animals` request from controller to polymorphic `move()`;
4. provide an Eclipse debugger exercise with breakpoints in the controller and in at least two `move()` implementations;
5. explain **Step Into**, **Step Over**, **Step Return**, and Eclipse step filters so library internals can be skipped;
6. include five knowledge-check questions;
7. place the answer key in a collapsed `<details>` section so it is not immediately visible.

Do not add intentionally broken production code.

## Tests

At minimum, cover:

- construction and validation of `Movement`;
- each concrete animal's overridden movement;
- polymorphic calls through `List<Animal>`;
- enclosure collection encapsulation;
- allowed and rejected enclosure placement;
- people-to-enclosure relationships;
- Earth zoo composition;
- all three web endpoints, including the not-found case.

Prefer small, named tests that explain behavior. Do not chase an arbitrary coverage percentage.

## Documentation

Create or update:

- `README.md` with project purpose, prerequisites, Eclipse import steps, run/test commands, and endpoint examples;
- `docs/architecture/phase-01-oop.md` with the Mermaid class diagrams above, responsibility notes, dependency direction, and future Earth/Fantasy/Space/AI extension guidance;
- `docs/data-dictionary.md`;
- `docs/learning/0001-oop-walkthrough.md`.

## Validation

Run and report:

```bash
./mvnw test
./mvnw spring-boot:run
```

While the application is running, verify:

```bash
curl -i http://localhost:8080/api/animals
curl -i http://localhost:8080/api/animals/tiger
curl -i http://localhost:8080/api/animals/does-not-exist
curl -i http://localhost:8080/api/zoo
```

Stop the application after verification. Do not leave a background process running.

## Git and mailbox workflow

1. Start from the current `main`.
2. Create and work on branch `codex/0001-phase-one-oop-foundation`.
3. Do not modify the original `zoo.csv` or `class.csv`.
4. Keep changes limited to this task.
5. Create the completion record at:
   `outbox/0001-phase-one-oop-foundation-response.md`
6. The outbox response must report:
   - summary and important design decisions;
   - files changed and why;
   - validation commands and results;
   - manual endpoint results;
   - learning/debugger deliverables;
   - known risks or deferred work;
   - rollback plan;
   - commit SHA and whether the remote branch was verified.
7. Commit with:
   `mailbox: complete task 0001 phase one oop foundation`
8. Push the branch and stop. Do not open or merge a pull request unless explicitly asked.

## Acceptance criteria

- The project builds with Java 17 and the Maven Wrapper.
- All automated tests pass.
- The application starts and all required endpoint checks behave as specified.
- The five animal subclasses demonstrate overriding and polymorphism.
- Enclosure safety behavior is tested and separated from the enclosure entity.
- The domain remains independent of Spring annotations and AI vendor libraries.
- Both original CSV files remain byte-for-byte unchanged.
- Mermaid diagrams match the implemented code.
- The learning guide is usable in Eclipse by a Java/OOP learner.
- The outbox response exists and contains the required evidence.
- Only task-related changes are committed and the feature branch is pushed.
