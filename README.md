# Java Banking Management System

A menu-driven Java console application demonstrating core Object-Oriented Programming (OOP) concepts through basic banking operations.

## Features
- Create Savings and Current accounts
- Deposit and withdraw money with validation
- Check account details and current balance
- View transaction history with timestamps
- List all registered accounts
- Savings minimum-balance rule and Current-account overdraft limit
- Duplicate account-number prevention

## OOP concepts demonstrated
| Concept | Where it is used |
|---|---|
| Class and Object | `BankAccount`, `SavingsAccount`, `Bank`, `Transaction` |
| Constructor | Account and transaction initialization |
| Encapsulation | Private account fields and controlled methods |
| Inheritance | `SavingsAccount` and `CurrentAccount` extend `BankAccount` |
| Abstraction | `BankAccount` is abstract |
| Interface | `BankAccount` implements `TransactionOperations` |
| Polymorphism | `getAccountType()` and `canWithdraw()` are overridden |
| Access modifiers | `private`, `protected`, and `public` |

## Requirements
- Java Development Kit (JDK) 17 or later
- Terminal / Command Prompt

## Run the project
From the project root:

```bash
javac -d out src/com/bank/*.java
java -cp out com.bank.Main
```

On Windows PowerShell, the same commands work if the JDK `bin` folder is on PATH.

## Demo accounts
The program starts with two in-memory demo accounts:
- Savings: `SA1001` (opening balance ₹5,000; minimum balance ₹500)
- Current: `CA2001` (opening balance ₹10,000; overdraft limit ₹3,000)

Create your own accounts from the menu. Data is stored in memory and resets when the application exits; database persistence is not included in this learning version.

## Project structure
```text
Java_Banking_Management_System/
├── src/com/bank/       # Java source code
├── docs/               # Project report, UML and design notes
├── tests/              # Manual test cases
├── screenshots/        # Add your own execution screenshots
└── README.md
```

## Important note
This is an educational console project, not production banking software. It does not connect to a real bank, use a database, authenticate users, or provide financial transaction security.
