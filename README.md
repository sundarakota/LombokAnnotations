# Lombok Annotations Demo (Spring Boot)

A beginner-friendly Spring Boot project that demonstrates how Lombok removes boilerplate in Java classes.

## What this project shows

The app runs a simple 3-step walkthrough at startup:

1. `@Data` with `PersonData`
2. `@Value` with `AddressValue`
3. `@Getter` + `@Setter` with `ServiceConfig`

Entry point for the walkthrough:
- `src/main/java/org/example/lombokannotations/demo/LombokExamplesRunner.java`

## Tech stack

- Java 17 (project target)
- Spring Boot 4.0.5
- Maven Wrapper (`./mvnw`)
- Lombok

## Project structure

- `src/main/java/org/example/lombokannotations/LombokAnnotationsApplication.java` - Spring Boot main class
- `src/main/java/org/example/lombokannotations/demo/LombokExamplesRunner.java` - startup demo runner
- `src/main/java/org/example/lombokannotations/demo/examples/PersonData.java` - `@Data` example
- `src/main/java/org/example/lombokannotations/demo/examples/AddressValue.java` - `@Value` example
- `src/main/java/org/example/lombokannotations/demo/examples/ServiceConfig.java` - `@Getter/@Setter` example

## Prerequisites

- JDK installed (17+ recommended)
- Internet access for Maven dependency download on first run

## Run locally

```bash
cd "/Users/sundarakota/IdeaProjects/LombokAnnotations"
./mvnw spring-boot:run
```

You should see logs from `LombokExamplesRunner` showing each Lombok step.

## Run tests

```bash
cd "/Users/sundarakota/IdeaProjects/LombokAnnotations"
./mvnw test
```

## How Lombok helps

- `@Data`: generates getters, setters, `toString`, `equals`, and `hashCode`
- `@Value`: creates immutable objects (final fields + generated constructor/getters)
- `@Getter/@Setter`: explicit mutable model with less boilerplate

## Notes

- Additional generated project help is in `HELP.md`.
- If Lombok annotations are not recognized in your IDE, ensure Lombok plugin/annotation processing is enabled.
- On macOS/Linux, you may need to run `chmod +x mvnw` once to make the Maven wrapper executable before running the commands above.

