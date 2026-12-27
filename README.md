# Bank Management System

A console-based Bank Management System written in Java with Maven and JUnit 5, designed around clean Object-Oriented Programming (OOP) principles, exact decimal arithmetic for financial values, and unit-tested business logic.

## Features

- **Account Hierarchy (Inheritance & Polymorphism):**
  - `SavingsAccount` — supports interest rate calculation and application (`RoundingMode.HALF_UP`) and prevents withdrawals beyond the current balance.
  - `CheckingAccount` — supports withdrawals up to a configurable overdraft limit.
- **Exact Monetary Calculations:** Uses `BigDecimal` instead of `double`/`float` to avoid floating-point rounding errors.
- **Account Management & Transfers:** Backed by a `HashMap<String, Account>` for fast lookups by account number. Transfers validate positive amounts, prevent self-transfers, and withdraw before depositing so failed transfers never alter balances.
- **Transaction History:** Every deposit, withdrawal, and applied interest entry is stored with its type and `LocalDateTime` timestamp in an `ArrayList<Transaction>`.
- **Validation & Custom Exceptions:** Invalid inputs and insufficient funds throw explicit exceptions (`IllegalArgumentException`, `InsufficientFundsException`) handled cleanly by the console interface.
- **Interactive CLI Menu:** Create accounts, deposit, withdraw, transfer funds, and inspect transaction history directly from the terminal.

## Tech Stack

- **Java** (17+ recommended; match your `pom.xml` configuration)
- **Maven** (build & dependency management)
- **JUnit 5** (unit testing)

## Project Structure

```text
Bank_System/
├── pom.xml
└── src/
    ├── main/java/com/bank/
    │   ├── Main.java
    │   ├── exception/
    │   │   └── InsufficientFundsException.java
    │   ├── model/
    │   │   ├── Account.java
    │   │   ├── CheckingAccount.java
    │   │   ├── SavingsAccount.java
    │   │   ├── Transaction.java
    │   │   └── TransactionType.java
    │   └── service/
    │       └── Bank.java
    └── test/java/com/bank/
        ├── model/
        │   ├── CheckingAccountTest.java
        │   └── SavingsAccountTest.java
        └── service/
            └── BankTest.java
```

## Getting Started

### Run Unit Tests

```bash
mvn test
```

All **19 unit tests** cover deposits, withdrawals, exact boundary checks, overdraft behavior, interest calculation, duplicate accounts, and transfer edge cases.

### Compile and Run the Application

From IntelliJ IDEA, run `com.bank.Main`. Or from the terminal:

```bash
mvn compile
java -cp target/classes com.bank.Main
```

## Possible Improvements

- Expose interest application (`applyInterest()`) directly in the console menu
- Add data persistence (JSON file storage or a relational database with JDBC/PostgreSQL)
- Build a REST API layer using Spring Boot