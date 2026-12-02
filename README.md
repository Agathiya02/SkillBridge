# SkillBridge – AI-Assisted Learning and Placement Readiness Platform

## Overview

SkillBridge is an AI-assisted learning and placement readiness platform designed to help students improve their technical skills, evaluate their knowledge, and prepare for placement opportunities.

The platform aims to bridge the gap between academic learning and industry requirements through structured learning, assessments, performance analytics, and personalized recommendations.

## Objectives

- Help students improve their technical knowledge.
- Assess programming and problem-solving skills.
- Track student learning progress.
- Identify skill gaps.
- Provide personalized learning recommendations.
- Support placement preparation.

## Technology Stack

| Technology | Purpose |
|---|---|
| Java | Backend programming |
| Spring Boot | REST API development |
| MySQL | Database |
| Python | AI and analytics services (planned) |
| FastAPI | Python backend services (planned) |
| HTML, CSS, JavaScript | Frontend (planned) |
| Postman | API testing |
| Git & GitHub | Version control |

## Current Backend Implementation

The Spring Boot backend currently includes:

- Student management REST APIs.
- Create, Read, Update and Delete (CRUD) operations.
- Student data validation.
- Duplicate email handling.
- Custom exception handling.
- Global exception handling.
- Repository and service layers.
- REST API testing using Postman.

## Project Architecture

The backend follows a layered architecture:

1. **Controller Layer** – Handles incoming HTTP requests.
2. **Service Layer** – Contains business logic.
3. **Repository Layer** – Handles database operations.
4. **Entity Layer** – Represents database entities.
5. **Exception Layer** – Manages application errors.

## Project Structure

```text
skillbridge/
│
├── src/
│   ├── main/
│   │   ├── java/com/skillbridge/
│   │   │   ├── controller/
│   │   │   ├── entity/
│   │   │   ├── exception/
│   │   │   ├── repository/
│   │   │   ├── service/
│   │   │   └── SkillbridgeApplication.java
│   │   │
│   │   └── resources/
│   │       └── application.properties
│   │
│   └── test/
│
├── pom.xml
└── README.md
```

## Future Enhancements

- Student authentication and authorization.
- Technical assessments and coding tests.
- Python-based analytics services.
- Student performance dashboards.
- AI-assisted learning recommendations.
- Placement readiness reports.
- Frontend integration.

## Installation and Setup

### Prerequisites

- Java JDK
- Maven
- MySQL
- Eclipse or VS Code
- Postman

### Step 1: Clone the repository

```bash
git clone https://github.com/Agathiya02/SkillBridge.git
```

### Step 2: Open the project

Import the project into Eclipse or VS Code as a Maven project.

### Step 3: Configure MySQL

Update your local database configuration in `application.properties`.

Do not commit database passwords or other credentials to GitHub.

### Step 4: Run the application

Run `SkillbridgeApplication.java` as a Spring Boot application.

### Step 5: Test the APIs

Use Postman to test the available student management REST endpoints.

## Project Status

**Development in Progress**

SkillBridge is being developed incrementally, with Spring Boot backend development as the initial milestone.

## Author

**Agathiya Baskar**

GitHub: https://github.com/Agathiya02

LinkedIn: https://www.linkedin.com/in/agathiya-baskar/
