# JSON GroupBy & Sort API

A Spring Boot REST API that demonstrates **JSON Group By and Sort operations** using **Java Streams**, **Spring Data JPA**, and an **H2 in-memory database**.  
The project also includes **JUnit 5 + MockMvc tests** to validate API behavior.

---

## 📌 Problem Statement

Build a backend REST API that:
- Stores JSON records
- Supports dynamic **grouping** of records
- Supports dynamic **sorting** in ascending and descending order
- Follows clean backend architecture and best practices

---

## 🚀 Features

- Persist records using Spring Data JPA
- Fetch all records
- Group records dynamically by:
  - `category`
  - `type`
- Sort records dynamically by:
  - `amount`
  - `category`
  - `type`
- Ascending and descending sort support
- In-memory H2 database (no setup required)
- REST API testing using JUnit 5 and MockMvc
- Clean layered architecture (Controller, Service, Repository)

---

## 🛠 Tech Stack

- Java 17
- Spring Boot
- Spring Data JPA
- H2 Database
- Gradle
- JUnit 5
- MockMvc

---

## 📦 RecordEntity Structure

```json
{
  "id": 1,
  "category": "Food",
  "type": "Expense",
  "amount": 200
}
📂 Project Structure
src
├── main
│   ├── java
│   │   └── com.example.jsongroupby
│   │       ├── controller
│   │       │   └── RecordController.java
│   │       ├── service
│   │       │   └── RecordService.java
│   │       ├── repository
│   │       │   └── RecordRepository.java
│   │       ├── entity
│   │       │   └── RecordEntity.java
│   │       └── JsonGroupByApiApplication.java
│   └── resources
│       └── application.yml
└── test
    └── java
        └── com.example.jsongroupby
            └── RecordControllerTest.java
▶️ How to Run the Application
Clone the repository
git clone https://github.com/<your-username>/json-groupby-api.git
cd json-groupby-api
Run the application
./gradlew bootRun
Application runs at
http://localhost:8080
🔗 API Endpoints
Get all records
GET /api/records
Response:

[
  {
    "id": 1,
    "category": "Food",
    "type": "Expense",
    "amount": 200
  }
]
Group records
Group by category:

GET /api/records/group-by?field=category
Group by type:

GET /api/records/group-by?field=type
Response example:

{
  "Food": [
    {
      "id": 1,
      "category": "Food",
      "type": "Expense",
      "amount": 200
    }
  ],
  "Travel": [
    {
      "id": 3,
      "category": "Travel",
      "type": "Expense",
      "amount": 1500
    }
  ]
}
Sort records
Sort by amount (ascending):

GET /api/records/sort?field=amount&order=asc
Sort by amount (descending):

GET /api/records/sort?field=amount&order=desc
🧪 Running Tests
This project includes JUnit 5 and MockMvc tests for REST endpoints.

Run all tests using:

./gradlew test
Successful execution:

BUILD SUCCESSFUL
🧠 Key Concepts Used
Java Streams (groupingBy, Comparator)

RESTful API design

Spring Boot auto-configuration

Dependency Injection

Layered backend architecture

In-memory database for fast execution

Unit and integration testing

📌 Notes
Sample data is preloaded using CommandLineRunner

H2 database resets on every application restart

No external database configuration required

✅ Assignment Status
 Group By functionality

 Sort functionality

 REST APIs

 JPA persistence

 Unit & integration tests

 Clean code structure

 Ready for submission

👤 Author
Abhijeet Gupta
Backend / Java Developer