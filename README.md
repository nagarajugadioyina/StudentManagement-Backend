# Student Management System – Backend

A Java Full Stack Student Management System backend developed using **Java, Spring Boot, Spring Data JPA, Hibernate, and Oracle Database**.

This application provides RESTful APIs to manage student information, including creating, retrieving, updating, and deleting student records.

## 🚀 Technologies Used

| Technology | Purpose |
|---|---|
| Java 17 | Programming Language |
| Spring Boot | Backend Framework |
| Spring Web | REST API Development |
| Spring Data JPA | Database Operations |
| Hibernate | ORM Framework |
| Oracle Database 21c XE | Database |
| Maven | Dependency Management |
| Eclipse IDE | Development Environment |
| Postman | API Testing |
| Git & GitHub | Version Control |

## ✨ Features

- Add new student records.
- Retrieve all students.
- Retrieve a student by ID.
- Update existing student details.
- Delete student records.
- RESTful API architecture.
- Oracle database integration.
- Centralized database configuration.

## 📂 Project Structure

```text
StudentManagementSystem/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/
│   │   │       ├── controller/
│   │   │       ├── service/
│   │   │       ├── repository/
│   │   │       ├── entity/
│   │   │       └── StudentManagementSystemApplication.java
│   │   │
│   │   └── resources/
│   │       └── application.properties
│   │
│   └── test/
│
├── .gitignore
├── pom.xml
└── README.md
```

*Note: Package names and folder structure may vary depending on the implementation.*

## 🗄️ Database Configuration

Database: Oracle Database 21c XE

Service Name: XEPDB1

The application connects to Oracle Database using environment variables.

Configure the following environment variables:

```properties
DB_URL=jdbc:oracle:thin:@localhost:1521/XEPDB1
DB_USERNAME=your_database_username
DB_PASSWORD=your_database_password
```

The `application.properties` file uses these variables:

```properties
spring.application.name=StudentManagementSystem

server.port=${PORT:8080}

spring.datasource.url=${DB_URL}
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}
spring.datasource.driver-class-name=oracle.jdbc.OracleDriver

spring.jpa.hibernate.ddl-auto=none
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

**Important:** Never upload actual database credentials or passwords to GitHub.

## ⚙️ Installation and Setup

### Prerequisites

Make sure you have installed:

- Java Development Kit (JDK) 17
- Maven
- Oracle Database 21c XE
- Eclipse IDE or another Java IDE
- Git

### Step 1: Clone the Repository

```bash
git clone https://github.com/nagarajugadioyina/StudentManagement-Backend.git
```

### Step 2: Open the Project

Import the project into Eclipse as an existing Maven project.

### Step 3: Configure the Database

Create the required Oracle database table and configure your database environment variables.

### Step 4: Run the Application

Run the main Spring Boot application class:

`StudentManagementSystemApplication.java`

The backend application starts at:

http://localhost:8080

## 🔗 REST API Endpoints

Base URL:

```text
http://localhost:8080/students
```

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/students` | Add a new student |
| GET | `/students/all` | Retrieve all students |
| GET | `/students/{id}` | Retrieve student by ID |
| PUT | `/students/{id}` | Update student details |
| DELETE | `/students/{id}` | Delete student by ID |

## 📝 Sample JSON Request

Use the following JSON format when adding a student:

```json
{
    "name": "Nagaraju",
    "course": "Java Full Stack",
    "fee": 25000
}
```

## 🧪 API Testing

The REST APIs can be tested using Postman.

Test the following operations:

1. Create a student using POST.
2. Retrieve all students using GET.
3. Retrieve an individual student using GET.
4. Update student information using PUT.
5. Delete a student using DELETE.

## 🏗️ Application Architecture

The backend follows a layered architecture:

```text
Client (React Frontend)
          |
          | HTTP Request
          v
    Controller Layer
          |
          v
     Service Layer
          |
          v
    Repository Layer
          |
          v
    Oracle Database
```

### Layer Responsibilities

- **Controller:** Handles incoming HTTP requests and returns responses.
- **Service:** Contains business logic.
- **Repository:** Communicates with the database using Spring Data JPA.
- **Entity:** Represents database records.
- **Oracle Database:** Stores student information.

## 🎯 Learning Outcomes

Through this project, I gained practical experience in:

- Java backend development.
- Spring Boot application development.
- Creating RESTful APIs.
- Implementing CRUD operations.
- Integrating Spring Boot with Oracle Database.
- Using Spring Data JPA and Hibernate.
- Understanding layered architecture.
- Testing APIs using Postman.
- Managing source code using Git and GitHub.

## 👨‍💻 Developer

**Nagaraju Gadiboyina**

GitHub: https://github.com/nagarajugadiboyina

---

⭐ If you find this project useful, feel free to explore the repository.