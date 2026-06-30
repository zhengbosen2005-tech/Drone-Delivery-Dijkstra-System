# Drone Delivery Dijkstra System

This project was converted from the original student registration Spring Boot project into a web-based drone delivery route planning system.

## What was kept unchanged

The Oracle database connection in `src/main/resources/application.properties` is preserved:

- `spring.datasource.url`
- `spring.datasource.username`
- `spring.datasource.password`
- `spring.datasource.driver-class-name`

The project still uses Spring Boot, Thymeleaf, Spring Data JPA and Oracle JDBC.

## Main modules

1. **Location Management**
   - Table: `DRONE_LOCATION`
   - CRUD for warehouse, checkpoint, charging station and customer locations.

2. **Route Management**
   - Table: `DRONE_ROUTE`
   - CRUD for flight routes.
   - Each route is treated as a weighted graph edge.
   - `DISTANCE_KM` is used as the cost/weight.

3. **Delivery Request Management**
   - Table: `DRONE_DELIVERY`
   - CRUD for delivery requests.

4. **Dijkstra Planner**
   - URL: `/planner`
   - Select a start location and destination location.
   - The system calculates the shortest path and total distance using Dijkstra's Algorithm.

## Login accounts

Use any of the following accounts:

- `admin` / `123456`
- `dispatcher` / `123456`
- `operator` / `123456`

## Database setup

Before running the application, execute this SQL file in the same Oracle account:

```text
database/drone_oracle.sql
```

It creates 3 tables and inserts demo data.

## Running the project

Open the project folder in IntelliJ IDEA, then run:

```bash
mvn spring-boot:run
```

Then open:

```text
http://localhost:8080/login
```

## Notes

Maven build was not executed in this environment because the Maven wrapper needs to download Maven from the internet. The source code and project files have been prepared for local execution in IntelliJ IDEA.

## UI enhancement update

This enhanced version improves the presentation layer while keeping the same Spring Boot + Oracle structure:

- Modern glassmorphism login page and dashboard
- Route-network SVG illustration for drone delivery visualization
- Improved table cards, form cards, badges and action buttons
- Enhanced Dijkstra Planner result panel with path-step output
- Responsive layout for smaller screens

The UI files are located in:

```text
src/main/resources/templates
src/main/resources/static/css/app.css
src/main/resources/static/images/drone-network.svg
```
