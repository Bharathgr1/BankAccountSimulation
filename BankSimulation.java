package com.elevate;

import java.util.ArrayList;
import java.util.List;

// Parent Class
class Account {
    protected String accountHolder;
    protected double balance;
    protected List<String> transactionHistory;

    // Constructor
    public Account(String accountHolder, double initialBalance) {
        this.accountHolder = accountHolder;
        this.balance = initialBalance;
        this.transactionHistory = new ArrayList<>();
        transactionHistory.add("Account created with balance: " + initialBalance);
    }

    // Deposit method
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            transactionHistory.add("Deposited: " + amount);
            System.out.println("Deposited ₹" + amount + " successfully.");
        } else {
            System.out.println("Deposit amount must be positive!");
        }
    }

    // Withdraw method
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            transactionHistory.add("Withdrawn: " + amount);
            System.out.println("Withdrawn ₹" + amount + " successfully.");
        } else {
            System.out.println("Insufficient balance or invalid amount!");
        }
    }

    // Show balance
    public void showBalance() {
        System.out.println("Current Balance: ₹" + balance);
    }

    // Show transaction history
    public void showTransactionHistory() {
        System.out.println("Transaction History:");
        for (String record : transactionHistory) {
            System.out.println("- " + record);
        }
    }
}

// Child Class (Method Overriding Example)
class SavingsAccount extends Account {
    private double interestRate;

    public SavingsAccount(String accountHolder, double initialBalance, double interestRate) {
        super(accountHolder, initialBalance);
        this.interestRate = interestRate;
    }

    // Overriding withdraw method to impose a withdrawal limit
    @Override
    public void withdraw(double amount) {
        if (amount > 20000) {
            System.out.println("Withdrawal limit exceeded! Max ₹20000 at a time.");
        } else {
            super.withdraw(amount);
        }
    }

    public void addInterest() {
        double interest = balance * (interestRate / 100);
        deposit(interest);
        transactionHistory.add("Interest added: " + interest);
    }
}

// Main Class
public class BankSimulation {
    public static void main(String[] args) {
        SavingsAccount acc1 = new SavingsAccount("Bharath", 5000, 5.0);

        acc1.deposit(2000);
        acc1.withdraw(1500);
        acc1.withdraw(25000); // Should be blocked
        acc1.addInterest();
        acc1.showBalance();
        acc1.showTransactionHistory();
    }
}
