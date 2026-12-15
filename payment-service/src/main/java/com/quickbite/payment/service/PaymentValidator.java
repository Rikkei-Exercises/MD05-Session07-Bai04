package com.quickbite.payment.service;

import java.math.BigDecimal;
import java.util.Set;

public class PaymentValidator {

    private static final Set<String> SUPPORTED_CURRENCIES = Set.of("VND", "USD");

    public boolean isValidAmount(BigDecimal amount) {
        return amount != null && amount.compareTo(BigDecimal.ZERO) > 0;
    }

    public boolean isSupportedCurrency(String currency) {
        return currency != null && SUPPORTED_CURRENCIES.contains(currency.toUpperCase());
    }
}
