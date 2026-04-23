package com.ritesh.bank;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class BankCLI {
    private static Map<String, Account> accounts = new HashMap<>();
    private static int accountCounter = 1001;
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Bank Management System ===");
        while (true) {
            printMenu();
            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1" -> createAccount();
                    case "2" -> deposit();
                    case "3" -> withdraw();
                    case "4" -> transfer();
                    case "5" -> checkBalance();
                    case "6" -> viewTransactions();
                    case "7" -> listAccounts();
                    case "8" -> { System.out.println("Goodbye!"); return; }
                    default -> System.out.println("Invalid choice");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n1. Create Account");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Transfer");
        System.out.println("5. Check Balance");
        System.out.println("6. Transaction History");
        System.out.println("7. List All Accounts");
        System.out.println("8. Exit");
        System.out.print("Choose: ");
    }

    private static void createAccount() {
        System.out.print("Holder name: ");
        String name = scanner.nextLine();
        System.out.print("Account type (SAVINGS/CURRENT): ");
        String type = scanner.nextLine().toUpperCase();
        System.out.print("Initial deposit: ");
        double deposit = Double.parseDouble(scanner.nextLine());
        String accNum = "ACC" + (accountCounter++);
        Account acc = new Account(accNum, name, type, deposit);
        accounts.put(accNum, acc);
        System.out.println("Account created: " + accNum);
    }

    private static void deposit() {
        Account acc = findAccount();
        if (acc == null) return;
        System.out.print("Amount: ");
        acc.deposit(Double.parseDouble(scanner.nextLine()));
        System.out.println("Deposited. New balance: " + acc.getBalance());
    }

    private static void withdraw() {
        Account acc = findAccount();
        if (acc == null) return;
        System.out.print("Amount: ");
        acc.withdraw(Double.parseDouble(scanner.nextLine()));
        System.out.println("Withdrawn. New balance: " + acc.getBalance());
    }

    private static void transfer() {
        System.out.print("From account: ");
        Account from = accounts.get(scanner.nextLine());
        System.out.print("To account: ");
        Account to = accounts.get(scanner.nextLine());
        if (from == null || to == null) {
            System.out.println("Account not found");
            return;
        }
        System.out.print("Amount: ");
        from.transfer(to, Double.parseDouble(scanner.nextLine()));
        System.out.println("Transfer complete");
    }

    private static void checkBalance() {
        Account acc = findAccount();
        if (acc != null) System.out.println(acc);
    }

    private static void viewTransactions() {
        Account acc = findAccount();
        if (acc == null) return;
        System.out.println("\n--- Transactions for " + acc.getAccountNumber() + " ---");
        acc.getTransactions().forEach(System.out::println);
    }

    private static void listAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts yet");
            return;
        }
        accounts.values().forEach(System.out::println);
    }

    private static Account findAccount() {
        System.out.print("Account number: ");
        Account acc = accounts.get(scanner.nextLine());
        if (acc == null) System.out.println("Account not found");
        return acc;
    }
}
