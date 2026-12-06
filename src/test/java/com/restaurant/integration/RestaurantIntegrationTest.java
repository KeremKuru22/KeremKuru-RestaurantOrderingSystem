
package com.restaurant.integration;

import com.restaurant.model.*;
import com.restaurant.factory.MenuItemFactory;
import com.restaurant.service.OrderService;
import com.restaurant.payment.*;
import com.restaurant.exception.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class RestaurantIntegrationTest {

    private Menu menu;
    private OrderService service;
    private Customer customer;

    @BeforeEach
    void setUp() {

        menu = new Menu();

        menu.addItem(MenuItemFactory.createItem(
                MenuItemType.FOOD,
                "F01",
                "Hamburger",
                new BigDecimal("150.00")));

        menu.addItem(MenuItemFactory.createItem(
                MenuItemType.DRINK,
                "D01",
                "Cola",
                new BigDecimal("50.00")));

        menu.addItem(MenuItemFactory.createItem(
                MenuItemType.DESSERT,
                "DS01",
                "Cheesecake",
                new BigDecimal("100.00")));

        service = new OrderService(menu);
        customer = new Customer("C01", "Kerem");
    }

    @Test
    void shouldCompleteRestaurantOrderWithCash() {

        Order order = service.createOrder("O01", customer);

        service.addItemToOrder("O01", "F01");
        service.addItemToOrder("O01", "D01");
        service.addItemToOrder("O01", "DS01");

        assertEquals(new BigDecimal("300.00"),
                service.getOrderTotal("O01"));

        Payment payment = service.payOrder(
                "O01",
                new CashPayment(new BigDecimal("350.00")));

        assertEquals(OrderStatus.PAID, order.getStatus());
        assertEquals(new BigDecimal("50.00"),
                payment.getChange());
    }

    @Test
    void shouldCompleteRestaurantOrderWithCard() {

        Order order = service.createOrder("O02", customer);

        service.addItemToOrder("O02", "F01");
        service.addItemToOrder("O02", "D01");

        Payment payment = service.payOrder(
                "O02",
                new CardPayment(
                        "1234567890123456",
                        new BigDecimal("200.00")));

        assertEquals(OrderStatus.PAID, order.getStatus());
        assertEquals("CARD", payment.getMethod());
        assertEquals(new BigDecimal("0.00"),
                payment.getChange());
    }

    @Test
    void shouldUpdateTotalAfterRemovingItem() {

        service.createOrder("O03", customer);

        service.addItemToOrder("O03", "F01");
        service.addItemToOrder("O03", "D01");

        service.removeItemFromOrder("O03", "D01");

        assertEquals(new BigDecimal("150.00"),
                service.getOrderTotal("O03"));
    }

    @Test
    void shouldPreventPaymentAfterCancellation() {

        service.createOrder("O04", customer);
        service.addItemToOrder("O04", "F01");
        service.cancelOrder("O04");

        assertThrows(InvalidOrderStateException.class, () ->
                service.payOrder(
                        "O04",
                        new CashPayment(new BigDecimal("150"))));
    }

    @Test
    void shouldAllowRetryAfterFailedPayment() {

        Order order = service.createOrder("O05", customer);
        service.addItemToOrder("O05", "F01");

        assertThrows(InsufficientPaymentException.class, () ->
                service.payOrder(
                        "O05",
                        new CashPayment(new BigDecimal("100"))));

        assertEquals(OrderStatus.ACTIVE, order.getStatus());

        service.payOrder(
                "O05",
                new CashPayment(new BigDecimal("150")));

        assertEquals(OrderStatus.PAID, order.getStatus());
    }

    @Test
    void shouldKeepExistingOrderAfterMenuItemRemoval() {

        service.createOrder("O06", customer);
        service.addItemToOrder("O06", "F01");

        menu.removeItem("F01");

        assertEquals(new BigDecimal("150.00"),
                service.getOrderTotal("O06"));

        assertThrows(ItemNotFoundException.class, () ->
                service.addItemToOrder("O06", "F01"));
    }
}
