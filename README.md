# Bank Management CLI (Java)

A console-based bank management system demonstrating OOP concepts.

## Features
- Create accounts (Savings/Current)
- Deposit, withdraw, transfer between accounts
- Full transaction history with timestamps
- Balance inquiry
- Input validation (positive amounts, sufficient balance)

## Concepts Used
- Encapsulation, composition
- Exception handling (`IllegalArgumentException`, `IllegalStateException`)
- Java Time API
- Collections (HashMap, ArrayList)

## Run
```bash
javac src/main/java/com/ritesh/bank/*.java -d out
java -cp out com.ritesh.bank.BankCLI
```
