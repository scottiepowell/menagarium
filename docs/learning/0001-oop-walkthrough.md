# OOP walkthrough: Phase 1

**Abstraction:** `animal/Animal.java` and `people/Person.java` define common contracts without representing a generic animal or person. **Inheritance:** `Tiger` extends `Animal`; `Visitor` extends `Person`. **Encapsulation:** `Enclosure.getAnimals()` returns an immutable copy. **Polymorphism:** an `Animal` reference invokes the correct subclass `move()`. **Composition:** `Zoo` receives a `ZooEnvironment`, and `Enclosure` receives an `EnclosureSafetyPolicy`.

`Animal` is abstract because every animal has shared identity and risk fields but its movement is species-specific. `Zoo` composes `ZooEnvironment` so Earth rules can later be replaced with Fantasy or Space rules without subclassing every zoo.

A `GET /api/animals` request enters `AnimalController.all`, gets the in-memory list from `ZooCatalog`, maps each item through `AnimalResponse.from`, then calls `animal.move()`. Java dispatches that call to `Elephant.move`, `Tiger.move`, and so on.

In Eclipse, import as a Maven project and start in Debug mode. Put breakpoints in `AnimalController.all`, `Elephant.move`, and `Tiger.move`; request `/api/animals` in a browser. Use **Step Into** to enter the next method, **Step Over** to execute a line without entering it, and **Step Return** to finish the current method. Configure Eclipse Java step filters (Preferences > Java > Debug > Step Filtering) for `java.*`, `org.springframework.*`, and `com.fasterxml.*` to skip library internals.

Knowledge check:

1. Why cannot `Animal` be constructed directly?
2. Which class decides unsafe placements?
3. How does the controller avoid returning domain objects?
4. What enables another zoo world?
5. Which debug command finishes the current method?

<details><summary>Answer key</summary>

1. It has no single correct movement behavior. 2. `EnclosureSafetyPolicy`. 3. `AnimalResponse` DTOs. 4. The `ZooEnvironment` interface. 5. Step Return.
</details>
