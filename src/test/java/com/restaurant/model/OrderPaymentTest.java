
package com.restaurant.model;

import com.restaurant.exception.*;
import com.restaurant.payment.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class OrderPaymentTest {

    private Order order;
    private Food food;

    @BeforeEach
    void setUp() {
        Customer customer =
                new Customer("C01", "Kerem");

        order = new Order("O01", customer);

        food = new Food(
                "F01", "Hamburger",
                new BigDecimal("150.00"));
    }

    @Test
    void shouldStartWithActiveStatus() {
        assertEquals(OrderStatus.ACTIVE, order.getStatus());
        assertFalse(order.isPaid());
    }

    @Test
    void shouldPayOrderWithCash() {
        order.addItem(food);

        Payment payment = order.pay(
                new CashPayment(new BigDecimal("200.00")));

        assertEquals(OrderStatus.PAID, order.getStatus());
        assertTrue(order.isPaid());
        assertEquals("CASH", payment.getMethod());
        assertEquals(new BigDecimal("50.00"),
                payment.getChange());
    }

    @Test
    void shouldPayOrderWithCard() {
        order.addItem(food);

        Payment payment = order.pay(
                new CardPayment(
                        "1234567890123456",
                        new BigDecimal("150.00")));

        assertTrue(order.isPaid());
        assertEquals("CARD", payment.getMethod());
    }

    @Test
    void shouldRejectEmptyOrderPayment() {
        assertThrows(InvalidOrderStateException.class, () ->
                order.pay(new CashPayment(BigDecimal.TEN)));
    }

    @Test
    void shouldRejectCancelledOrderPayment() {
        order.addItem(food);
        order.cancel();

        assertThrows(InvalidOrderStateException.class, () ->
                order.pay(
                        new CashPayment(new BigDecimal("150"))));
    }

    @Test
    void shouldRejectPayingOrderTwice() {
        order.addItem(food);

        CashPayment strategy =
                new CashPayment(new BigDecimal("150"));

        order.pay(strategy);

        assertThrows(InvalidOrderStateException.class, () ->
                order.pay(strategy));
    }

    @Test
    void shouldRejectAddingItemToPaidOrder() {
        order.addItem(food);
        order.pay(new CashPayment(new BigDecimal("150")));

        assertThrows(InvalidOrderStateException.class, () ->
                order.addItem(food));
    }

    @Test
    void shouldRejectRemovingItemFromPaidOrder() {
        order.addItem(food);
        order.pay(new CashPayment(new BigDecimal("150")));

        assertThrows(InvalidOrderStateException.class, () ->
                order.removeItem(food));
    }

    @Test
    void shouldRejectCancellingPaidOrder() {
        order.addItem(food);
        order.pay(new CashPayment(new BigDecimal("150")));

        assertThrows(InvalidOrderStateException.class, () ->
                order.cancel());
    }

    @Test
    void shouldRejectNullPaymentStrategy() {
        order.addItem(food);

        assertThrows(InvalidPaymentException.class, () ->
                order.pay(null));
    }

    @Test
    void shouldRemainActiveAfterFailedPayment() {
        order.addItem(food);

        assertThrows(InsufficientPaymentException.class, () ->
                order.pay(new CashPayment(BigDecimal.TEN)));

        assertEquals(OrderStatus.ACTIVE, order.getStatus());
        assertFalse(order.isPaid());
    }

    @Test
    void shouldReturnCompletedPayment() {
        order.addItem(food);

        Payment payment = order.pay(
                new CashPayment(new BigDecimal("150")));

        assertSame(payment, order.getPayment());
    }

    @Test
    void shouldRejectGettingPaymentBeforePayment() {
        assertThrows(InvalidOrderStateException.class, () ->
                order.getPayment());
    }

    @Test
    void shouldRejectNullPaymentResult() {
        order.addItem(food);

        PaymentStrategy invalidStrategy = total -> null;

        assertThrows(InvalidPaymentException.class, () ->
                order.pay(invalidStrategy));

        assertEquals(OrderStatus.ACTIVE, order.getStatus());
    }

    @Test
    void shouldRejectIncorrectPaymentResult() {
        order.addItem(food);

        PaymentStrategy invalidStrategy = total ->
                new Payment(
                        "TEST",
                        BigDecimal.TEN,
                        BigDecimal.TEN);

        assertThrows(InvalidPaymentException.class, () ->
                order.pay(invalidStrategy));

        assertEquals(OrderStatus.ACTIVE, order.getStatus());
    }

    @Test
    void shouldHaveCancelledStatusAfterCancellation() {
        order.cancel();

        assertEquals(OrderStatus.CANCELLED, order.getStatus());
        assertFalse(order.isPaid());
    }
}
