package com.bank;

public class SavingsAccount extends BankAccount {
    private final double minimumBalance;

    public SavingsAccount(String accountNumber, String accountHolder,
                          double openingBalance, double minimumBalance) {
        super(accountNumber, accountHolder, openingBalance);
        if (minimumBalance < 0 || openingBalance < minimumBalance) {
            throw new IllegalArgumentException("Opening balance must meet the minimum balance.");
        }
        this.minimumBalance = minimumBalance;
    }

    @Override
    protected boolean canWithdraw(double amount) {
        return getBalance() - amount >= minimumBalance;
    }

    @Override
    public String getAccountType() { return "Savings"; }
}
