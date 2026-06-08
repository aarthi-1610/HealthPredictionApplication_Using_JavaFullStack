# Health Prediction Application Using Java

## Overview

Health Prediction Application is a web-based application developed using Java, Spring Boot, Maven, Thymeleaf, HTML, CSS, and MySQL. The application allows users to manage patient records and supports health prediction functionality through an AI-based service layer.

The project demonstrates full-stack Java development concepts including MVC architecture, database integration, CRUD operations, and Spring Boot application development.

---

## Features

* Add new patient records
* View all patient records
* Update existing patient information
* Delete patient records
* AI-assisted health prediction service
* Responsive user interface using HTML and CSS
* Spring Boot MVC architecture
* MySQL database integration

---

## Technologies Used

### Backend

* Java
* Spring Boot
* Spring MVC
* Spring Data JPA
* Maven

### Frontend

* HTML5
* CSS3
* Thymeleaf

### Database

* MySQL

### Development Tools

* Eclipse IDE
* Git
* GitHub

---

## Project Structure

```text
src
├── main
│   ├── java
│   │   └── com.healthprediction
│   │       ├── controller
│   │       ├── entity
│   │       ├── repository
│   │       └── service
│   ├── resources
│   │   ├── static
│   │   ├── templates
│   │   └── application.properties
│
└── test
```

## Modules

### Controller Layer

Handles user requests and application navigation.

* HomeController
* PatientController

### Entity Layer

Represents patient data stored in the database.

* Patient

### Repository Layer

Performs database operations using Spring Data JPA.

* PatientRepository

### Service Layer

Contains business logic and AI prediction functionality.

* PatientService
* AIService

---

## Installation and Setup

### Prerequisites

* Java 17 or above
* Maven
* MySQL Server
* Eclipse IDE (Optional)

---

## Groq API Setup

This project uses the Groq API for AI-powered health prediction.

### Step 1: Create a Groq Account

Visit the Groq Console and create an account.

### Step 2: Generate an API Key

1. Log in to Groq Console.
2. Navigate to API Keys.
3. Create a new API Key.
4. Copy the generated key.

### Step 3: Configure API Key

Open:

```properties
src/main/resources/application.properties
```

Add:

```properties
groq.api.key=YOUR_GROQ_API_KEY
```

Replace `YOUR_GROQ_API_KEY` with your actual API key.

### Step 4: Run the Application

```bash
mvn spring-boot:run
```

The application will use the Groq API to generate AI-based health predictions.

### Security Note

Never commit your API keys to GitHub repositories.

Instead, use:

* Environment variables
* External configuration files
* Spring Boot Secrets Management

to protect sensitive credentials.


### Clone Repository

```bash
git clone https://github.com/aarthi-1610/HealthPrediction_Application_using_Java.git
```

### Configure Database

Update database settings in:

```properties
src/main/resources/application.properties
```

Example:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/healthprediction
spring.datasource.username=root
spring.datasource.password=yourpassword

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

### Run Application

Using Maven:

```bash
mvn spring-boot:run
```

Or run:

```text
HealthPredictionApplication.java
```

as a Java Application from Eclipse.

---

## Application Workflow

1. User opens the application.
2. User can add patient information.
3. Patient data is stored in MySQL.
4. Users can view, update, or delete records.
5. AI service processes patient information for health prediction.
6. Results are displayed through the web interface.

---

## Learning Outcomes

Through this project, I gained experience in:

* Spring Boot development
* MVC architecture
* CRUD operations
* Database integration using JPA
* Thymeleaf template engine
* Maven project management
* Git and GitHub version control
* Building full-stack Java web applications

---

## Future Enhancements

* User authentication and authorization
* Advanced machine learning integration
* REST API support
* Report generation
* Cloud deployment
* Real-time health analytics dashboard

---
