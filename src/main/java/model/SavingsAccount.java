package com.bank.model;

import com.bank.exception.InsufficientFundsException;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class SavingsAccount extends Account{
    private BigDecimal interestRate;

    public SavingsAccount(String accountNumber, String ownerName, BigDecimal initialBalance, BigDecimal interestRate){
        super(accountNumber, ownerName, initialBalance);
        this.interestRate = interestRate;
    }

    @Override
    public void withdraw(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Suma trebuie să fie pozitivă.");
        }
        if (this.balance.compareTo(amount) < 0) {
            throw new InsufficientFundsException("Fonduri insuficiente in contul de economii.");
        }
        this.balance = this.balance.subtract(amount);
        addTransaction(TransactionType.WITHDRAW, amount);
    }

    public void applyInterest(){
        if(this.balance.compareTo(BigDecimal.ZERO) <= 0 || this.interestRate.compareTo(BigDecimal.ZERO) <= 0){
            return;
        }
        BigDecimal interest = this.balance.multiply(this.interestRate).setScale(2, RoundingMode.HALF_UP);
        if(interest.compareTo(BigDecimal.ZERO) > 0){
            this.balance = this.balance.add(interest);
            addTransaction(TransactionType.INTEREST, interest);
        }
    }

    public BigDecimal getInterestRate(){
        return interestRate;
    }

}