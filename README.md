# **Candidate_Project_Wipro**

An enterprise-grade Java application designed to manage candidate evaluation results (**PASS / FAIL**) using a **layered architecture** consisting of **Java Beans, DAO, Service, and Utility layers**, with **MySQL (XAMPP)** as the persistent data store.

This project follows **industry-standard coding practices** and demonstrates real-world implementation of **JDBC, MVC, and database-driven business logic**.

---

## **📌 Project Overview**

The **Candidate Project** is built to automate the evaluation and storage of candidate assessment results.
It accepts candidate information, applies business rules to determine **PASS / FAIL**, and stores the final result securely in a MySQL database.

---

## **🏗️ System Architecture**

The application follows a **multi-layered enterprise architecture**:

```
Presentation Layer (Controller)
        ↓
Service Layer (Business Logic)
        ↓
DAO Layer (Data Access)
        ↓
Database (MySQL - XAMPP)
```

---

## **🧩 Layer Responsibilities**

| Layer      | Description                            |
| ---------- | -------------------------------------- |
| Bean       | Represents candidate data model        |
| DAO        | Handles database operations            |
| Service    | Implements PASS/FAIL business logic    |
| Util       | Manages JDBC connection                |
| Controller | Accepts input and coordinates workflow |

---

## **🛠️ Technology Stack**

* **Java**
* **JDBC**
* **MySQL (XAMPP)**
* **Apache Tomcat**
* **Eclipse IDE**
* **MVC Architecture**

---

## **🗄️ Database Design**

### **Database Name**

```
candidate_db
```

### **Table Name**

```
candidate
```

### **Table Schema**

```sql
CREATE TABLE candidate (
    candidate_id INT PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    marks INT NOT NULL,
    result VARCHAR(10) NOT NULL
);
```

---

## **🎯 Business Rule**

Candidate result is calculated based on marks:

| Marks | Result |
| ----- | ------ |
| ≥ 40  | PASS   |
| < 40  | FAIL   |

---

## **🔌 JDBC Configuration**

```
Database URL : jdbc:mysql://localhost:3306/candidate_db
Username     : root
Password     : (blank)
```

---

## **⚙️ Setup & Execution**

1. Install **XAMPP**
2. Start **Apache** and **MySQL**
3. Create database `candidate_db`
4. Execute the SQL schema
5. Import the project into **Eclipse**
6. Add **MySQL Connector (JDBC)**
7. Deploy on **Apache Tomcat**
8. Run the application

---

## **📈 Workflow**

1. Candidate details are submitted
2. Service layer evaluates marks
3. PASS / FAIL is computed
4. DAO persists data
5. Records stored in MySQL

---

## **📊 Sample Record**

| ID   | Name  | Marks | Result |
| ---- | ----- | ----- | ------ |
| 1001 | Rohit | 82    | PASS   |
| 1002 | Neha  | 29    | FAIL   |


