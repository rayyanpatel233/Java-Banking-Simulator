# Java Banking Simulator

A console-based banking simulator developed in Java using object-oriented programming principles.

## Features

- **Account Management:** Open and close savings and chequing accounts.
- **Deposits and Withdrawals:** Deposit and withdraw money with account-specific validation.
- **Money Transfers:** Transfer funds between accounts.
- **Transaction History:** View account statements and transaction records.
- **Account Sorting:** Sort accounts by balance from highest to lowest.
- **Monthly Processing:** Automatically apply account-specific fees and savings interest.

## Account Types

### Savings Account
- Earns 1% interest during monthly processing.
- Allows up to 5 withdrawals per month.
- Applies a $5 fee when the monthly withdrawal limit is exceeded.

### Chequing Account
- Has a minimum balance requirement of $3,000.
- Applies a $5 fee when the balance falls below the minimum.
- Supports overdrafts up to $300.
- Applies a $5 fee when an overdraft remains unpaid during monthly processing.

## Technologies and Concepts

- Java
- Object-Oriented Programming
- Inheritance and Encapsulation
- Method Overriding
- ArrayList Collections
- Comparable Interface
- File-free console-based interaction

## How to Run

1. Install Java JDK.
2. Clone or download this repository.
3. Open a terminal in the project folder.
4. Compile the Java files:

```bash
javac *.java
```

5. Run the program:

```bash
java ProjectOneTester
```

## Project Structure

```text
Java-Banking-Simulator/
├── Account.java
├── Bank.java
├── ChequingAccount.java
├── SavingAccount.java
├── Transaction.java
├── ProjectOneTester.java
└── README.md
```
