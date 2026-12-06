
package com.restaurant.exception;

import com.restaurant.model.Customer;
import com.restaurant.model.Food;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class ExceptionHierarchyTest {

    @Test
    void shouldCatchInvalidCustomerAsRestaurantException() {

        assertThrows(RestaurantException.class, () ->
                new Customer("", "Kerem"));
    }

    @Test
    void shouldCatchInvalidMenuItemAsRestaurantException() {

        assertThrows(RestaurantException.class, () ->
                new Food("F01", "Hamburger", BigDecimal.ZERO));
    }

    @Test
    void shouldPreserveExceptionMessage() {

        InvalidCustomerException exception =
                assertThrows(InvalidCustomerException.class, () ->
                        new Customer("", "Kerem"));

        assertEquals(
                "Customer ID cannot be empty.",
                exception.getMessage());
    }

    @Test
    void shouldUseUncheckedExceptionHierarchy() {

        assertTrue(RuntimeException.class
                .isAssignableFrom(RestaurantException.class));
    }
}
