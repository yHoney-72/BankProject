# 🏦 Bank Management System (Java + JDBC)

A console-based **Bank Management System** built using **Core Java and JDBC**, which simulates real-world banking operations like account creation, deposits, withdrawals, and transaction tracking.

---

## 📌 Features

* 🆕 Create new bank account
* 👁️ View account details
* 💰 Deposit money
* 💸 Withdraw money
* 🔍 Check account balance
* 📜 Transaction history
* 🔐 Reset PIN with validation
* 🚫 Account freeze after multiple failed attempts
* 🧾 Input validation (email, phone, PIN, etc.)
* 🔄 Transaction handling with commit/rollback

---

## 🛠️ Tech Stack

* Java (Core Java)
* JDBC (Java Database Connectivity)
* MySQL
* SQL (DDL + DML)

---

## 🧠 Concepts Used

* JDBC Connection & PreparedStatement
* Exception Handling
* Input Validation using Regex
* Transaction Management (Commit/Rollback)
* Menu-driven CLI application
* Modular Programming

---

## 🗄️ Database Schema

### `account` table

* account_no (PK)
* name
* pin
* mobile_no
* gov_id
* email
* address
* balance
* status
* created_at

### `transaction_table`

* transaction_id (PK)
* account_no (FK)
* transaction_type (deposit/withdraw)
* amount
* reference_account
* transaction_time

---

## 🔐 Security Features

* PIN validation with retry limit
* Account freeze after multiple failed attempts
* Input sanitization using regex
* Transaction safety using rollback
