# 🏏 IPL Management System

A **Spring Boot** application to manage IPL teams, players, and matches with a responsive UI built using **Thymeleaf**.  
Backend powered by **Java**, **Spring Boot**, and **MySQL** database.

---

## 🚀 Features
- Create, update, delete IPL teams  
- Manage player details and statistics  
- Schedule and view matches  
- Responsive UI with Thymeleaf  
- MySQL for data persistence  

---

## 🛠️ Tech Stack
- Backend: Java, Spring Boot  
- Frontend: Thymeleaf, HTML, CSS  
- Database: MySQL  
- Build: Maven  
- Version Control: Git & GitHub  

---

## ⚙️ Setup & Installation (Database + Project)

---

### Step 1: Clone the repository:
git clone https://github.com/your-username/ipl-management-system.git
cd ipl-management-system

---

2. Configure MySQL Database

Create a database in MySQL:
CREATE DATABASE your_database;

---

Open src/main/resources/application.properties and update:
spring.datasource.url=jdbc:mysql://localhost:3306/your_database
spring.datasource.username=root
spring.datasource.password=yourpassword
spring.jpa.hibernate.ddl-auto=update

---

3. Build & Run the Application
mvn clean install
mvn spring-boot:run

---

5. Access in Browser
Open: http://localhost:8080/home


---

Just replace `your-username`, `your_database`, and `yourpassword` with your actual GitHub username, MySQL database name, and password.

You can copy-paste this into your README or any documentation.
