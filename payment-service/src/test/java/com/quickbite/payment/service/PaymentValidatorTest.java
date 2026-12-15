package com.quickbite.payment.service;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PaymentValidatorTest {

    private final PaymentValidator validator = new PaymentValidator();

    @Test
    void shouldAcceptPositiveAmount() {
        assertTrue(validator.isValidAmount(new BigDecimal("50000")));
    }

    @Test
    void shouldRejectZeroOrNegativeAmount() {
        assertFalse(validator.isValidAmount(BigDecimal.ZERO));
        assertFalse(validator.isValidAmount(new BigDecimal("-100")));
        assertFalse(validator.isValidAmount(null));
    }

    @Test
    void shouldAcceptSupportedCurrencies() {
        assertTrue(validator.isSupportedCurrency("VND"));
        assertTrue(validator.isSupportedCurrency("usd"));
        assertFalse(validator.isSupportedCurrency("EUR"));
    }
}
