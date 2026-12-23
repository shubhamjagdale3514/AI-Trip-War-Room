# AI TripWarRoom – Collaborative Group Trip Planning Platform

AI TripWarRoom is a collaborative group trip-planning platform designed to simplify travel organization, itinerary management, and group coordination through a centralized application.

The platform aims to provide users with an efficient way to plan trips, manage travel details, and collaborate with other group members.

## Project Overview

AI TripWarRoom is being developed as a full-stack web application using React for the frontend, Java Spring Boot for the backend, and PostgreSQL for database management.

The project focuses on building a structured backend architecture and developing features that support collaborative trip planning and travel logistics management.

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 21 | Backend programming language |
| Spring Boot | Backend framework |
| Maven | Dependency management and build automation |
| PostgreSQL | Relational database |
| pgAdmin | Database management |
| React.js | Frontend development |
| Node.js | Frontend development environment |
| IntelliJ IDEA | Java development environment |
| Git | Version control |
| GitHub | Source code hosting |

## Backend Project Structure

The Spring Boot backend follows a layered architecture to maintain clean, modular, and maintainable code.

```text
AI-Trip-War-Room/
│
├── .idea/
│
└── backend/
    ├── .mvn/
    ├── src/
    │   ├── main/
    │   │   ├── java/
    │   │   │   └── com/TripWarRoom/backend/
    │   │   │       ├── config/
    │   │   │       │   └── SecurityConfig.java
    │   │   │       ├── controller/
    │   │   │       │   └── TripController.java
    │   │   │       ├── dto/
    │   │   │       │   ├── TripRequest.java
    │   │   │       │   └── TripResponse.java
    │   │   │       ├── entity/
    │   │   │       │   └── Trip.java
    │   │   │       ├── exception/
    │   │   │       │   └── GlobalExceptionHandler.java
    │   │   │       ├── repository/
    │   │   │       │   └── TripRepository.java
    │   │   │       ├── service/
    │   │   │       │   └── TripService.java
    │   │   │       └── BackendApplication.java
    │   │   │
    │   │   └── resources/
    │   │       └── application.properties
    │   │
    │   └── test/
    │       └── java/
    │
    ├── .gitignore
    ├── mvnw
    ├── mvnw.cmd
    └── pom.xml
```

## Development Progress

### Day 1 – Environment Setup & Spring Boot Backend Development ✅

**1. Environment Setup**

- Installed and configured IntelliJ IDEA.
- Set up JDK 21 and Maven.
- Installed PostgreSQL and pgAdmin.
- Installed Node.js and Git.
- Created a GitHub repository.
- Generated a Spring Boot project using Spring Initializr.

**2. Spring Boot Backend Structure**

- Understood the Spring Boot project architecture.
- Created the following backend packages:
  - `controller`
  - `service`
  - `repository`
  - `entity`
  - `dto`
  - `config`
  - `exception`
- Configured application properties.
- Connected Spring Boot to PostgreSQL.
- Created and tested a sample REST API.

**Day 1 Deliverable:**

Established the Java and React development environment and developed the initial Spring Boot backend structure with PostgreSQL configuration and a sample REST API.

**Status: All Day 1 tasks completed successfully.**

## Backend Components

The backend is organized into separate layers:

| Package | Responsibility |
|---|---|
| controller | Handles incoming REST API requests |
| service | Contains business logic |
| repository | Handles database operations |
| entity | Defines database entities |
| dto | Manages request and response data |
| config | Contains application and security configuration |
| exception | Handles application exceptions |

## Getting Started

### Prerequisites

Install the following tools before running the project:

- Java JDK 21
- Maven
- PostgreSQL
- pgAdmin
- IntelliJ IDEA
- Git

### 1. Clone the Repository

```bash
git clone https://github.com/shubhamjagdale3514/AI-Trip-War-Room.git
```

### 2. Navigate to the Backend Directory

```bash
cd AI-Trip-War-Room/backend
```

### 3. Configure PostgreSQL

Create a PostgreSQL database for the project.

Configure the database connection in:

`src/main/resources/application.properties`

Keep database passwords and other sensitive credentials outside the public repository by using environment variables or local configuration.

