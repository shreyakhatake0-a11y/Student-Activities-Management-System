# Student Activities Management System — Module 1: Dashboard Management

This is a runnable starter implementation for Module 1 using Java 17, Spring Boot, Spring Data JPA, Hibernate, H2, HTML, CSS and JavaScript.

## Dashboard activities covered

1. Total students, active students and inactive students.
2. Total activities.
3. Total registrations and active registrations.
4. Upcoming, ongoing, completed and cancelled activity counts.
5. Activity-wise participation / popular activities.
6. Academic-year-wise active student counts (1st, 2nd, 3rd, 4th).
7. Recent registrations.
8. Latest published announcements.
9. Quick links to planned module APIs.
10. Responsive dashboard UI with refresh and loading/error states.
11. JSON dashboard API and health endpoint.
12. Server-side entity validation constraints for the data sources used by the dashboard.

**Important scope note:** Module 1 is a read-only dashboard. CRUD APIs for students, activities, registrations and announcements belong to the other modules and are represented as quick-link placeholders. Demo data is inserted automatically into a new database so the dashboard can be seen immediately.

## Requirements

- JDK 17 or newer
- Maven 3.6+ (or use Maven Wrapper if you add one)
- Internet access on the first build to download Maven dependencies

Check installation in Command Prompt:
```bat
java -version
javac -version
mvn -version
```

## Run in Windows

1. Extract the ZIP file.
2. Open Command Prompt in the extracted `StudentActivitiesModule1` folder.
3. Run:
   ```bat
   mvn spring-boot:run
   ```
4. Open `http://localhost:8080`.
5. Dashboard JSON: `http://localhost:8080/api/dashboard`
6. Health check: `http://localhost:8080/api/dashboard/health`
7. H2 console: `http://localhost:8080/h2-console`
   - JDBC URL: `jdbc:h2:file:./data/studentactivities`
   - Username: `sa`
   - Password: leave blank

The dashboard is served by Spring Boot itself. Do not open `index.html` by double-clicking it, because its API calls need the same Spring Boot origin.

## Run tests

```bat
mvn test
```

The included automated tests check API health, dashboard response structure, database-driven student count, and the presence of dashboard data sections. A successful test run is not guaranteed until you run the build in your local Java/Maven environment; report any build output if you need help fixing it.

## Main API

- `GET /api/dashboard` — dashboard summary.
- `GET /api/dashboard/health` — API health.

## Validation notes

Entity fields have Jakarta Bean Validation constraints such as required names, valid email, allowed academic years, activity dates not in the past, and participant limits. The CRUD controllers in future modules must accept `@Valid` request bodies for those constraints to execute on incoming HTTP requests. Database uniqueness constraints also protect student roll number/email and duplicate student-activity registration pairs.

## Suggested next module

Implement Module 2 (Student Management) with create, list, edit, delete, search, year filters and validation-backed REST endpoints.
