package com.skypay;
import com.skypay.bank.bank.util.DateProvider;
import com.skypay.bank.service.Account;
import com.skypay.bank.service.AccountService;

import java.time.LocalDate;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        // Mock simple pour simuler les dates spécifiques du test
        DateProvider mockDateProvider = new DateProvider() {
            private int callCount = 0;

            @Override
            public LocalDate today() {
                callCount++;
                // On simule les dates selon l'ordre des appels dans le scénario
                if (callCount == 1) return LocalDate.of(2012, 1, 10); // 1er dépôt
                if (callCount == 2) return LocalDate.of(2012, 1, 13); // 2eme dépôt
                if (callCount == 3) return LocalDate.of(2012, 1, 14); // Retrait
                return LocalDate.now();
            }
        };


        AccountService account = new Account(mockDateProvider);

        // Scénario du PDF [cite: 19-21]
        System.out.println("--- Exécution du Test d'Acceptation ---");
        account.deposit(1000);  // 10-01-2012
        account.deposit(2000);  // 13-01-2012
        account.withdraw(500);  // 14-01-2012

        // Vérification [cite: 22]
        account.printStatement();
    }
}