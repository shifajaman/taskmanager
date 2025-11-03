# TaskManager  
**A modern task management app built with Spring Boot, Thymeleaf, and PostgreSQL**

![Java](https://img.shields.io/badge/Java-23-blue?logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.5.7-brightgreen?logo=springboot)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-14.18-blue?logo=postgresql)
![License](https://img.shields.io/badge/License-MIT-yellow)

---

## Features
- User Registration & Login
- Create, Read, Update, Delete Tasks
- Responsive Dashboard (Thymeleaf)
- Secure Authentication (Spring Security)
- REST API (`/api/tasks`)
- PostgreSQL Database

---

## Tech Stack
| Layer        | Technology                  |
|-------------|-----------------------------|
| Backend     | Spring Boot 3.5.7, JPA      |
| Frontend    | Thymeleaf, HTML, CSS        |
| Database    | PostgreSQL 14.18            |
| Build Tool  | Maven                       |
| Security    | Spring Security             |

---

## Quick Start

### Prerequisites
- Java 23
- PostgreSQL
- Maven

### Run Locally
```bash
git clone https://github.com/shifajaman/taskmanager.git
cd taskmanager
./mvnw spring-boot:run
