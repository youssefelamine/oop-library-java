<<<<<<< HEAD

# OOP Library Demo (Java)

This repository is a compact, educational Java library that demonstrates core object-oriented programming (OOP) principles with small, focused examples you can read, run, and extend.

**What this project contains**
- `src/main/java/com/example/ooplibrary/core` — `Shape`, `Circle`, `Rectangle`, `Renderer` (geometry examples)
- `src/main/java/com/example/ooplibrary/animals` — `Animal`, `Dog`, `Cat` (behavioral examples)
- `src/main/java/com/example/ooplibrary/LibraryDemo.java` — a minimal `main` showing library usage
- `src/test/java` — JUnit 5 tests that demonstrate expected behavior and how to test OOP code
- `pom.xml` — Maven build file with dependencies (JUnit 5, Guava, Apache Commons)

**Goals**
- Teach and demonstrate OOP concepts with small, self-contained classes.
- Provide runnable examples and tests so you can experiment quickly.
- Be easy to import into an IDE (VSCode) or build from the command line with Maven.

## Design & Project Structure

The code is intentionally small and pedagogical. Packages and responsibilities:

- `com.example.ooplibrary.core` — geometric shapes and a `Renderer` that operates on the `Shape` abstraction.
	- `Shape` (interface): abstraction of geometric shapes exposing `area()` and `perimeter()`.
	- `Circle` / `Rectangle` (concrete classes): encapsulate state (`radius`, `width`, `height`) and validate in setters.
	- `Renderer` (utility): accepts `List<Shape>` and demonstrates polymorphism by calling `area()` and `perimeter()` on each element.

- `com.example.ooplibrary.animals` — simple class hierarchy showing behavioral polymorphism.
	- `Animal` (abstract class): shared fields and abstract method `speak()`.
	- `Dog`, `Cat` (concrete subclasses): override `speak()` with specific behavior.

- `com.example.ooplibrary.utils` — small helper utilities (e.g., `MathUtils`).

## OOP Principles — code mapping

- Abstraction: `Shape` and `Animal` declare the external API without exposing implementation details.
- Encapsulation: concrete classes keep state `private`/`protected` and expose controlled setters/getters with validation.
- Inheritance & Reuse: `Dog` and `Cat` extend `Animal` to reuse fields and common behavior.
- Polymorphism: `Renderer.renderShapes(List<Shape>)` and code that holds `List<Animal>` use base types to treat many concrete types uniformly.

## Example: Build, run, and expected output

Build and run tests (terminal or VSCode integrated terminal):

```bash
mvn clean test
```

Run the demo main class directly with Maven's exec plugin:

```bash
mvn compile exec:java -Dexec.mainClass="com.example.ooplibrary.LibraryDemo"
```

Expected sample output (approx):

```
Rendering shapes:
 - Circle: area=19.6349, perimeter=15.7079
 - Rectangle: area=12.0000, perimeter=14.0000

Animals:
 - Dog(name=Rex, age=5) says: Woof!
 - Cat(name=Whiskers, age=3) says: Meow
```

Packaging into a jar and running:

```bash
mvn package
java -cp target/ooplibrary-1.0-SNAPSHOT.jar com.example.ooplibrary.LibraryDemo
```


## Unit tests

Tests live in `src/test/java` and use JUnit 5. They demonstrate assertions on numeric geometry results and simple behavior checks for animals. Run tests with:

```bash
mvn test
```

## Notes on dependencies

- JUnit 5: unit testing framework used for tests.
- Guava: commonly useful utilities (already added to `pom.xml` for demonstration/extension).
- Apache Commons Lang: small utilities (string helpers etc.) included as an example dependency.

These are included to show how a small library might declare test and runtime helpers — feel free to remove or add libraries you prefer.

## Extending the library

- Add new shapes by implementing `Shape` and providing `area()` and `perimeter()`.
- Add behavior to animals by extending `Animal` and overriding `speak()`.
- Consider adding interfaces for extra capabilities (e.g., `Drawable`, `Serializable`) to demonstrate multiple inheritance via interfaces.

## Quick code walkthrough 

- `Circle.java` — shows encapsulation and validation in `setRadius(double)`.
- `Rectangle.java` — two-field data class exposing safe setters/getters.
- `Renderer.java` — demonstrates treating different concrete `Shape` implementations through the `Shape` type.
- `Animal.java` — abstract class with protected fields and an abstract `speak()` method.
