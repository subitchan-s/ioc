# Learnly

A small online-learning platform built with Spring Boot, Thymeleaf, Spring Data JPA, and H2.

## Run locally

Requirements: Java 25 or newer and Apache Maven 3.9 or newer.

```powershell
mvn spring-boot:run
```

Open `http://localhost:8080` in a browser. The app creates a local H2 database at `./data/morrow-learning` and seeds six sample courses on first startup. The demo learner is Alex Morgan; one course is already in progress so the dashboard has a working classroom to open.

## Features

- Browse and search courses by topic, instructor, or summary; filter by subject.
- View course details and lesson outlines, then enroll.
- Open a classroom and record completed lessons. Progress persists in the local database.
- Publish courses through the instructor page, including lesson titles.
- Use the H2 console at `/h2-console` during local development. JDBC URL: `jdbc:h2:file:./data/morrow-learning`; user: `sa`; password: blank.

Run the test suite with:

```powershell
mvn test
```

This is a local MVP: the learner profile is a shared demo account and there is no authentication or payment processing.