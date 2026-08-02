# Phase 1 architecture

```mermaid
classDiagram
class Animal { <<abstract>> -String id -String name -ThreatLevel threatLevel -EcologicalRole ecologicalRole +move() Movement }
Animal <|-- Elephant
Animal <|-- Tiger
Animal <|-- Fox
Animal <|-- Kangaroo
Animal <|-- Sloth
Animal --> Movement : produces
class Movement { +int legCount +String pace +MotionType motionType +String description }
```

```mermaid
classDiagram
class Person { <<abstract>> -String id -String name }
Person <|-- Zookeeper
Person <|-- Visitor
class Enclosure { <<abstract>> -List~Animal~ animals +addAnimal(Animal) }
Enclosure <|-- OpenEnclosure
Enclosure <|-- ClosedEnclosure
Enclosure o-- Animal
Zookeeper --> Enclosure : responsibleFor
Visitor --> Enclosure : visits
```

```mermaid
classDiagram
class Zoo { -ZooEnvironment environment -List~Enclosure~ enclosures }
class ZooEnvironment { <<interface>> +displayName() String +habitatRules() String }
Zoo *-- ZooEnvironment
ZooEnvironment <|.. EarthZooEnvironment
class FantasyZooEnvironment : future
class SpaceZooEnvironment : future
```

Domain packages contain no Spring or vendor AI annotations. `web` maps the catalog to DTOs; `ZooCatalog` is the Spring composition root for the sample data. `EnclosureSafetyPolicy` owns compatibility decisions while `Enclosure` owns its private collection. A future Fantasy or Space environment implements `ZooEnvironment`; a REST or Spring AI adapter can implement `AssistantGateway` without coupling controllers or domain code to a vendor SDK.
