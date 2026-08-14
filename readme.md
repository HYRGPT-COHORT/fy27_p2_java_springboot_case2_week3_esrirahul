# Issue Tracking System

## 1. Project Title

**Issue Tracking System**

A microservices-based application for managing users, projects, and issues.

---

## 2. Candidate Information

- **Name:** Eedara Sri Rahul
- **Email:** esrirahul@deloitte.com
---

## 3. Project Overview

The Issue Tracking System is a backend application developed using a microservices architecture. It provides functionality for managing users, projects, and issues in a structured and scalable way.

The system is designed to solve the problem of managing software/project-related issues by allowing users to create projects, assign project ownership, and manage issues associated with projects.

### Key Features

- User management
- Project creation and management
- Project update and deletion
- Validation of project owners through inter-service communication
- Issue creation and management
- Issue assignment to users
- Issue status and priority management
- RESTful APIs
- Service discovery using Eureka
- Inter-service communication using OpenFeign
- MySQL database persistence
- Exception handling
- DTO-based request and response handling

### Microservices

#### 1. User Microservice

Manages user information and provides APIs for:

- Creating users
- Retrieving users
- Updating users
- Deleting users

#### 2. Project Microservice

Manages project information and provides APIs for:

- Creating projects
- Retrieving projects
- Updating projects
- Deleting projects
- Validating project owners through the User Microservice

#### 3. Issue Microservice

Manages issues associated with projects and supports:

- Creating issues
- Retrieving issues
- Updating issues
- Deleting issues
- Assigning issues to users
- Managing issue status and priority

#### 4. Eureka Service Discovery

Provides service discovery for the microservices and allows services to communicate using registered service names.

> **Note:** A separate Comment Microservice is not included in the final implementation because it is outside the current project scope.

---

## 4. Technology Stack

### Backend

- Java 21
- Spring Boot 4.1.0
- Spring Web
- Spring Data JPA
- Spring Cloud OpenFeign
- Spring Cloud Netflix Eureka
- Jakarta Bean Validation
- Maven

### Database

- MySQL

### API Testing

- Postman
- Thunder Client

### Development Tools

- Eclipse / IntelliJ IDEA
- Git
- GitHub
- Maven

### Architecture

- Microservices Architecture
- RESTful APIs
- Service Discovery
- Inter-service Communication using OpenFeign
- DTO-based Request/Response Handling
- Layered Architecture

---

## 5. Setup Instructions

### Prerequisites

Install the following before running the project:

- Java 21
- Maven
- MySQL Server
- Git
- Eclipse or IntelliJ IDEA
- Postman or Thunder Client

### Step 1: Clone the Repository

```bash
git clone <repository-url>
cd <repository-directory>
