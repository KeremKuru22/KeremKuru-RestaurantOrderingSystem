
package com.restaurant.service;

import com.restaurant.model.*;
import com.restaurant.exception.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class OrderServiceTest {

    private Menu menu;
    private OrderService service;
    private Customer customer;
    private Food food;
    private Drink drink;

    @BeforeEach
    void setUp() {

        menu = new Menu();

        food = new Food(
                "F01", "Hamburger",
                new BigDecimal("150.00"));

        drink = new Drink(
                "D01", "Cola",
                new BigDecimal("50.00"));

        menu.addItem(food);
        menu.addItem(drink);

        service = new OrderService(menu);

        customer = new Customer("C01", "Kerem");
    }

    @Test
    void shouldRejectNullMenu() {
        assertThrows(InvalidMenuItemException.class,
                () -> new OrderService(null));
    }

    @Test
    void shouldReturnRestaurantMenu() {
        assertEquals(List.of(food, drink),
                service.getMenu());
    }

    @Test
    void shouldCreateOrder() {
        Order order = service.createOrder("O01", customer);

        assertEquals("O01", order.getId());
        assertEquals(customer, order.getCustomer());
    }

    @Test
    void shouldRejectDuplicateOrder() {
        service.createOrder("O01", customer);

        assertThrows(DuplicateOrderException.class,
                () -> service.createOrder("O01", customer));
    }

    @Test
    void shouldRejectInvalidOrderId() {
        assertThrows(InvalidOrderException.class,
                () -> service.createOrder("", customer));
    }

    @Test
    void shouldRejectNullCustomer() {
        assertThrows(InvalidOrderException.class,
                () -> service.createOrder("O01", null));
    }

    @Test
    void shouldFindOrder() {
        Order order = service.createOrder("O01", customer);

        assertEquals(order, service.getOrder("O01"));
    }

    @Test
    void shouldRejectMissingOrder() {
        assertThrows(OrderNotFoundException.class,
                () -> service.getOrder("O99"));
    }

    @Test
    void shouldRejectEmptyOrderLookupId() {
        assertThrows(InvalidOrderException.class,
                () -> service.getOrder(""));
    }

    @Test
    void shouldAddMenuItemToOrder() {
        Order order = service.createOrder("O01", customer);

        service.addItemToOrder("O01", "F01");

        assertTrue(order.getItems().contains(food));
    }

    @Test
    void shouldRejectAddingUnknownMenuItem() {
        service.createOrder("O01", customer);

        assertThrows(ItemNotFoundException.class,
                () -> service.addItemToOrder("O01", "F99"));
    }

    @Test
    void shouldRejectAddingItemToMissingOrder() {
        assertThrows(OrderNotFoundException.class,
                () -> service.addItemToOrder("O99", "F01"));
    }

    @Test
    void shouldRemoveItemFromOrder() {
        Order order = service.createOrder("O01", customer);

        service.addItemToOrder("O01", "F01");
        service.removeItemFromOrder("O01", "F01");

        assertTrue(order.getItems().isEmpty());
    }

    @Test
    void shouldRejectRemovingMissingItem() {
        service.createOrder("O01", customer);

        assertThrows(ItemNotFoundException.class,
                () -> service.removeItemFromOrder("O01", "F01"));
    }

    @Test
    void shouldRejectRemovingInvalidItemId() {
        service.createOrder("O01", customer);

        assertThrows(InvalidMenuItemException.class,
                () -> service.removeItemFromOrder("O01", ""));
    }

    @Test
    void shouldCalculateOrderTotal() {
        service.createOrder("O01", customer);

        service.addItemToOrder("O01", "F01");
        service.addItemToOrder("O01", "D01");

        assertEquals(new BigDecimal("200.00"),
                service.getOrderTotal("O01"));
    }

    @Test
    void shouldRejectTotalForMissingOrder() {
        assertThrows(OrderNotFoundException.class,
                () -> service.getOrderTotal("O99"));
    }

    @Test
    void shouldCancelOrder() {
        Order order = service.createOrder("O01", customer);

        service.cancelOrder("O01");

        assertTrue(order.isCancelled());
    }

    @Test
    void shouldRejectCancellingMissingOrder() {
        assertThrows(OrderNotFoundException.class,
                () -> service.cancelOrder("O99"));
    }

    @Test
    void shouldRejectCancellingOrderTwice() {
        service.createOrder("O01", customer);
        service.cancelOrder("O01");

        assertThrows(InvalidOrderStateException.class,
                () -> service.cancelOrder("O01"));
    }

    @Test
    void shouldReturnAllOrders() {
        Order first = service.createOrder("O01", customer);
        Order second = service.createOrder("O02", customer);

        assertEquals(List.of(first, second),
                service.getOrders());
    }

    @Test
    void shouldPreventExternalOrderListModification() {
        Order order = service.createOrder("O01", customer);

        assertThrows(UnsupportedOperationException.class,
                () -> service.getOrders().add(order));
    }
}
