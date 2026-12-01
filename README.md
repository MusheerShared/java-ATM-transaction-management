# ATM Transaction Management System

A simple console-based ATM Transaction Management System built using **Java**. This project simulates basic ATM operations such as account login, balance checking, deposits, withdrawals, and viewing transaction statements.

## Features

- **Multiple Accounts:** Supports multiple predefined dummy bank accounts.
- **Account Authentication:** Login using account number and PIN.
- **PIN Security:** Blocks an account after 3 incorrect PIN attempts.
- **Check Balance:** View the current account balance.
- **Deposit:** Deposit money into an account.
- **Withdraw:** Withdraw money if sufficient balance is available.
- **Mini Statement:** View transaction history, including transaction type, amount, date, and remaining balance.
- **Logout:** Safely exit the ATM session.

## Technologies Used

- Java
- Object-Oriented Programming (OOP)
- Java Arrays
- Java Scanner
- Java Date and Time API

## Project Structure

```text
atm/
├── Main.java
├── Account.java
└── Statement.java
```

## Demo Accounts

| Account Number | Holder Name | PIN | Initial Balance |
|---|---|---|---:|
| 1001 | John | 1234 | ₹5,000 |
| 1002 | David | 2345 | ₹10,000 |
| 1003 | Alice | 3456 | ₹7,500 |
| 1004 | Robert | 4567 | ₹12,000 |
| 1005 | Smith | 5678 | ₹3,000 |

## How to Run

### 1. Clone the Repository

```bash
git clone <your-repository-url>
```

### 2. Navigate to the Project Directory

```bash
cd <project-directory>
```

### 3. Compile the Java Files

```bash
javac atm/*.java
```

### 4. Run the Application

```bash
java atm.Main
```

## ATM Menu

```text
====== ATM MENU ======

1. Check Balance
2. Deposit
3. Withdraw
4. Mini Statement
5. Logout

Enter your choice:
```

## Concepts Demonstrated

This project demonstrates fundamental Java programming concepts:

- Classes and Objects
- Constructors
- Encapsulation
- Arrays of Objects
- Methods and Return Types
- Conditional Statements
- Loops
- User Input Handling
- Basic Authentication
- Date and Time Handling

## Limitations

- Account details are predefined in the source code.
- Transaction history is stored in memory using arrays.
- Data is not permanently stored after the application exits.
- Each account supports a maximum of 100 recorded transactions.

## Author

Developed as a **Java Mini Project for BCA 3rd Semester**.
