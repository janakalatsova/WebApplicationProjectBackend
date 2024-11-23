# Interactive Skill Exchange Platform

## Overview
The website serves as a platform where users can exchange knowledge and skills in various fields (programming, design, cooking, languages, sports, etc.). Users can offer lessons, workshops, or masterclasses, and other users can participate, leave feedback, and provide suggestions for improvement.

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
To start the database use these commands:
```bash
cd Database/postgres
docker compose up
```

### 4. Run the Application Locally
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

## OpenAPI documentation
Access from here: http://localhost:8080/swagger-ui/index.html