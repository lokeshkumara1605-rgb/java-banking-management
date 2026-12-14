# Manual Test Cases

Run the application using the commands in README.md. Demo accounts are available at startup.

| ID | Scenario | Input / Action | Expected result |
|---|---|---|---|
| TC01 | Deposit to savings | Deposit ₹500 into SA1001 | Success; balance becomes ₹5,500 |
| TC02 | Withdraw from savings | Withdraw ₹1,000 from SA1001 | Success; balance becomes ₹4,000 |
| TC03 | Savings minimum balance | Withdraw ₹4,700 from SA1001 | Rejected; minimum ₹500 must remain |
| TC04 | Current overdraft | Withdraw ₹12,000 from CA2001 | Success; balance becomes -₹2,000 |
| TC05 | Exceed overdraft | Withdraw ₹14,000 from CA2001 | Rejected |
| TC06 | Zero deposit | Deposit ₹0 | Rejected; amount must be positive |
| TC07 | Negative withdrawal | Withdraw -₹100 | Rejected |
| TC08 | Unknown account | Search account `XX9999` | Account-not-found message |
| TC09 | Duplicate account | Create another account with SA1001 | Duplicate account rejected |
| TC10 | Transaction history | Deposit then view history | Completed transaction is listed |

## Test execution record
Fill in the Actual Result and Pass/Fail columns after running the program during your own verification.
