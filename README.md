# Construction Site Manager

A REST API for managing construction sites, built with Spring Boot and PostgreSQL.

## Tech Stack

- Java 17
- Spring Boot 3.4.4
- Spring Security + JWT
- Spring Data JPA / Hibernate
- PostgreSQL 14
- Flyway
- Swagger / OpenAPI

## Entities

- **User** - authentication account with role (ADMIN, MANAGER, WORKER)
- **Worker** - worker profile linked 1:1 to a User
- **ConstructionSite** - construction site managed by a Manager
- **Task** - task on a site, assigned to a Worker
- **Material** - material catalog
- **SiteMaterial** - many-to-many link between sites and materials (with quantity)

## Relationships

- User to Worker - one-to-one
- User to ConstructionSite - one-to-many (manager)
- ConstructionSite to Task - one-to-many
- Worker to Task - one-to-many
- ConstructionSite to Material - many-to-many via SiteMaterial

## Roles & Permissions

- ADMIN: Full access
- MANAGER: Create and edit sites, tasks, materials
- WORKER: View own tasks

## Prerequisites

- Java 17+
- Maven 3.8+
- PostgreSQL 14+

## Database Setup

Create the database and set the password for the postgres user before running the application.

Database name: construction_db  
Username: postgres  
Password: postgres  

Flyway will automatically create all tables on first startup.

## Running the Application

Start the PostgreSQL service, then run the application using Maven from the project root directory. The application starts on port 8080.
```bash
mvn clean package -DskipTests && mvn spring-boot:run
```

## Swagger UI

Available at http://localhost:8080/swagger-ui/index.html after startup.

## Authentication

Register a new user via POST /api/auth/register with a JSON body containing username, email and password. Login via POST /api/auth/login with username and password. The response contains a JWT token. Add it in Swagger via the Authorize button.

To set a user as ADMIN, connect to the database and run:
```bash
UPDATE users SET role = 'ADMIN' WHERE username = 'your-username';
```

## Main Endpoints

| Method | Endpoint | Required Role |
|--------|----------|---------------|
| POST | /api/auth/register | Public |
| POST | /api/auth/login | Public |
| GET | /api/sites | ADMIN, MANAGER |
| POST | /api/sites | ADMIN, MANAGER |
| PUT | /api/sites/{id} | ADMIN, MANAGER |
| DELETE | /api/sites/{id} | ADMIN |
| GET | /api/tasks | ADMIN, MANAGER, WORKER |
| POST | /api/tasks | ADMIN, MANAGER |
| GET | /api/workers | ADMIN, MANAGER |
| GET | /api/materials | ADMIN, MANAGER |
| POST | /api/site-materials | ADMIN, MANAGER |
