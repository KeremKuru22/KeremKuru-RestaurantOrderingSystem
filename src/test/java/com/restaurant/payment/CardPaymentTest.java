
package com.restaurant.payment;

import com.restaurant.exception.InvalidPaymentException;
import com.restaurant.exception.InsufficientPaymentException;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class CardPaymentTest {

    private static final String TEST_CARD =
            "1234567890123456";

    @Test
    void shouldAcceptExactCardPayment() {
        CardPayment strategy = new CardPayment(
                TEST_CARD,
                new BigDecimal("150.00"));

        Payment payment =
                strategy.pay(new BigDecimal("150.00"));

        assertEquals("CARD", payment.getMethod());
        assertEquals(new BigDecimal("150.00"),
                payment.getPaidAmount());
        assertEquals(new BigDecimal("0.00"),
                payment.getChange());
    }

    @Test
    void shouldRejectInsufficientCardPayment() {
        CardPayment strategy =
                new CardPayment(TEST_CARD, BigDecimal.TEN);

        assertThrows(InsufficientPaymentException.class, () ->
                strategy.pay(new BigDecimal("20")));
    }

    @Test
    void shouldRejectExcessiveCardPayment() {
        CardPayment strategy =
                new CardPayment(TEST_CARD, BigDecimal.TEN);

        assertThrows(InvalidPaymentException.class, () ->
                strategy.pay(BigDecimal.ONE));
    }

    @Test
    void shouldRejectNullCardNumber() {
        assertThrows(InvalidPaymentException.class, () ->
                new CardPayment(null, BigDecimal.TEN));
    }

    @Test
    void shouldRejectShortCardNumber() {
        assertThrows(InvalidPaymentException.class, () ->
                new CardPayment("1234", BigDecimal.TEN));
    }

    @Test
    void shouldRejectNonNumericCardNumber() {
        assertThrows(InvalidPaymentException.class, () ->
                new CardPayment("ABCD567890123456",
                        BigDecimal.TEN));
    }

    @Test
    void shouldRejectNullPaymentAmount() {
        assertThrows(InvalidPaymentException.class, () ->
                new CardPayment(TEST_CARD, null));
    }

    @Test
    void shouldRejectZeroPaymentAmount() {
        assertThrows(InvalidPaymentException.class, () ->
                new CardPayment(TEST_CARD, BigDecimal.ZERO));
    }

    @Test
    void shouldRejectNegativePaymentAmount() {
        assertThrows(InvalidPaymentException.class, () ->
                new CardPayment(TEST_CARD,
                        new BigDecimal("-50")));
    }

    @Test
    void shouldRejectNullOrderTotal() {
        CardPayment strategy =
                new CardPayment(TEST_CARD, BigDecimal.TEN);

        assertThrows(InvalidPaymentException.class, () ->
                strategy.pay(null));
    }

    @Test
    void shouldRejectZeroOrderTotal() {
        CardPayment strategy =
                new CardPayment(TEST_CARD, BigDecimal.TEN);

        assertThrows(InvalidPaymentException.class, () ->
                strategy.pay(BigDecimal.ZERO));
    }

    @Test
    void shouldRejectNegativeOrderTotal() {
        CardPayment strategy =
                new CardPayment(TEST_CARD, BigDecimal.TEN);

        assertThrows(InvalidPaymentException.class, () ->
                strategy.pay(new BigDecimal("-10")));
    }
}
