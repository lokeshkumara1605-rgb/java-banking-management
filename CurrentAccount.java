package com.bank;

public class CurrentAccount extends BankAccount {
    private final double overdraftLimit;

    public CurrentAccount(String accountNumber, String accountHolder,
                          double openingBalance, double overdraftLimit) {
        super(accountNumber, accountHolder, openingBalance);
        if (overdraftLimit < 0) {
            throw new IllegalArgumentException("Overdraft limit cannot be negative.");
        }
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    protected boolean canWithdraw(double amount) {
        return amount <= getBalance() + overdraftLimit;
    }

    @Override
    public String getAccountType() { return "Current"; }
}
