# JSON GroupBy & Sort API

A Spring Boot REST API to store JSON records and perform dynamic
Group By and Sort operations using Java Streams and Spring Data JPA.

This project is implemented as part of a backend assignment and follows
REST principles with no UI, fully testable via Postman.

---

## 🚀 Features

- Store JSON records using JPA
- Fetch all records
- Group records dynamically by category or type
- Sort records dynamically by amount, category, or type
- Ascending and descending sort support
- In-memory H2 database (no setup required)
- Fully testable using Postman
- Unit tests using JUnit 5 and MockMvc

---

## 🧰 Tech Stack

- Java 17
- Spring Boot
- Spring Data JPA
- H2 Database
- Gradle
- REST APIs (No UI)
- JUnit 5
- MockMvc

---

## ▶ How to Run the Project

1. Clone the repository
2. Open the project in IntelliJ IDEA
3. Ensure Java 17 is installed
4. Run JsonGroupByApiApplication
5. Application runs at http://localhost:8080

---

## 📁 Project Structure

src/main/java/com/example/jsongroupby
│
├── controller
│   └── RecordController.java
│
├── service
│   └── RecordService.java
│
├── repository
│   └── RecordRepository.java
│
├── entity
│   └── RecordEntity.java
│
└── JsonGroupByApiApplication.java

src/test/java/com/example/jsongroupby
│
└── RecordControllerTest.java

---

## 📌 API Endpoints

### 1️⃣ Get All Records

GET /api/records

Returns all stored records.

---

### 2️⃣ Group Records

Group by category  
GET /api/records/group-by?field=category

Group by type  
GET /api/records/group-by?field=type

---

### 3️⃣ Sort Records

Sort by amount (ascending)  
GET /api/records/sort?field=amount&order=asc

Sort by amount (descending)  
GET /api/records/sort?field=amount&order=desc

Sort by category  
GET /api/records/sort?field=category&order=asc

---

## ⚠ Error Handling

- 400 – Invalid group or sort field
- 400 – Invalid sort order

---

## 🧪 Testing

- Controller tests implemented using JUnit 5 and MockMvc
- Covers record fetch, grouping, and sorting APIs

Run tests using:
./gradlew test

---

## ✅ Assignment Checklist

- [x] Java-based implementation
- [x] Spring Boot REST APIs (No UI)
- [x] JSON record persistence
- [x] Group By functionality
- [x] Sort functionality
- [x] Ascending & descending order
- [x] Validation & error handling
- [x] Tested using Postman
- [x] JUnit tests included
- [x] Gradle project structure
- [x] README documentation

---

### 📌 Notes for Evaluators

- Grouping implemented using Java Streams groupingBy
- Sorting implemented using Comparator
- H2 database resets on application restart
- Focus on backend fundamentals and clean architecture

---

👤 Author  
Abhijeet Gupta  
Backend / Java Developer
