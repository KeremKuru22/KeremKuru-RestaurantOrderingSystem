
package com.restaurant.model;

import com.restaurant.exception.InvalidOrderException;
import com.restaurant.exception.InvalidOrderStateException;
import com.restaurant.exception.ItemNotFoundException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class OrderTest {

    private Customer customer;
    private Order order;
    private Food food;
    private Drink drink;

    @BeforeEach
    void setUp() {
        customer = new Customer("C01", "Kerem");
        order = new Order("O01", customer);

        food = new Food(
                "F01", "Hamburger",
                new BigDecimal("150.00"));

        drink = new Drink(
                "D01", "Cola",
                new BigDecimal("50.00"));
    }

    @Test
    void shouldCreateValidOrder() {
        assertEquals("O01", order.getId());
        assertEquals(customer, order.getCustomer());
        assertFalse(order.isCancelled());
    }

    @Test
    void shouldRejectEmptyOrderId() {
        assertThrows(InvalidOrderException.class, () ->
                new Order("", customer));
    }

    @Test
    void shouldRejectNullCustomer() {
        assertThrows(InvalidOrderException.class, () ->
                new Order("O02", null));
    }

    @Test
    void shouldAddItemToOrder() {
        order.addItem(food);

        assertEquals(1, order.getItems().size());
        assertTrue(order.getItems().contains(food));
    }

    @Test
    void shouldRejectNullItem() {
        assertThrows(InvalidOrderException.class, () ->
                order.addItem(null));
    }

    @Test
    void shouldRemoveItemFromOrder() {
        order.addItem(food);
        order.removeItem(food);

        assertTrue(order.getItems().isEmpty());
    }

    @Test
    void shouldRejectRemovingMissingItem() {
        assertThrows(ItemNotFoundException.class, () ->
                order.removeItem(food));
    }

    @Test
    void shouldRejectRemovingNullItem() {
        assertThrows(InvalidOrderException.class, () ->
                order.removeItem(null));
    }

    @Test
    void shouldCalculateCorrectTotal() {
        order.addItem(food);
        order.addItem(drink);

        assertEquals(
                new BigDecimal("200.00"),
                order.getTotal());
    }

    @Test
    void shouldReturnZeroForEmptyOrder() {
        assertEquals(BigDecimal.ZERO, order.getTotal());
    }

    @Test
    void shouldCancelOrder() {
        order.cancel();

        assertTrue(order.isCancelled());
    }

    @Test
    void shouldRejectAddingItemToCancelledOrder() {
        order.cancel();

        assertThrows(InvalidOrderStateException.class, () ->
                order.addItem(food));
    }

    @Test
    void shouldRejectRemovingItemFromCancelledOrder() {
        order.addItem(food);
        order.cancel();

        assertThrows(InvalidOrderStateException.class, () ->
                order.removeItem(food));
    }

    @Test
    void shouldRejectCancellingOrderTwice() {
        order.cancel();

        assertThrows(InvalidOrderStateException.class, () ->
                order.cancel());
    }

    @Test
    void shouldPreventExternalItemListModification() {
        assertThrows(UnsupportedOperationException.class, () ->
                order.getItems().add(food));
    }
}
