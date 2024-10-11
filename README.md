# Interactive Skill Exchange Platform

## Overview
The website serves as a platform where users can exchange knowledge and skills in various fields (programming, design, cooking, languages, sports, etc.). Users can offer lessons, workshops, or masterclasses, and other users can participate, leave feedback, and provide suggestions for improvement.

## Table of Contents
- [Requirements](#requirements)
- [Running the Application](#running-the-application)
- [Building the Application](#building-the-application)
- [Running with Docker](#running-with-docker)
  - [Build Docker Image](#build-docker-image)
  - [Run Docker Container](#run-docker-container)

## Requirements
Make sure you have the following installed:
- [Java 21+](https://openjdk.java.net/)
- [Gradle 7+](https://gradle.org/)
- [Docker](https://www.docker.com/)
- Any database-specific requirement (Postgres, MySQL, etc., if applicable).

---

## Running the Application

### 1. Clone the Repository
```bash
git clone https://gitlab.cs.taltech.ee/hkotka/iti0302-2024-backend.git
cd your-repo-name
```

### 2. Setup Environment Variables (Optional)
If your application requires environment variables, you can create a .env file or use the system's environment settings. For example:

```bash
export DB_URL=jdbc:postgresql://localhost:5432/mydb
export DB_USERNAME=myuser
export DB_PASSWORD=mypassword
```

### 3. Run the Application Locally
To run the application using Gradle:

```bash
./gradlew bootRun
```
Alternatively, you can use:

```bash
gradle bootRun
```
The application will start by default on http://localhost:8080.

##Building the Application
To build the project using Gradle, use the following command:

```bash
./gradlew clean build
```
The jar file will be created in the build/libs directory. You can then run the application using:
```bash
java -jar build/libs/your-application-name.jar
```
##Running with Docker
###1. Build Docker Image
Ensure that Docker is installed and running on your machine.

Make sure the Dockerfile is present in the root of your project.
Build the Docker image by running:
```bash
docker build -t your-application-name:latest .
```
This command will create a Docker image with the tag your-application-name:latest.

###2. Run Docker Container
After building the Docker image, you can run it in a container using:

```bash
docker run -d -p 8080:8080 --name your-container-name your-application-name:latest
```
The -p 8080:8080 maps port 8080 of the Docker container to port 8080 on your local machine.
-d runs the container in detached mode.
--name your-container-name specifies a custom name for your container.
