package com.skypay.bank.service;

import com.skypay.bank.bank.util.DateProvider;
import com.skypay.bank.model.Transaction;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Account implements AccountService {

    private final DateProvider dateProvider;
    private final List<Transaction> transactions = new ArrayList<>();
    private int balance = 0;

    public Account(DateProvider dateProvider) {
        this.dateProvider = dateProvider;
    }

    @Override
    public void deposit(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Le montant du dépôt doit être positif"); // Gestion d'exception [cite: 32]
        }
        balance += amount;
        createTransaction(amount);
    }

    @Override
    public void withdraw(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Le montant du retrait doit être positif");
        }
        if (balance < amount) {
            throw new IllegalStateException("Fonds insuffisants");
        }
        balance -= amount;
        createTransaction(-amount);
    }

    private void createTransaction(int amount) {
        Transaction transaction = new Transaction(dateProvider.today(), amount, balance);
        transactions.add(transaction);
    }

    @Override
    public void printStatement() {
        System.out.println("Date || Amount || Balance");


        List<Transaction> printList = new ArrayList<>(transactions);
        Collections.reverse(printList);

        for (Transaction transaction : printList) {
            transaction.print();
        }
    }
}