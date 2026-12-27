package com.bank.model;

import com.bank.exception.InsufficientFundsException;
import java.math.BigDecimal;

public class CheckingAccount extends Account {

    private BigDecimal overdraftLimit;

    public CheckingAccount(String accountNumber, String ownerName, BigDecimal initialBalance, BigDecimal overdraftLimit) {
        super(accountNumber, ownerName, initialBalance);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void withdraw(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Suma trebuie să fie pozitivă.");
        }

        BigDecimal maxAvailable = this.balance.add(this.overdraftLimit);
        if (amount.compareTo(maxAvailable) > 0) {
            throw new InsufficientFundsException("Fonduri insuficiente (inclusiv overdraft).");
        }

        this.balance = this.balance.subtract(amount);
        addTransaction(TransactionType.WITHDRAW, amount);
    }

    public BigDecimal getOverdraftLimit() {
        return this.overdraftLimit;
    }
}