package com.bank;

import java.util.Scanner;

public class Main {
    private static final Scanner SCANNER = new Scanner(System.in);
    private static final Bank BANK = new Bank();

    public static void main(String[] args) {
        seedDemoAccounts();
        System.out.println("========================================");
        System.out.println("       JAVA BANKING MANAGEMENT SYSTEM");
        System.out.println("========================================");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Choose an option: ");
            try {
                switch (choice) {
                    case 1 -> createAccount();
                    case 2 -> performDeposit();
                    case 3 -> performWithdrawal();
                    case 4 -> showBalance();
                    case 5 -> showTransactions();
                    case 6 -> listAccounts();
                    case 0 -> running = false;
                    default -> System.out.println("Invalid option. Please try again.");
                }
            } catch (IllegalArgumentException ex) {
                System.out.println("Error: " + ex.getMessage());
            }
        }
        System.out.println("Thank you for using the Banking Management System.");
    }

    private static void seedDemoAccounts() {
        BANK.addAccount(new SavingsAccount("SA1001", "Demo User", 5000.00, 500.00));
        BANK.addAccount(new CurrentAccount("CA2001", "Business User", 10000.00, 3000.00));
    }

    private static void printMenu() {
        System.out.println("\n--------------- MAIN MENU ---------------");
        System.out.println("1. Create account");
        System.out.println("2. Deposit money");
        System.out.println("3. Withdraw money");
        System.out.println("4. Check balance");
        System.out.println("5. View transaction history");
        System.out.println("6. List all accounts");
        System.out.println("0. Exit");
        System.out.println("-----------------------------------------");
    }

    private static void createAccount() {
        System.out.println("\nAccount type: 1. Savings  2. Current");
        int type = readInt("Select type: ");
        String number = readText("Account number: ");
        String holder = readText("Account holder name: ");
        double opening = readDouble("Opening balance: ₹");
        BankAccount account;
        if (type == 1) {
            double minimum = readDouble("Minimum balance: ₹");
            account = new SavingsAccount(number, holder, opening, minimum);
        } else if (type == 2) {
            double limit = readDouble("Overdraft limit: ₹");
            account = new CurrentAccount(number, holder, opening, limit);
        } else {
            throw new IllegalArgumentException("Choose account type 1 or 2.");
        }
        BANK.addAccount(account);
        System.out.println("Account created successfully.");
    }

    private static void performDeposit() {
        BankAccount account = BANK.findAccount(readText("Account number: "));
        account.deposit(readDouble("Deposit amount: ₹"));
    }

    private static void performWithdrawal() {
        BankAccount account = BANK.findAccount(readText("Account number: "));
        account.withdraw(readDouble("Withdrawal amount: ₹"));
    }

    private static void showBalance() {
        BankAccount account = BANK.findAccount(readText("Account number: "));
        account.displayAccountDetails();
    }

    private static void showTransactions() {
        BankAccount account = BANK.findAccount(readText("Account number: "));
        System.out.println("\n------ TRANSACTION HISTORY ------");
        if (account.getTransactionHistory().isEmpty()) {
            System.out.println("No transactions available.");
        } else {
            account.getTransactionHistory().forEach(System.out::println);
        }
        System.out.println("---------------------------------");
    }

    private static void listAccounts() {
        System.out.println("\n------ REGISTERED ACCOUNTS ------");
        if (BANK.getAllAccounts().isEmpty()) {
            System.out.println("No accounts found.");
        }
        for (BankAccount account : BANK.getAllAccounts()) {
            System.out.printf("%s | %s | %s | ₹%.2f%n",
                    account.getAccountNumber(), account.getAccountHolder(),
                    account.getAccountType(), account.getBalance());
        }
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try { return Integer.parseInt(SCANNER.nextLine().trim()); }
            catch (NumberFormatException ex) { System.out.println("Enter a valid whole number."); }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try { return Double.parseDouble(SCANNER.nextLine().trim()); }
            catch (NumberFormatException ex) { System.out.println("Enter a valid amount."); }
        }
    }

    private static String readText(String prompt) {
        System.out.print(prompt);
        return SCANNER.nextLine().trim();
    }
}
