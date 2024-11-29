# Interactive Skill Exchange Platform

## Overview
The website serves as a platform where users can exchange knowledge and skills in various fields (programming, design, cooking, languages, sports, etc.). Users can offer lessons, workshops, or masterclasses, and other users can participate, leave feedback, and provide suggestions for improvement.

## Techology stack listing
- Java (version 21+)
- SpringBoot (version 3.3.4)
- PostgreSQL (version 14+)
- JWT (version 0.12.6)
- Mapstruct (version 1.6.2)
- SpringSecurity (version 6.2.0)
- Liquibase (version 4.25.0)
- Lombok (version 1.18.30)

## Requirements
Make sure you have the following installed:
- [Java 21+](https://openjdk.java.net/)
- [Gradle 7+](https://gradle.org/)
- [Docker](https://www.docker.com/)
---

## Running the Application

### 1. Clone the Repository
```bash
git clone https://gitlab.cs.taltech.ee/hkotka/iti0302-2024-backend.git
cd iti0302-2024-backend
```

### 2. Build the Application Locally
To build the application using Gradle:

```bash
./gradlew clean build
```

### 3. Start Database
Before starting dababase, make sure that docker is running.\
To start the database use these commands:
```bash
cd Database/postgres
docker compose up
```

### 4. Run the Application Locally
Before running application, quit from Database folder.

Make sure that application properties are configured correctly.

If running with gradle, datasource url should be jdbc:postgresql://localhost/postgres. (application.properties in src/main/resources directory).

If running with docker, datasource url should be jdbc:postgresql://host.docker.internal/postgres (application.properties in Database directory)

```bash
cd ../..
```
To run the application using Gradle:

```bash
./gradlew bootRun
```

Or run with docker:
```bash
cd Database
docker compose up
```

The application will start by default on http://localhost:8080.

### Running with Docker image
First, build docker image:
```bash
docker build -t "docker-image" .
```

Then run the docker image:
```bash
docker run "docker-image"
```

## OpenAPI documentation
Access from here: http://localhost:8080/swagger-ui/index.html