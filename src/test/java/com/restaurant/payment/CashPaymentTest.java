
package com.restaurant.payment;

import com.restaurant.exception.InvalidPaymentException;
import com.restaurant.exception.InsufficientPaymentException;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class CashPaymentTest {

    @Test
    void shouldAcceptExactCashPayment() {
        CashPayment strategy =
                new CashPayment(new BigDecimal("150.00"));

        Payment payment =
                strategy.pay(new BigDecimal("150.00"));

        assertEquals("CASH", payment.getMethod());
        assertEquals(new BigDecimal("0.00"),
                payment.getChange());
    }

    @Test
    void shouldCalculateCorrectChange() {
        CashPayment strategy =
                new CashPayment(new BigDecimal("200.00"));

        Payment payment =
                strategy.pay(new BigDecimal("150.00"));

        assertEquals(new BigDecimal("50.00"),
                payment.getChange());
    }

    @Test
    void shouldRejectInsufficientCash() {
        CashPayment strategy =
                new CashPayment(new BigDecimal("100.00"));

        assertThrows(InsufficientPaymentException.class, () ->
                strategy.pay(new BigDecimal("150.00")));
    }

    @Test
    void shouldRejectNullCashAmount() {
        assertThrows(InvalidPaymentException.class, () ->
                new CashPayment(null));
    }

    @Test
    void shouldRejectZeroCashAmount() {
        assertThrows(InvalidPaymentException.class, () ->
                new CashPayment(BigDecimal.ZERO));
    }

    @Test
    void shouldRejectNegativeCashAmount() {
        assertThrows(InvalidPaymentException.class, () ->
                new CashPayment(new BigDecimal("-50")));
    }

    @Test
    void shouldRejectNullOrderTotal() {
        CashPayment strategy =
                new CashPayment(BigDecimal.TEN);

        assertThrows(InvalidPaymentException.class, () ->
                strategy.pay(null));
    }

    @Test
    void shouldRejectZeroOrderTotal() {
        CashPayment strategy =
                new CashPayment(BigDecimal.TEN);

        assertThrows(InvalidPaymentException.class, () ->
                strategy.pay(BigDecimal.ZERO));
    }

    @Test
    void shouldRejectNegativeOrderTotal() {
        CashPayment strategy =
                new CashPayment(BigDecimal.TEN);

        assertThrows(InvalidPaymentException.class, () ->
                strategy.pay(new BigDecimal("-10")));
    }
}
