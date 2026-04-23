package com.ritesh.bank;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Account {
    private String accountNumber;
    private String holderName;
    private double balance;
    private String accountType;
    private List<Transaction> transactions;
    private LocalDateTime createdAt;

    public Account(String accountNumber, String holderName, String accountType, double initialDeposit) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.accountType = accountType;
        this.balance = initialDeposit;
        this.transactions = new ArrayList<>();
        this.createdAt = LocalDateTime.now();
        if (initialDeposit > 0) {
            transactions.add(new Transaction("DEPOSIT", initialDeposit, balance));
        }
    }

    public void deposit(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be positive");
        balance += amount;
        transactions.add(new Transaction("DEPOSIT", amount, balance));
    }

    public void withdraw(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be positive");
        if (amount > balance) throw new IllegalStateException("Insufficient balance");
        balance -= amount;
        transactions.add(new Transaction("WITHDRAWAL", amount, balance));
    }

    public void transfer(Account to, double amount) {
        this.withdraw(amount);
        to.balance += amount;
        to.transactions.add(new Transaction("TRANSFER_IN from " + this.accountNumber, amount, to.balance));
        this.transactions.add(new Transaction("TRANSFER_OUT to " + to.accountNumber, amount, this.balance));
    }

    public String getAccountNumber() { return accountNumber; }
    public String getHolderName() { return holderName; }
    public double getBalance() { return balance; }
    public String getAccountType() { return accountType; }
    public List<Transaction> getTransactions() { return transactions; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    @Override
    public String toString() {
        return String.format("Account[%s | %s | %s | Balance: %.2f]",
                accountNumber, holderName, accountType, balance);
    }
}
