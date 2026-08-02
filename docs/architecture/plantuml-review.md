# PlantUML architecture review

There are two complementary diagrams:

- [`menagarium-domain.puml`](menagarium-domain.puml) is the authoritative class and package relationship diagram.
- [`menagarium-web-mapping.puml`](menagarium-web-mapping.puml) is the focused request/DTO mapping diagram. It explains which domain getter or method supplies each API response field.

Keep the domain diagram readable. Put detailed API field conversions in the mapping diagram rather than adding them all to the domain diagram.

## Preview in Eclipse

1. Open either `.puml` file.
2. Use the installed PlantUML plug-in's preview action or view.
3. Confirm the diagram renders without a syntax error.
4. Refresh the preview after saving changes.

Plug-in menu names vary, so use the PlantUML action exposed by your installed Eclipse plug-in rather than assuming a particular vendor-specific menu.

## What to review

Check the diagram against the Java source:

- Every production Java type appears in the correct package in the authoritative domain diagram.
- Solid inheritance arrows point from subclasses to abstract base classes.
- Dashed realization arrows point from implementations to interfaces.
- Composition and collection relationships match object ownership.
- Controller arrows reflect actual constructor dependencies.
- The mapping diagram identifies the source method or field for each response field.
- Records and enums have the correct stereotypes or shapes.
- Future FantasyZoo, SpaceZoo, and AI work appears only as labeled notes until implemented.
- The diagram remains readable and does not become a substitute for smaller, behavior-focused diagrams when the application grows.

The legend on each diagram defines the multiplicities, relationship arrows, and stereotypes used there. In standard UML, both inheritance and interface realization use hollow triangles; realization is the dashed version.

## Continuing validation

Run:

```powershell
.\mvnw.cmd clean test
```

`PlantUmlDocumentationTest` scans `src/main/java` and fails if any production Java filename is not mentioned in the authoritative PlantUML source. This catches common diagram drift when a class, interface, enum, or record is added.

The test checks type coverage, not architectural truth. During review, still verify relationships, multiplicities, package placement, field mappings, and future-work labels visually.

## Change rule

Any task with an architectural impact must update the relevant diagram, its tests when necessary, and the task's outbox evidence in the same commit. A task with no architectural impact must explicitly record that no PlantUML change was required.
