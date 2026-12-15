# Bus Reservation System

A bus reservation web application with a Java 17 / Spring Boot backend and HTML pages for searching buses, login, seat selection, payment and admin.

## Overview

The project is split into a Spring Boot REST backend and a set of standalone HTML frontend pages. The backend exposes REST controllers for authentication, buses and bookings, and persists data with Spring Data JPA. The frontend pages call the backend API from the browser.

## Features

- Search buses by source, destination and date from the home page
- Login page for users
- Seat selection page
- Payment page
- Admin page
- REST APIs for authentication, buses and bookings, including creating, listing, updating and deleting bookings

## Tech stack

- Java 17
- Spring Boot 3.2.5
- Spring Web
- Spring Data JPA
- Gradle
- MySQL (configured in `application.properties`)
- HTML, CSS and JavaScript

## Project structure

```text
Bus_Reservation_System/
├── backend/
│   ├── build.gradle
│   ├── settings.gradle
│   ├── gradlew / gradlew.bat
│   └── src/main/
│       ├── java/com/busbooking/backend/
│       │   ├── controller/   # Auth, Bus and Booking REST controllers
│       │   ├── model/        # Booking, Bus, Payment and User entities
│       │   └── repository/   # Spring Data JPA repositories
│       └── resources/
│           └── application.properties
└── frontend/
    ├── index.html    # Search buses
    ├── login.html
    ├── seats.html    # Seat selection
    ├── payment.html
    └── admin.html
```

## Prerequisites

- Java 17
- MySQL running locally
- A modern web browser

## Configuration

Database settings are in `backend/src/main/resources/application.properties`. The committed configuration points to a local MySQL database named `bus_booking` on port 3306. Before running the project:

1. Create a MySQL database named `bus_booking` (or change the JDBC URL to your own database).
2. Set `spring.datasource.username` and `spring.datasource.password` to your own local MySQL credentials.
3. Do not commit real credentials to GitHub; use local configuration or environment variables for anything sensitive.

Note: Hibernate is configured with `spring.jpa.hibernate.ddl-auto=update`, so tables are created/updated automatically on startup.

## Running the backend

```bash
cd backend
./gradlew bootRun
```

On Windows, use `gradlew.bat bootRun` instead. The backend is configured to run on port 8080.

## Running the frontend

Open `frontend/index.html` in a browser, or serve the `frontend` folder with any static file server. The pages expect the backend API to be available locally.

## Future improvements

- Move database credentials to environment variables
- Add automated tests for the REST controllers and booking flow
- Add screenshots and a short demo
- Improve validation and error handling in the booking and payment flow
- Add CI to build the backend on every push
