# Literalura

A Java application developed for the Alura Literalura challenge. It uses the Gutendex public API to search book information and stores selected records locally.

## Technology

- Java 17
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Maven
- Gutendex API

## Features

- Search books by title.
- List registered books.
- List registered authors.
- List authors who were alive in a selected year.
- Filter registered books by language.

## Run locally

1. Install Java 17, Maven and PostgreSQL.
2. Create a database named `literalura`.
3. Configure the database connection in your local application configuration.
4. Run from the directory containing `pom.xml`:

```bash
mvn spring-boot:run
```

Keep credentials and API keys out of version control.

## Project status

Challenge project. The feature list reflects the documented application scope; consult the source code for implementation details and current behavior.

## Author

Alex Zavalla — https://github.com/alexzavallam
