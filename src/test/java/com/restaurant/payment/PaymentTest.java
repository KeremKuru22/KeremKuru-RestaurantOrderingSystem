
package com.restaurant.payment;

import com.restaurant.exception.InvalidPaymentException;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class PaymentTest {

    @Test
    void shouldCreateValidPayment() {
        Payment payment = new Payment(
                "CASH",
                new BigDecimal("150.00"),
                new BigDecimal("200.00"));

        assertEquals("CASH", payment.getMethod());
        assertEquals(new BigDecimal("150.00"),
                payment.getOrderTotal());
        assertEquals(new BigDecimal("200.00"),
                payment.getPaidAmount());
        assertEquals(new BigDecimal("50.00"),
                payment.getChange());
    }

    @Test
    void shouldRejectEmptyPaymentMethod() {
        assertThrows(InvalidPaymentException.class, () ->
                new Payment("", BigDecimal.TEN, BigDecimal.TEN));
    }

    @Test
    void shouldRejectNullPaymentMethod() {
        assertThrows(InvalidPaymentException.class, () ->
                new Payment(null, BigDecimal.TEN, BigDecimal.TEN));
    }

    @Test
    void shouldRejectZeroOrderTotal() {
        assertThrows(InvalidPaymentException.class, () ->
                new Payment("CASH", BigDecimal.ZERO, BigDecimal.TEN));
    }

    @Test
    void shouldRejectNegativeOrderTotal() {
        assertThrows(InvalidPaymentException.class, () ->
                new Payment("CASH",
                        new BigDecimal("-10"),
                        BigDecimal.TEN));
    }

    @Test
    void shouldRejectNullOrderTotal() {
        assertThrows(InvalidPaymentException.class, () ->
                new Payment("CASH", null, BigDecimal.TEN));
    }

    @Test
    void shouldRejectNullPaidAmount() {
        assertThrows(InvalidPaymentException.class, () ->
                new Payment("CASH", BigDecimal.TEN, null));
    }

    @Test
    void shouldRejectInsufficientPaidAmount() {
        assertThrows(InvalidPaymentException.class, () ->
                new Payment("CASH", BigDecimal.TEN, BigDecimal.ONE));
    }
}