### 4. Run the Spring Boot Application

For Windows:

```bash
.\mvnw.cmd spring-boot:run
```

Alternatively, open the project in IntelliJ IDEA and run the `BackendApplication.java` main class.

### 5. Verify the Application

After successful startup, the Spring Boot application will run on its configured server port.

Use Postman or another API client to test the available REST endpoints.

## Version Control and Repository

Git and GitHub are used to maintain the project's source code and track development progress through commits.

**GitHub Repository:**

https://github.com/shubhamjagdale3514/AI-Trip-War-Room

## Project Roadmap

The project will continue with the development of:

- Frontend development using React.js.
- User authentication and authorization.
- Trip creation and management.
- Collaborative group itinerary planning.
- Real-time updates and communication.
- Travel logistics management.
- Database integration and optimization.
- API testing and validation.

## Project Status

**Current Progress:** Day 1 Completed ✅

Environment setup and initial Spring Boot backend development have been completed. Further frontend and backend features will be implemented in upcoming development phases.

## Author

**Shubham Jagdale**

GitHub: [@shubhamjagdale3514](https://github.com/shubhamjagdale3514)

---

*AI TripWarRoom – Making Group Travel Planning Smarter and More Collaborative.*

GitHub Development Log

Day 1 – Environment Setup & Spring Boot Backend

Status: Completed ✅

Configured the Java and React development environment.

Installed JDK 21, Maven, PostgreSQL, pgAdmin, Node.js and Git.

Generated the Spring Boot project using Spring Initializr.

Created the initial backend package structure.

Configured application properties.

Set up PostgreSQL connectivity.

Created and tested a sample REST API.

Uploaded the Spring Boot backend source code to GitHub.




Day 2 – User Management & Role-Based Structure ✅

Created the User entity to manage user information.

Implemented the Role enum with four roles: VIEWER, PLANNER, LEADER and ADMIN.

Created UserRepository using Spring Data JPA.

Implemented email-based user lookup functionality.

Added email existence checking to prevent duplicate user registrations.

Prepared the backend structure for future user registration and authentication features.

Deliverable: Established the initial user management module and role-based structure for the AI TripWarRoom authentication system.

GitHub Repository

AI-Trip-War-Room

Author

Shubham Jagdale

GitHub: @shubhamjagdale3514
Initial Commit: Initial Spring Boot backend upload

Repository: https://github.com/shubhamjagdale3514/AI-Trip-War-Room




### Day 3 – User Registration & Login Implementation

- Developed user registration functionality using Spring Boot.
- Created registration and login DTO classes to handle user input.
- Implemented authentication business logic in AuthService.
- Created REST API endpoints for user registration and login.
- Integrated BCrypt password encoding to securely store user passwords.
- Added email duplication checking during registration.
- Implemented login credential verification using the stored encrypted password.
- Tested registration and login endpoints using Postman.

**Deliverable:** Initial user authentication module with registration, login and encrypted password storage.

**Status:** Completed after successful implementation and testing.



# AI TripWarRoom – Day 4

## Trip Management API Development

### Objective
Develop REST API functionality to manage trips in the AI TripWarRoom Spring Boot application.

### Work Completed
- Updated the Trip entity to store trip information.
- Created TripRequest and TripResponse DTO classes.
- Implemented TripRepository using Spring Data JPA.
- Developed TripService for trip management operations.
- Created REST API endpoints for creating, viewing, updating and deleting trips.
- Added validation for trip title, destination, travel dates and budget.
- Connected trip operations with PostgreSQL.

### API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | /api/trips | Create trip |
| GET | /api/trips | Get all trips |
| GET | /api/trips/{id} | Get trip by ID |
| PUT | /api/trips/{id} | Update trip |
| DELETE | /api/trips/{id} | Delete trip |

### Technologies
Java 21, Spring Boot, Spring Data JPA, PostgreSQL, Maven and Postman.

### Deliverable
Trip management CRUD APIs for the AI TripWarRoom backend.

### GitHub Repository
https://github.com/shubhamjagdale3514/AI-Trip-War-Room

**Development Day:** 4

**Author:** Shubham Jagdale
