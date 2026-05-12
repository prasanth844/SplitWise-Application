# 💰 Splitwise Clone — Backend REST API

A backend REST API application built with **Spring Boot** that replicates core features of the Splitwise expense splitting application. Users can create groups, add expenses, and automatically calculate balances between group members.

---

## 🛠️ Tech Stack

| Technology | Version |
|---|---|
| Java | 21 |
| Spring Boot | 4.0.6 |
| MySQL | 8.0 |
| JPA / Hibernate | 7.2.12 |
| Lombok | Latest |
| Maven | Latest |

---

## 📁 Project Structure

```
com.accciojob.splitwise
    ├── model
    │     ├── User.java
    │     ├── Group.java
    │     ├── Expense.java
    │     └── Balance.java
    ├── repository
    │     ├── UserRepository.java
    │     ├── GroupRepository.java
    │     ├── ExpenseRepository.java
    │     └── BalanceRepository.java
    ├── service
    │     ├── UserService.java
    │     └── GroupService.java
    ├── controller
    │     ├── UserController.java
    │     └── GroupController.java
    └── dto
          ├── UserRequestDto.java
          ├── UserResponseDto.java
          ├── GroupRequestDto.java
          ├── GroupResponseDto.java
          ├── AddUserRequestDto.java
          ├── ExpenseRequestDto.java
          ├── ExpenseResponseDto.java
          └── PayRequestDto.java
```

---

## 🗄️ Database Design

### Entity Relationships

```
User ←──ManyToMany──→ Group
User ←──OneToMany───→ Expense (paid by)
User ←──OneToMany───→ Balance (paying)
User ←──OneToMany───→ Balance (receiving)
Group ←──OneToMany──→ Expense
Expense ←─ManyToOne─→ Group
Expense ←─ManyToOne─→ User
Balance ←─ManyToOne─→ User (payer)
Balance ←─ManyToOne─→ User (receiver)
```

### Database Tables

```
users                    groups
─────────────────        ──────────────
id | name | email        id | name

group_users              expense
───────────────────      ──────────────────────────────────
group_id | user_id       id | name | amount | group_id | paid_by_user_id

balance
────────────────────────────────────────
id | amount | paying_user_id | receiving_user_id
```

---

## 🚀 How to Run

### Prerequisites
- Java 21 installed
- MySQL 8.0 installed and running
- Maven installed

### Step 1 — Clone the Repository
```bash
git clone https://github.com/yourname/splitwise.git
cd splitwise
```

### Step 2 — Create MySQL Database
```sql
CREATE DATABASE splitwise;
```

### Step 3 — Configure `application.properties`
```properties
spring.application.name=splitwise

spring.datasource.url=jdbc:mysql://localhost:3306/splitwise
spring.datasource.username=root
spring.datasource.password=yourpassword
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect
```

### Step 4 — Run the Application
```bash
mvn spring-boot:run
```

> App starts at `http://localhost:8080` ✅

---

## 📡 API Documentation

### 👤 User APIs

| Method | Endpoint | Description | Request Body |
|---|---|---|---|
| POST | `/user/create` | Create new user | `{ name, email }` |
| GET | `/user/{userId}` | Get user by ID | — |
| DELETE | `/user/{userId}` | Delete user | — |
| POST | `/user/{userId}/pay` | Pay another user | `{ receivingUserId, amount }` |

#### Create User — Request
```json
{
    "name": "Alice",
    "email": "alice@gmail.com"
}
```

#### Create User — Response
```json
{
    "id": 1,
    "name": "Alice",
    "email": "alice@gmail.com"
}
```

---

### 👥 Group APIs

| Method | Endpoint | Description | Request Body |
|---|---|---|---|
| POST | `/group/create` | Create new group | `{ name, userIds[] }` |
| GET | `/group/{groupId}` | Get group by ID | — |
| DELETE | `/group/{groupId}` | Delete group | — |
| POST | `/group/{groupId}/addUser` | Add users to group | `{ userIds[] }` |
| POST | `/group/{groupId}/deleteUser` | Remove users from group | `{ userIds[] }` |
| POST | `/group/{groupId}/addExpense` | Add expense to group | `{ name, amount, userId }` |
| GET | `/group/{groupId}/getAllExpenses` | Get all expenses | — |
| GET | `/group/{groupId}/simplify` | Simplify balances | — |

#### Create Group — Request
```json
{
    "name": "Trip Group",
    "userIds": [1, 2, 3]
}
```

#### Create Group — Response
```json
{
    "id": 1,
    "name": "Trip Group",
    "memberNames": ["Alice", "Bob", "Charlie"]
}
```

#### Add Expense — Request
```json
{
    "name": "Dinner",
    "amount": 3000,
    "userId": 1
}
```

#### Add Expense — Response
```json
{
    "id": 1,
    "name": "Dinner",
    "amount": 3000.00,
    "paidByName": "Alice"
}
```

---

## ⚙️ Core Business Logic

### Expense Splitting
```
Group: Alice, Bob, Charlie
Expense: Dinner = 3000 (Alice paid)

splitAmount = 3000 / 3 = 1000

Balance updates:
  Bob     owes Alice → 1000
  Charlie owes Alice → 1000
```

### Balance Update Logic
```
Case 1 → No balance exists
         create new Balance record

Case 2 → Balance already exists (Bob owes Alice)
         update amount → add splitAmount

Case 3 → Reverse balance exists (Alice owes Bob)
         subtract amount → flip if negative
```

---

## 🔧 Key Features

- ✅ User Management (Create, Get, Delete)
- ✅ Group Management (Create, Get, Delete)
- ✅ Add/Remove Members from Group
- ✅ Add Expenses with Auto Split
- ✅ Automatic Balance Calculation
- ✅ DTO Pattern for Clean API Layer
- ✅ Proper HTTP Status Codes
- ✅ Error Handling with RuntimeException
- ✅ BigDecimal for Precise Money Calculation

---

## 📦 Dependencies

```xml
<!-- Spring Boot Web -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-web</artifactId>
</dependency>

<!-- Spring Data JPA -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-data-jpa</artifactId>
</dependency>

<!-- MySQL Driver -->
<dependency>
    <groupId>com.mysql</groupId>
    <artifactId>mysql-connector-j</artifactId>
    <scope>runtime</scope>
</dependency>

<!-- Lombok -->
<dependency>
    <groupId>org.projectlombok</groupId>
    <artifactId>lombok</artifactId>
    <optional>true</optional>
</dependency>
```

---

## 🧪 Testing with Postman

### Step by Step Testing

```
Step 1 → POST /user/create     → create Alice, Bob, Charlie
Step 2 → POST /group/create    → create group with all 3 users
Step 3 → POST /group/1/addExpense → add Dinner expense (Alice paid)
Step 4 → GET  /group/1/getAllExpenses → verify expense added
Step 5 → Check MySQL balance table → verify balances updated
```

---

## 🔮 Future Enhancements

- [ ] Spring Security + JWT Authentication
- [ ] Login / Register APIs
- [ ] Simplify Balances Algorithm
- [ ] React Frontend
- [ ] Email Notifications
- [ ] Payment Settlement

---

## 👨‍💻 Author

**Your Name**
- GitHub: [prasanth844](https://github.com/prasanth844))
- LinkedIn: [manikanta-prasanth](https://www.linkedin.com/in/manikanta-prasanth-3559a41b6/))

---
