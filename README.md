# Java OOP Programs

Four small Java projects that practise object-oriented programming and file handling. Each folder runs on its own.

| Project | What it shows | Main class |
|---|---|---|
| [geometry-shapes](geometry-shapes) | A three-level class hierarchy: abstract 2D and 3D shapes, with area and volume worked out through polymorphism | `ShapeDemo` |
| [restaurant](restaurant) | An abstract `Restaurant` class extended by a real menu, location and tax calculation | `RestaurantDemo` |
| [file-tools](file-tools) | Reading, writing and searching text files, with exception handling | `LineReverser`, `FileInfo`, `Gradebook` |
| [bank-account](bank-account) | Encapsulation, with checks on deposits and withdrawals | `BankAccountDemo` |

## Class design: geometry-shapes

```mermaid
classDiagram
    Shape <|-- TwoDimensionalShape
    Shape <|-- ThreeDimensionalShape
    TwoDimensionalShape <|-- Circle
    TwoDimensionalShape <|-- Square
    TwoDimensionalShape <|-- Triangle
    ThreeDimensionalShape <|-- Sphere
    ThreeDimensionalShape <|-- Cube
    ThreeDimensionalShape <|-- Cylinder
```

## Run one

You need a Java Development Kit (JDK).

```bash
cd geometry-shapes
javac *.java
java ShapeDemo
```

For the other projects, change the folder and use the main class from the table.
