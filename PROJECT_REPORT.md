# Java Banking Management System
## Object-Oriented Programming in Java — Project Report

### 1. Abstract
The Java Banking Management System is a menu-driven console application developed to demonstrate Object-Oriented Programming principles. It supports account creation, deposits, withdrawals, balance enquiries, account listing and transaction-history viewing. Savings and Current accounts share a common abstract parent class while applying different withdrawal rules.

### 2. Introduction
Banking applications manage account information and financial transactions. This project models a small banking workflow in Java and uses classes, objects, encapsulation, inheritance, abstraction, interfaces and polymorphism to organize the program.

### 3. Objectives
- Apply OOP concepts in a practical Java application.
- Create reusable account classes using inheritance.
- Protect account data through encapsulation.
- Validate deposits and withdrawals.
- Maintain a transaction history for each account.
- Document the design with a UML class diagram and test cases.

### 4. Scope
The application is intended for academic demonstration. It runs in a terminal and stores data in memory during one execution. Database storage, authentication, networking and real payment processing are outside the current scope.

### 5. Functional Requirements
1. Create a Savings or Current account.
2. Deposit a positive amount into an existing account.
3. Withdraw an allowed amount from an existing account.
4. Display account details and balance.
5. Display transaction history.
6. List all registered accounts.
7. Reject duplicate account numbers and invalid transactions.

### 6. Non-Functional Requirements
- Readable, modular Java code.
- Clear validation and error messages.
- Use of standard Java libraries only.
- JDK 17 or later.
- Simple text-based user interface.

### 7. OOP Design
- **Encapsulation:** Account number, holder name and balance are private.
- **Inheritance:** SavingsAccount and CurrentAccount extend BankAccount.
- **Abstraction:** BankAccount defines shared behavior and the abstract account-type method.
- **Interface:** BankAccount implements TransactionOperations.
- **Polymorphism:** Overridden withdrawal rules and account-type methods are invoked through BankAccount references.
- **Constructors:** Initialize valid account and transaction objects.

### 8. Module Description
| Module | Responsibility |
|---|---|
| Main | Displays menu and accepts user input |
| Bank | Stores accounts and looks them up by account number |
| BankAccount | Shared account data and transaction behavior |
| SavingsAccount | Enforces minimum balance |
| CurrentAccount | Applies overdraft limit |
| Transaction | Stores transaction type, amount, balance and timestamp |
| TransactionOperations | Defines deposit, withdraw and balance operations |

### 9. Business Rules
- Deposit and withdrawal amounts must be greater than zero.
- A Savings account must retain its configured minimum balance.
- A Current account may use its configured overdraft limit.
- An account number must be unique.
- An unknown account number is rejected.
- Invalid operations do not create a transaction record.

### 10. How to Execute
```bash
javac -d out src/com/bank/*.java
java -cp out com.bank.Main
```

### 11. Limitations and Future Enhancements
Current limitations include in-memory storage, no login, and no persistent database. Future versions can add JDBC with MySQL, user authentication, account statements, a graphical interface, automated unit tests, and role-based access.

### 12. Conclusion
The project demonstrates how Java OOP concepts can be combined to create a modular banking application. It provides a foundation for learning class design, inheritance, abstraction, interfaces, validation and basic transaction management.
