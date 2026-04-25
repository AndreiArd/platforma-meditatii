# Meditatii cu Andrei

[![Watch the Demo](https://img.shields.io/badge/YouTube-Watch_Video_Demo-FF0000?style=for-the-badge&logo=youtube)](https://youtu.be/nKf2kLtu_h0)

A Spring Boot web application designed to manage private computer science lessons and student access.

The app has two distinct interfaces:
a **Student Dashboard** for accessing study materials after approval,
and an **Admin Dashboard** for managing student accounts, creating, and editing lessons.

## Key Features

* **Architecture:** Separate workflows for Students and Administrators managed via Spring Security.
* **Student Approval System:** New student accounts are restricted by default. Access to lessons is granted only after manual administrative approval.
* **Rich Text Lesson Editor:** Integrated Quill.js editor that allows the admin to create lessons with complex formatting, code blocks, and images.
* **Dynamic Content Rendering:** Lessons are stored as HTML in the database and rendered dynamically using Thymeleaf for authorized users.
* **Secure Authentication:** Password hashing using BCrypt and custom handlers for role-based redirection after login.

## Technologies & Patterns

* **Java 17+**
* **Spring Boot 3.x** (Web, Security, Data JPA)
* **PostgreSQL** (Relational Database)
* **Thymeleaf & CSS** (Server-side rendering and custom styling)
* **Quill.js** (the Rich Text Editor used for creating pr editing lessons)
* **Design Patterns:** MVC (Model-View-Controller), Repository Pattern, Dependency Injection (Constructor Injection).

## Setup & Installation

### 1. Database Configuration
1. Open pgAdmin and create a new database named `platforma_meditatii_db`.
    Run the following SQL script:
    ```sql
   CREATE TABLE lessons (
    id SERIAL PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    content TEXT NOT NULL
    );

    CREATE TABLE users (
    id SERIAL PRIMARY KEY,
    username VARCHAR(255) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(50) NOT NULL,
    is_approved BOOLEAN DEFAULT FALSE
    );
   ```
2. In the project folder `src/main/resources/`, create a file named `application.properties`.
3. Update the file with your local PostgreSQL credentials:
   ```properties
   # database connection
   spring.datasource.url=jdbc:postgresql://localhost:5432/platforma_meditatii_db
   spring.datasource.username=postgres
   spring.datasource.password=YOUR_PASSWORD_HERE

   # jpa settings
   spring.jpa.hibernate.ddl-auto=update
   spring.jpa.show-sql=true

   # default admin setup
   admin.setup.username= (a username here)
   admin.setup.password= (a good password here)
   ```
   

### 2. Run the app
* Launch the application by running the PlatformaMeditatiiApplication.java file.

* **Testing as a Student:** Register a new account from the "Creare Cont Elev" screen. Note that lessons will be hidden until the account is approved by an admin.

* **Testing as an Admin:** Use the credentials defined in your application.properties file. From the dashboard, you can:

View the list of registered students and toggle their access.

Create new lessons or edit/delete existing ones.