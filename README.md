# Enterprise HR & Performance Management System

Secure enterprise-grade HR & Performance Management System built with Spring Boot, JWT Authentication, MariaDB, Docker, and cloud-ready deployment practices.

---

## 🚀 Features
- JWT-based Authentication & Authorization
- Role-Based Access Control (Admin/HR/Employee)
- Employee Lifecycle Management
- Attendance & Leave Tracking
- Performance Evaluation System
- Payroll Management
- RESTful APIs with Postman Testing
- Dockerized Deployment
- AWS Deployment Ready

---

## 🛠 Tech Stack
- Java
- Spring Boot
- Spring Security
- JWT
- MariaDB
- Docker
- Postman
- Maven
- AWS (EC2 / RDS)

---

## 📂 Project Structure
src/
screenshots/
Dockerfile
docker-compose.yml
pom.xml

---

## 📸 Screenshots
### Login Page
![Login](<img width="1919" height="1029" alt="Screenshot 2026-05-14 173833" src="https://github.com/user-attachments/assets/24502b48-49c9-4fc8-8076-74516dc4c861" />
)

### Dashboard
![Dashboard](<img width="1322" height="993" alt="Screenshot 2026-05-14 174550" src="https://github.com/user-attachments/assets/147f44c7-1643-4e19-a95c-807097b27d01" />
)

---

## 🔌 API Testing
Postman collection included for endpoint validation.

---

## 🐳 Docker Setup
```bash
docker build -t enterprise-hrms .
docker run -p 8080:8080 enterprise-hrms
