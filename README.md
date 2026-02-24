# 🏥 Healthcare Appointment System – Automation Framework

## 📌 Project Overview

This project is a Selenium-based Automation Testing Framework developed for a Healthcare Appointment System.
It automates end-to-end scenarios including login validation, appointment booking, form validation, and UI verification.

The framework follows the **Page Object Model (POM)** design pattern and is built using **Java, Selenium, TestNG, and Maven**.

---

## 🛠 Tech Stack

* Java 17
* Selenium WebDriver 4.18.1
* TestNG 7.9.0
* Maven
* Page Object Model (POM)
* Git & GitHub

---

## 📂 Project Structure

```
HealthcareAutomation
│
├── src
│   ├── main
│   │   └── java
│   │       ├── base
│   │       │   └── BaseTest.java
│   │       └── pages
│   │           ├── LoginPage.java
│   │           └── AppointmentPage.java
│   │
│   └── test
│       └── java
│           └── tests
│               └── FullFlowTest.java
│
├── testng.xml
├── pom.xml
└── README.md
```

---

## ✅ Test Scenarios Automated (15 Test Cases)

### 🔐 Login Module

* Valid login with correct credentials
* Invalid login with wrong password
* Empty username validation
* Empty password validation
* Both fields empty validation

### 📅 Appointment Module

* Book appointment with valid data
* Verify facility selection
* Verify healthcare program selection
* Validate required fields
* Verify date selection
* Check confirmation message
* Multiple appointment booking
* Form reset behavior
* UI element visibility validation
* Logout verification

---

## ▶️ How to Run the Project

### 1️⃣ Clone the Repository

```bash
git clone https://github.com/your-username/Healthcare-Appointment-System-Automation.git
```

### 2️⃣ Navigate to Project Folder

```bash
cd HealthcareAutomation
```

### 3️⃣ Run Using Maven

```bash
mvn clean test
```

TestNG suite (`testng.xml`) will execute automatically.


## 🧱 Framework Design

* Uses **Page Object Model (POM)** for maintainability
* Separate Base class for WebDriver setup
* TestNG used for execution and assertions
* Maven used for dependency management
* Suite execution configured via `maven-surefire-plugin`

## 📊 Manual Testing

A complete Manual Test Report (Excel format) has been prepared before automation, covering:

* Functional test cases
* Validation checks
* Expected vs Actual results
* Test status tracking

## 🎯 Key Highlights

✔ End-to-End Automation Framework
✔ Real Healthcare Domain Project
✔ Clean Maven Structure
✔ Industry Standard Design Pattern (POM)
✔ Executed via TestNG Suite
✔ Git Version Controlled

## 👨‍💻 Author

**Shubham Sangale**
QA Automation Engineer
Specialized in Selenium | TestNG | Maven | Manual Testing


