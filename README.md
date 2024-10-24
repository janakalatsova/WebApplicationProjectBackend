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

### 3. Run the Application Locally
To run the application using Gradle:

```bash
./gradlew bootRun
```

The application will start by default on http://localhost:8080.


##Running with Docker
###1. Build Docker Image

Build the Docker image by running:
```bash
docker build -t helianne/iti0302:latest .
```
