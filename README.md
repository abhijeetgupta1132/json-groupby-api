# JSON Group By & Sort API (Spring Boot)

A backend REST API built using **Spring Boot** that supports **dynamic GROUP BY and SORT BY operations on JSON data**, backed by an in-memory **H2 database**.  
This project demonstrates clean backend architecture, REST API design, Java Streams usage, and basic JUnit testing.

---

## 🚀 Features

- REST APIs to fetch records
- Dynamic **GROUP BY** on fields (`category`, `type`)
- Dynamic **SORT BY** on fields (`amount`, `category`, `type`)
- Ascending / Descending sort support
- In-memory H2 database (no setup required)
- JPA + Hibernate for persistence
- JUnit + MockMvc tests
- Clean layered architecture (Controller → Service → Repository)

---

## 🛠️ Tech Stack

- Java 17
- Spring Boot 3.x
- Spring Web
- Spring Data JPA
- H2 Database
- JUnit 5
- MockMvc
- Gradle

---

## 📂 Project Structure

src
├── main
│ ├── java/com/example/jsongroupby
│ │ ├── controller
│ │ │ └── RecordController.java
│ │ ├── service
│ │ │ └── RecordService.java
│ │ ├── repository
│ │ │ └── RecordRepository.java
│ │ ├── entity
│ │ │ └── RecordEntity.java
│ │ └── JsonGroupByApiApplication.java
│ └── resources
└── test
└── java/com/example/jsongroupby
└── RecordControllerTest.java


---

## 🧾 Data Model

**RecordEntity**

```json
{
  "id": 1,
  "category": "Food",
  "type": "Expense",
  "amount": 200
}
▶️ How to Run the Application
1️⃣ Clone the repository
git clone <your-repository-url>
cd json-groupby-api
2️⃣ Run the application
./gradlew bootRun
The application will start at:

http://localhost:8080
🔗 API Endpoints
📌 Get all records
GET /api/records
Response:

[
  {
    "category": "Food",
    "type": "Expense",
    "amount": 200,
    "id": 1
  }
]
📌 Group records
Group by category:

GET /api/records/group-by?field=category
Group by type:

GET /api/records/group-by?field=type
📌 Sort records
Sort by amount (ascending):

GET /api/records/sort?field=amount&order=asc
Sort by amount (descending):

GET /api/records/sort?field=amount&order=desc
🧪 Running Tests
This project uses JUnit 5 and MockMvc for testing.

Run all tests using:

./gradlew test
Expected output:

BUILD SUCCESSFUL
🧠 Key Concepts Demonstrated
Java Streams (groupingBy, Comparator)

RESTful API design

Clean separation of concerns

In-memory database usage

Unit & integration testing

Gradle build management

✅ Assignment Status
✔ APIs implemented

✔ Group By functionality completed

✔ Sort By functionality completed

✔ Unit tests passing

✔ Ready for submission

👤 Author
Abhijeet Gupta
Backend / Java Developer
Spring Boot | Java | REST APIs