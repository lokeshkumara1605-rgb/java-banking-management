# Design Documentation

## Architecture
The application uses a simple layered structure:
- Presentation: `Main` handles menu display and input.
- Domain: `BankAccount`, `SavingsAccount`, `CurrentAccount`, and `Transaction` represent banking entities.
- Management: `Bank` stores and retrieves account objects.
- Contract: `TransactionOperations` defines common transaction operations.

## Class Responsibilities
- `TransactionOperations`: common operation contract.
- `BankAccount`: abstract base class; owns private account data and transaction history.
- `SavingsAccount`: requires the balance to remain at or above the minimum.
- `CurrentAccount`: permits withdrawals within the overdraft limit.
- `Transaction`: immutable record of a completed transaction.
- `Bank`: account registry; prevents duplicate account numbers.
- `Main`: console application entry point.

## Key Design Decisions
1. The balance is private and can only be changed through validated operations.
2. Transaction history is exposed as an unmodifiable list.
3. Withdrawal eligibility is implemented as an overridable method.
4. Money is represented with `double` for introductory simplicity. A production financial system should use `BigDecimal` and stronger transaction controls.
5. The account registry is in-memory and is not persisted after exit.
