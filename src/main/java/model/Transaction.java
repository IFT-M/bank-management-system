package com.bank.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Transaction{

    private TransactionType type;
    private BigDecimal amount;
    private LocalDateTime timestamp;

    public Transaction(TransactionType type, BigDecimal amount){
        this.type = type;
        this.amount = amount;
        this.timestamp = LocalDateTime.now();

    }

    public TransactionType getType(){
        return this.type;
    }

    public BigDecimal getAmount(){
        return this.amount;
    }

    public LocalDateTime getTimestamp(){
        return this.timestamp;
    }

    @Override
    public String toString(){
        return "[" + timestamp + "]" + type + ": " + amount;
    }


}