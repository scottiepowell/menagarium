# CSV data dictionary

`zoo.csv` has 101 records. Its columns are `animal_name`; binary traits `hair`, `feathers`, `eggs`, `milk`, `airborne`, `aquatic`, `predator`, `toothed`, `backbone`, `breathes`, `venomous`, `fins`, `tail`, `domestic`, `catsize`; numeric `legs`; and `class_type`.

`class.csv` maps 1 Mammal (41 species), 2 Bird (20), 3 Reptile (5), 4 Fish (13), 5 Amphibian (4), 6 Bug (8), and 7 Invertebrate (10), including a comma-separated name list.

Phase 1 could map `animal_name` to `Animal.name`, `predator` to a preliminary ecological role, and `legs` to `Movement.legCount`; its curated species set instead owns the behavior and safety values. The remaining traits, class number, and class list have no domain home yet: they belong behind a Phase 2 CSV adapter, where validation and a source-record DTO can preserve raw facts separately from zoo behavior.

Known cleanup questions: `frog` occurs twice with different `venomous` values. The data includes `girl`, `calf`, `pussycat`, and category-like or ambiguous entries rather than a clean real-world species catalog. Do not silently correct the source files; resolve their meaning and identifiers during adapter design.
