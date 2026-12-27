package com.bank.model;

import com.bank.exception.InsufficientFundsException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class SavingsAccountTest {

    private SavingsAccount account;

    @BeforeEach
    void setUp() {
        account = new SavingsAccount("RO01", "Alex", new BigDecimal("1000.00"), new BigDecimal("0.05"));
    }

    @Test
    void depositValidAmount_ShouldIncreaseBalanceAndRecordTransaction() {
        account.deposit(new BigDecimal("200.00"));

        assertEquals(0, new BigDecimal("1200.00").compareTo(account.getBalance()));
        assertEquals(1, account.getTransactions().size());
        assertEquals(TransactionType.DEPOSIT, account.getTransactions().get(0).getType());
        assertEquals(0, new BigDecimal("200.00").compareTo(account.getTransactions().get(0).getAmount()));
    }

    @Test
    void depositNegativeAmount_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> account.deposit(new BigDecimal("-50.00")));
        assertEquals(0, new BigDecimal("1000.00").compareTo(account.getBalance()));
        assertTrue(account.getTransactions().isEmpty());
    }

    @Test
    void withdrawValidAmount_ShouldDecreaseBalance() {
        account.withdraw(new BigDecimal("300.00"));

        assertEquals(0, new BigDecimal("700.00").compareTo(account.getBalance()));
        assertEquals(1, account.getTransactions().size());
        assertEquals(TransactionType.WITHDRAW, account.getTransactions().get(0).getType());
    }

    @Test
    void withdrawExactBalance_ShouldLeaveZero() {
        account.withdraw(new BigDecimal("1000.00"));

        assertEquals(0, BigDecimal.ZERO.compareTo(account.getBalance()));
    }

    @Test
    void withdrawMoreThanBalance_ShouldThrowExceptionAndKeepBalance() {
        assertThrows(InsufficientFundsException.class, () -> account.withdraw(new BigDecimal("1500.00")));
        assertEquals(0, new BigDecimal("1000.00").compareTo(account.getBalance()));
        assertTrue(account.getTransactions().isEmpty());
    }

    @Test
    void withdrawNegativeAmount_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> account.withdraw(new BigDecimal("-50.00")));
    }

    @Test
    void applyInterest_ShouldAddFivePercentAndRecordTransaction() {
        account.applyInterest();

        assertEquals(0, new BigDecimal("1050.00").compareTo(account.getBalance()));
        assertEquals(1, account.getTransactions().size());
        assertEquals(TransactionType.INTEREST, account.getTransactions().get(0).getType());
        assertEquals(0, new BigDecimal("50.00").compareTo(account.getTransactions().get(0).getAmount()));
    }

    @Test
    void applyInterestOnZeroBalance_ShouldNotAddTransaction() {
        SavingsAccount zeroAccount = new SavingsAccount("RO03", "Dan", BigDecimal.ZERO, new BigDecimal("0.05"));
        zeroAccount.applyInterest();

        assertEquals(0, BigDecimal.ZERO.compareTo(zeroAccount.getBalance()));
        assertTrue(zeroAccount.getTransactions().isEmpty());
    }
}