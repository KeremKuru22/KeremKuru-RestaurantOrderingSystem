
package com.restaurant.integration;

import com.restaurant.model.*;
import com.restaurant.payment.*;
import com.restaurant.service.OrderService;
import com.restaurant.exception.InvalidOrderStateException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class EdgeCaseTest {

    private Menu menu;
    private OrderService service;
    private Customer customer;
    private Order order;

    @BeforeEach
    void setUp() {
        menu = new Menu();

        menu.addItem(new Food(
                "F01",
                "Hamburger",
                new BigDecimal("150.00")));

        service = new OrderService(menu);
        customer = new Customer("C01", "Kerem");
        order = service.createOrder("O01", customer);
    }

    @Test
    void shouldAllowMultipleQuantitiesOfSameItem() {
        service.addItemToOrder("O01", "F01");
        service.addItemToOrder("O01", "F01");

        assertEquals(2, order.getItems().size());

        assertEquals(new BigDecimal("300.00"),
                service.getOrderTotal("O01"));
    }

    @Test
    void shouldRemoveOnlyOneOccurrenceOfItem() {
        service.addItemToOrder("O01", "F01");
        service.addItemToOrder("O01", "F01");

        service.removeItemFromOrder("O01", "F01");

        assertEquals(1, order.getItems().size());

        assertEquals(new BigDecimal("150.00"),
                service.getOrderTotal("O01"));
    }

    @Test
    void shouldRejectAddingItemToPaidOrder() {
        service.addItemToOrder("O01", "F01");

        service.payOrder("O01",
                new CashPayment(new BigDecimal("150")));

        assertThrows(InvalidOrderStateException.class, () ->
                service.addItemToOrder("O01", "F01"));
    }

    @Test
    void shouldRejectRemovingItemFromPaidOrder() {
        service.addItemToOrder("O01", "F01");

        service.payOrder("O01",
                new CashPayment(new BigDecimal("150")));

        assertThrows(InvalidOrderStateException.class, () ->
                service.removeItemFromOrder("O01", "F01"));
    }

    @Test
    void shouldRejectAddingItemToCancelledOrder() {
        service.cancelOrder("O01");

        assertThrows(InvalidOrderStateException.class, () ->
                service.addItemToOrder("O01", "F01"));
    }

    @Test
    void shouldRejectRemovingItemFromCancelledOrder() {
        service.addItemToOrder("O01", "F01");
        service.cancelOrder("O01");

        assertThrows(InvalidOrderStateException.class, () ->
                service.removeItemFromOrder("O01", "F01"));
    }

    @Test
    void shouldSupportNewPaymentStrategy() {
        service.addItemToOrder("O01", "F01");

        PaymentStrategy digitalPayment = total ->
                new Payment("DIGITAL", total, total);

        Payment payment = service.payOrder(
                "O01", digitalPayment);

        assertEquals("DIGITAL", payment.getMethod());
        assertEquals(OrderStatus.PAID, order.getStatus());
    }

    @Test
    void shouldKeepCustomerOrdersIndependent() {
        Order secondOrder =
                service.createOrder("O02", customer);

        service.addItemToOrder("O01", "F01");

        assertTrue(secondOrder.getItems().isEmpty());
        assertEquals(BigDecimal.ZERO,
                secondOrder.getTotal());
    }
}
