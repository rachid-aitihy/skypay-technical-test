package com.skypay.bank.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Transaction {
    private final LocalDate date;
    private final int amount;
    private final int currentBalance;

    public Transaction(LocalDate date, int amount, int currentBalance) {
        this.date = date;
        this.amount = amount;
        this.currentBalance = currentBalance;
    }

    public void print() {

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        System.out.println(date.format(formatter) + " || " + amount + " || " + currentBalance);
    }
}