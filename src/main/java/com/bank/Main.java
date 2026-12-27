package com.bank;

import com.bank.exception.InsufficientFundsException;
import com.bank.model.Account;
import com.bank.model.CheckingAccount;
import com.bank.model.SavingsAccount;
import com.bank.model.Transaction;
import com.bank.service.Bank;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static Bank bank = new Bank();
    private static Scanner scanner = new Scanner(System.in);

    private static void showMenu() {
        System.out.println("\nMeniu:\n"
                + "1. Creare cont\n"
                + "2. Depozitare sold\n"
                + "3. Retragere numerar\n"
                + "4. Transfer\n"
                + "5. Istoric tranzactii\n"
                + "0. Iesire");
    }

    private static String readText(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static BigDecimal readAmount(String prompt) {
        System.out.print(prompt);
        return new BigDecimal(scanner.nextLine().trim());
    }

    private static void handleCreateAccount() {
        System.out.println("Tipul contului:\n1. SavingsAccount\n2. CheckingAccount");
        String tip = readText("Alegerea ta (1 sau 2): ");
        if (!tip.equals("1") && !tip.equals("2")) {
            throw new IllegalArgumentException("Tip de cont invalid.");
        }

        String numarCont = readText("Numarul de cont: ");
        String numeTitular = readText("Numele titularului: ");
        BigDecimal sold = readAmount("Sold initial: ");

        Account account;
        if (tip.equals("1")) {
            System.out.println("Scrieti 0.05 pentru 5%");
            BigDecimal interestRate = readAmount("Dati rata de dobanda: ");
            account = new SavingsAccount(numarCont, numeTitular, sold, interestRate);
        } else {
            BigDecimal overdraftLimit = readAmount("Dati overdraftLimit-ul: ");
            account = new CheckingAccount(numarCont, numeTitular, sold, overdraftLimit);
        }

        bank.addAccount(account);
        System.out.println("Contul " + numarCont + " a fost creat cu succes.");
    }

    private static void handleDeposit() {
        String numarCont = readText("Numarul contului: ");
        BigDecimal suma = readAmount("Suma de depus: ");

        Account account = bank.findAccount(numarCont);
        account.deposit(suma);
        System.out.println("Depunere reusita. Sold curent: " + account.getBalance());
    }

    private static void handleWithdraw() {
        String numarCont = readText("Numarul contului: ");
        BigDecimal suma = readAmount("Suma de retras: ");

        Account account = bank.findAccount(numarCont);
        account.withdraw(suma);
        System.out.println("Retragere reusita. Sold curent: " + account.getBalance());
    }

    private static void handleTransfer() {
        String fromAccount = readText("Numarul contului sursa: ");
        String toAccount = readText("Numarul contului destinatie: ");
        BigDecimal suma = readAmount("Suma de transferat: ");

        bank.transfer(fromAccount, toAccount, suma);
        System.out.println("Transfer efectuat cu succes.");
    }

    private static void handleShowHistory() {
        String numarCont = readText("Numarul contului: ");
        Account account = bank.findAccount(numarCont);
        List<Transaction> transactions = account.getTransactions();

        System.out.println("Sold curent: " + account.getBalance());
        if (transactions.isEmpty()) {
            System.out.println("Nu exista tranzactii pentru acest cont.");
            return;
        }

        System.out.println("Istoric tranzactii pentru " + numarCont + ":");
        for (Transaction transaction : transactions) {
            System.out.println(transaction);
        }
    }

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            showMenu();
            String choice = readText("Alege o optiune: ");

            try {
                switch (choice) {
                    case "1" -> handleCreateAccount();
                    case "2" -> handleDeposit();
                    case "3" -> handleWithdraw();
                    case "4" -> handleTransfer();
                    case "5" -> handleShowHistory();
                    case "0" -> {
                        running = false;
                        System.out.println("La revedere!");
                    }
                    default -> System.out.println("Optiune invalida.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Format numeric invalid (foloseste punct pentru zecimale).");
            } catch (IllegalArgumentException | InsufficientFundsException e) {
                System.out.println("Eroare: " + e.getMessage());
            }
        }
        scanner.close();
    }
}