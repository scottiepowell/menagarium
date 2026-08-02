# Package-level PlantUML diagrams

These diagrams complement the top-level overview in `../menagarium-domain.puml`.

Each diagram gives full detail for one Java package and shows outside types only where they explain a real dependency. This keeps a learner from having to read the entire system at once.

| Package | Diagram | Focus |
| --- | --- | --- |
| application | [application.puml](application.puml) | Spring Boot entry point |
| animal | [animal.puml](animal.puml) | Abstract `Animal`, species, movement, and role/threat enums |
| enclosure | [enclosure.puml](enclosure.puml) | Ownership of animals and safety-policy collaboration |
| people | [people.puml](people.puml) | `Person`, `Zookeeper`, and `Visitor` |
| zoo | [zoo.puml](zoo.puml) | Zoo ownership and environment extension point |
| web | [web.puml](web.puml) | Controllers, catalog, and API response DTOs |
| assistant | [assistant.puml](assistant.puml) | Future AI integration seam |

For exact response-field conversion, also see `../menagarium-web-mapping.puml`.

## Reading order

1. Start with `animal.puml`.
2. Read `enclosure.puml` and `zoo.puml` to see ownership and containment.
3. Read `people.puml`.
4. Finish with `web.puml` and the detailed web mapping diagram.
