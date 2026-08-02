package com.scottiepowell.menagarium.architecture;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Stream;

import org.junit.jupiter.api.Test;

class PlantUmlDocumentationTest {

    private static final Path SOURCE_ROOT =
            Path.of("src", "main", "java", "com", "scottiepowell", "menagarium");

    private static final Path DIAGRAM =
            Path.of("docs", "architecture", "menagarium-domain.puml");

    @Test
    void diagramHasPlantUmlBoundaries() throws IOException {
        String diagram = Files.readString(DIAGRAM);

        assertTrue(diagram.contains("@startuml"), "diagram must contain @startuml");
        assertTrue(diagram.contains("@enduml"), "diagram must contain @enduml");
    }

    @Test
    void diagramMentionsEveryProductionJavaType() throws IOException {
        String diagram = Files.readString(DIAGRAM);
        List<String> missingTypes;

        try (Stream<Path> paths = Files.walk(SOURCE_ROOT)) {
            missingTypes = paths
                    .filter(path -> path.getFileName().toString().endsWith(".java"))
                    .map(path -> path.getFileName().toString())
                    .map(filename -> filename.substring(0, filename.length() - ".java".length()))
                    .filter(typeName -> !containsTypeName(diagram, typeName))
                    .sorted()
                    .toList();
        }

        assertTrue(
                missingTypes.isEmpty(),
                () -> "PlantUML diagram is missing production types: " + missingTypes);
    }

    private boolean containsTypeName(String diagram, String typeName) {
        Pattern typePattern =
                Pattern.compile("\\b" + Pattern.quote(typeName) + "\\b");

        return typePattern.matcher(diagram).find();
    }
}
