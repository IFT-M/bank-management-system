package com.bank.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public abstract class Account{
    private String accountNumber;
    private String ownerName;
    protected BigDecimal balance;
    private List<Transaction> transactions;

    public Account(String accountNumber, String ownerName, BigDecimal initialBalance){
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = initialBalance;
        this.transactions = new ArrayList<>();
    }

    public void deposit(BigDecimal amount){
        if(amount.compareTo(BigDecimal.ZERO) <= 0){
            throw new IllegalArgumentException("Suma trebuie sa fie pozitiva.");
        }
        this.balance = this.balance.add(amount);
        addTransaction(TransactionType.DEPOSIT, amount);
    }

    public abstract void withdraw(BigDecimal amount);

    protected void addTransaction(TransactionType type, BigDecimal amount){
        Transaction transaction = new Transaction(type, amount);
        this.transactions.add(transaction);

    }

    public BigDecimal getBalance(){
        return this.balance;
    }

    public String getAccountNumber(){
        return this.accountNumber;
    }

    public String getOwnerName(){
        return this.ownerName;
    }

    public List<Transaction> getTransactions(){
        return this.transactions;
    }

}