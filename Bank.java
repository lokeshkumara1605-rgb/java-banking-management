package com.bank;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

public class Bank {
    private final Map<String, BankAccount> accounts = new LinkedHashMap<>();

    public void addAccount(BankAccount account) {
        if (account == null) throw new IllegalArgumentException("Account cannot be null.");
        if (accounts.containsKey(account.getAccountNumber())) {
            throw new IllegalArgumentException("An account with this number already exists.");
        }
        accounts.put(account.getAccountNumber(), account);
    }

    public BankAccount findAccount(String accountNumber) {
        BankAccount account = accounts.get(accountNumber);
        if (account == null) throw new IllegalArgumentException("Account not found.");
        return account;
    }

    public Collection<BankAccount> getAllAccounts() {
        return accounts.values();
    }
}
