package com.bank;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class BankAccount implements TransactionOperations {
    private final String accountNumber;
    private final String accountHolder;
    private double balance;
    private final List<Transaction> transactions;

    protected BankAccount(String accountNumber, String accountHolder, double openingBalance) {
        if (accountNumber == null || accountNumber.isBlank()) {
            throw new IllegalArgumentException("Account number cannot be empty.");
        }
        if (accountHolder == null || accountHolder.isBlank()) {
            throw new IllegalArgumentException("Account holder name cannot be empty.");
        }
        if (openingBalance < 0) {
            throw new IllegalArgumentException("Opening balance cannot be negative.");
        }
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = openingBalance;
        this.transactions = new ArrayList<>();
        if (openingBalance > 0) {
            transactions.add(new Transaction("OPENING", openingBalance, balance));
        }
    }

    public String getAccountNumber() { return accountNumber; }
    public String getAccountHolder() { return accountHolder; }

    @Override
    public double getBalance() { return balance; }

    @Override
    public void deposit(double amount) {
        validatePositiveAmount(amount);
        balance += amount;
        transactions.add(new Transaction("DEPOSIT", amount, balance));
        System.out.printf("Deposit successful. New balance: ₹%.2f%n", balance);
    }

    @Override
    public void withdraw(double amount) {
        validatePositiveAmount(amount);
        if (!canWithdraw(amount)) {
            throw new IllegalArgumentException("Withdrawal denied: insufficient available balance.");
        }
        balance -= amount;
        transactions.add(new Transaction("WITHDRAW", amount, balance));
        System.out.printf("Withdrawal successful. New balance: ₹%.2f%n", balance);
    }

    protected boolean canWithdraw(double amount) {
        return amount <= balance;
    }

    protected static void validatePositiveAmount(double amount) {
        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException("Amount must be a positive number.");
        }
    }

    public List<Transaction> getTransactionHistory() {
        return Collections.unmodifiableList(transactions);
    }

    public abstract String getAccountType();

    public void displayAccountDetails() {
        System.out.println("\n------ ACCOUNT DETAILS ------");
        System.out.println("Account type   : " + getAccountType());
        System.out.println("Account number : " + accountNumber);
        System.out.println("Account holder : " + accountHolder);
        System.out.printf("Balance        : ₹%.2f%n", balance);
        System.out.println("-----------------------------");
    }
}
