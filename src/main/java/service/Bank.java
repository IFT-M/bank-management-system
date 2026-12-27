package com.bank.service;


import com.bank.model.Account;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

public class Bank{

    private Map<String, Account> accounts;

    public Bank(){
        super();
        this.accounts = new HashMap<>();
    }

    public void addAccount(Account account){
        if(accounts.containsKey(account.getAccountNumber())){
            throw new IllegalArgumentException("Acest cont deja exista!\n");
        }
        accounts.put(account.getAccountNumber(), account);
    }

    public Account findAccount(String accountNumber){
        Account account = accounts.get(accountNumber);
        if(account == null){
            throw new IllegalArgumentException("Contul nu exista!\n");
        }
        return account;
    }

    public void transfer(String fromAccountNumber, String toAccountNumber, BigDecimal amount){
        if(amount.compareTo(BigDecimal.ZERO) <= 0){
            throw new IllegalArgumentException("Suma nu este potrivita!(<=0)");
        }
        if(fromAccountNumber.equals(toAccountNumber)){
            throw new IllegalArgumentException("Conturile sunt identice!\n");
        }
        Account fromAccount = findAccount(fromAccountNumber);
        Account toAccount = findAccount(toAccountNumber);
        fromAccount.withdraw(amount);
        toAccount.deposit(amount);
    }

}