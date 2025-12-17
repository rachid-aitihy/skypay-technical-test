package com.skypay.bank.bank.util;

import java.time.LocalDate;

class SystemDateProvider implements DateProvider {
    @Override
    public LocalDate today() {
        return LocalDate.now();
    }
}