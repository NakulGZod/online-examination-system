📘 Online Examination System – Backend
📌 Project Overview

The Online Examination System is a backend-only web application developed using Java and Spring Boot.
It provides APIs to manage quizzes, questions, and user responses in a secure and efficient manner.
This system can be integrated with any frontend (React, Angular, mobile app, etc.).

🛠️ Technologies Used

Java

Spring Boot

Spring Data JPA

Hibernate

REST APIs

MySQL

Maven

Postman (for API testing)

⚙️ Features

Create and manage quizzes

Add, update, delete questions

Fetch quiz questions dynamically

Submit answers and calculate results

RESTful API design

Database integration using JPA & Hibernate

🏗️ Project Architecture

Controller Layer – Handles API requests and responses

Service Layer – Contains business logic

Repository Layer – Manages database operations

Entity Layer – Represents database tables

📂 Folder Structure
Quiz Application
│
├── src/main/java
│   ├── controller
│   ├── service
│   ├── repository
│   └── model
│
├── src/main/resources
│   ├── application.properties
│
├── pom.xml
└── README.md

🗄️ Database

MySQL is used as the backend database

Tables are automatically created using Hibernate ORM

Configuration is done in application.properties

▶️ How to Run the Project

Clone the repository

git clone https://github.com/NakulGZod/online-examination-system.git


Open the project in IntelliJ / Eclipse

Update database details in application.properties

Run the application as:

Spring Boot App


Test APIs using Postman

🔗 API Testing

All APIs are tested using Postman

Supports GET, POST, PUT, DELETE operations

🚧 Limitations

Frontend is not implemented (backend only)

No authentication/authorization yet

Limited validation and security features

🔮 Future Enhancements

Add user authentication (JWT / Spring Security)

Integrate frontend using React or Angular

Add timer-based exams

Role-based access (Admin / Student)

Result analytics and reports

👨‍💻 Developer

Nakul Zod
Backend Developer | Java | Spring Boot

📄 License

This project is developed for learning and academic purposes.
