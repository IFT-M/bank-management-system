package com.bank.service;

import com.bank.exception.InsufficientFundsException;
import com.bank.model.CheckingAccount;
import com.bank.model.SavingsAccount;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class BankTest {

    private Bank bank;
    private SavingsAccount savings;
    private CheckingAccount checking;

    @BeforeEach
    void setUp() {
        bank = new Bank();
        savings = new SavingsAccount("RO01", "Alex", new BigDecimal("500.00"), new BigDecimal("0.05"));
        checking = new CheckingAccount("RO02", "Maria", new BigDecimal("100.00"), new BigDecimal("200.00"));
        bank.addAccount(savings);
        bank.addAccount(checking);
    }

    @Test
    void addDuplicateAccount_ShouldThrowException() {
        SavingsAccount duplicate = new SavingsAccount("RO01", "Alt Nume", new BigDecimal("50.00"), new BigDecimal("0.03"));

        assertThrows(IllegalArgumentException.class, () -> bank.addAccount(duplicate));
    }

    @Test
    void findNonExistentAccount_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> bank.findAccount("RO99"));
    }

    @Test
    void transferValidAmount_ShouldMoveMoneyBetweenAccounts() {
        bank.transfer("RO01", "RO02", new BigDecimal("200.00"));

        assertEquals(0, new BigDecimal("300.00").compareTo(savings.getBalance()));
        assertEquals(0, new BigDecimal("300.00").compareTo(checking.getBalance()));
    }

    @Test
    void transferInsufficientFunds_ShouldNotChangeAnyBalance() {
        assertThrows(InsufficientFundsException.class, () -> bank.transfer("RO01", "RO02", new BigDecimal("600.00")));
        assertEquals(0, new BigDecimal("500.00").compareTo(savings.getBalance()));
        assertEquals(0, new BigDecimal("100.00").compareTo(checking.getBalance()));
    }

    @Test
    void transferToSameAccount_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> bank.transfer("RO01", "RO01", new BigDecimal("50.00")));
    }

    @Test
    void transferNegativeOrZero_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> bank.transfer("RO01", "RO02", BigDecimal.ZERO));
        assertThrows(IllegalArgumentException.class, () -> bank.transfer("RO01", "RO02", new BigDecimal("-20.00")));
    }

    @Test
    void transferFromCheckingUsingOverdraft_ShouldSucceed() {
        bank.transfer("RO02", "RO01", new BigDecimal("250.00"));

        assertEquals(0, new BigDecimal("-150.00").compareTo(checking.getBalance()));
        assertEquals(0, new BigDecimal("750.00").compareTo(savings.getBalance()));
    }
}