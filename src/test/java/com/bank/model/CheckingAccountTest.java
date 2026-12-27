package com.bank.model;

import com.bank.exception.InsufficientFundsException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class CheckingAccountTest {

    private CheckingAccount account;

    @BeforeEach
    void setUp() {
        account = new CheckingAccount("RO02", "Maria", new BigDecimal("100.00"), new BigDecimal("200.00"));
    }

    @Test
    void withdrawWithinOverdraft_ShouldAllowNegativeBalance() {
        account.withdraw(new BigDecimal("250.00"));

        assertEquals(0, new BigDecimal("-150.00").compareTo(account.getBalance()));
        assertEquals(1, account.getTransactions().size());
        assertEquals(TransactionType.WITHDRAW, account.getTransactions().get(0).getType());
    }

    @Test
    void withdrawExactMaxAvailable_ShouldReachOverdraftLimit() {
        account.withdraw(new BigDecimal("300.00"));

        assertEquals(0, new BigDecimal("-200.00").compareTo(account.getBalance()));
    }

    @Test
    void withdrawBeyondOverdraft_ShouldThrowExceptionAndKeepBalance() {
        assertThrows(InsufficientFundsException.class, () -> account.withdraw(new BigDecimal("301.00")));
        assertEquals(0, new BigDecimal("100.00").compareTo(account.getBalance()));
        assertTrue(account.getTransactions().isEmpty());
    }

    @Test
    void withdrawZeroOrNegative_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> account.withdraw(BigDecimal.ZERO));
        assertThrows(IllegalArgumentException.class, () -> account.withdraw(new BigDecimal("-10.00")));
    }
}