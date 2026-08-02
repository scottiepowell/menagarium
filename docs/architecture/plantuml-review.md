# PlantUML architecture review

The authoritative diagram source is [`menagarium-domain.puml`](menagarium-domain.puml).

## Preview in Eclipse

1. Open `docs/architecture/menagarium-domain.puml`.
2. Use the installed PlantUML plug-in's preview action or view.
3. Confirm the diagram renders without a syntax error.
4. Refresh the preview after saving changes.

Plug-in menu names vary, so use the PlantUML action exposed by your installed Eclipse plug-in rather than assuming a particular vendor-specific menu.

## What to review

Check the diagram against the Java source:

- Every production Java type appears in the correct package.
- Solid inheritance arrows point from subclasses to abstract base classes.
- Dashed realization arrows point from implementations to interfaces.
- Composition and collection relationships match object ownership.
- Controller arrows reflect actual constructor dependencies.
- Records and enums have the correct stereotypes or shapes.
- Future FantasyZoo, SpaceZoo, and AI work appears only as labeled notes until implemented.
- The diagram remains readable and does not become a substitute for smaller, behavior-focused diagrams when the application grows.

## Continuing validation

Run:

```powershell
.\mvnw.cmd clean test
```

`PlantUmlDocumentationTest` scans `src/main/java` and fails if any production Java filename is not mentioned in the authoritative PlantUML source. This catches common diagram drift when a class, interface, enum, or record is added.

The test checks type coverage, not architectural truth. During review, still verify relationships, multiplicities, package placement, and future-work labels visually.

## Change rule

Any task with an architectural impact must update the diagram, its tests when necessary, and the task's outbox evidence in the same commit. A task with no architectural impact must explicitly record that no PlantUML change was required.
