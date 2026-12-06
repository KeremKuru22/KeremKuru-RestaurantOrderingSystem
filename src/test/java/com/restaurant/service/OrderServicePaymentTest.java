
package com.restaurant.service;

import com.restaurant.model.*;
import com.restaurant.payment.*;
import com.restaurant.exception.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class OrderServicePaymentTest {

    private OrderService service;
    private Customer customer;

    @BeforeEach
    void setUp() {
        Menu menu = new Menu();

        menu.addItem(new Food(
                "F01",
                "Hamburger",
                new BigDecimal("150.00")));

        service = new OrderService(menu);
        customer = new Customer("C01", "Kerem");
    }

    @Test
    void shouldPayOrderWithCashThroughService() {
        Order order = service.createOrder("O01", customer);
        service.addItemToOrder("O01", "F01");

        Payment payment = service.payOrder(
                "O01",
                new CashPayment(new BigDecimal("200.00")));

        assertTrue(order.isPaid());
        assertEquals(new BigDecimal("50.00"),
                payment.getChange());
    }

    @Test
    void shouldPayOrderWithCardThroughService() {
        Order order = service.createOrder("O01", customer);
        service.addItemToOrder("O01", "F01");

        Payment payment = service.payOrder(
                "O01",
                new CardPayment(
                        "1234567890123456",
                        new BigDecimal("150.00")));

        assertTrue(order.isPaid());
        assertEquals("CARD", payment.getMethod());
    }

    @Test
    void shouldRejectPaymentForMissingOrder() {
        assertThrows(OrderNotFoundException.class, () ->
                service.payOrder(
                        "O99",
                        new CashPayment(BigDecimal.TEN)));
    }

    @Test
    void shouldRejectPaymentForCancelledOrder() {
        service.createOrder("O01", customer);
        service.addItemToOrder("O01", "F01");
        service.cancelOrder("O01");

        assertThrows(InvalidOrderStateException.class, () ->
                service.payOrder(
                        "O01",
                        new CashPayment(new BigDecimal("150"))));
    }

    @Test
    void shouldRejectInsufficientPaymentThroughService() {
        Order order = service.createOrder("O01", customer);
        service.addItemToOrder("O01", "F01");

        assertThrows(InsufficientPaymentException.class, () ->
                service.payOrder(
                        "O01",
                        new CashPayment(BigDecimal.TEN)));

        assertEquals(OrderStatus.ACTIVE, order.getStatus());
    }

    @Test
    void shouldRejectNullPaymentStrategyThroughService() {
        service.createOrder("O01", customer);
        service.addItemToOrder("O01", "F01");

        assertThrows(InvalidPaymentException.class, () ->
                service.payOrder("O01", null));
    }

    @Test
    void shouldRejectPaymentForInvalidOrderId() {
        assertThrows(InvalidOrderException.class, () ->
                service.payOrder(
                        "",
                        new CashPayment(BigDecimal.TEN)));
    }
}
