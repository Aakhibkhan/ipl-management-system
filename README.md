### IPL Management System
# A Spring Boot application for managing IPL (Indian Premier League) data, including teams, players, and match details. Built using Java, Spring Boot, MySQL, and Thymeleaf.

## Features
- Add, update, and delete IPL teams

- Manage players and their statistics

- Schedule and view matches

- Responsive Thymeleaf-based UI

- MySQL database integration

## Tech Stack
# Backend: Java, Spring Boot

# Frontend: Thymeleaf, HTML, CSS

# Database: MySQL

# Tools: Maven, Git, GitHub

## Installation & Setup
1. Clone the Repository & Navigate into Project
git clone https://github.com/your-username/ipl-management-system.git
cd ipl-management-system

2. Configure MySQL Database

Create a database in MySQL:
CREATE DATABASE your_database;

Open src/main/resources/application.properties and update:
spring.datasource.url=jdbc:mysql://localhost:3306/your_database
spring.datasource.username=root
spring.datasource.password=yourpassword
spring.jpa.hibernate.ddl-auto=update

3. Build & Run the Application
mvn clean install
mvn spring-boot:run

4. Access in Browser
Open: http://localhost:8080/home
