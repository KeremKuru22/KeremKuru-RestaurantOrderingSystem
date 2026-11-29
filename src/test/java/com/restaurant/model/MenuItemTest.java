
package com.restaurant.model;

import com.restaurant.exception.InvalidMenuItemException;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class MenuItemTest {

    @Test
    void shouldCreateValidFood() {
        Food food = new Food(
                "F01",
                "Hamburger",
                new BigDecimal("150.00")
        );

        assertEquals("F01", food.getId());
        assertEquals("Hamburger", food.getName());
        assertEquals(new BigDecimal("150.00"), food.getPrice());
    }

    @Test
    void shouldRejectEmptyItemId() {
        assertThrows(InvalidMenuItemException.class, () ->
                new Food("", "Hamburger", new BigDecimal("150"))
        );
    }

    @Test
    void shouldRejectEmptyItemName() {
        assertThrows(InvalidMenuItemException.class, () ->
                new Drink("D01", "", new BigDecimal("50"))
        );
    }

    @Test
    void shouldRejectNegativePrice() {
        assertThrows(InvalidMenuItemException.class, () ->
                new Dessert("DS01", "Cake", new BigDecimal("-20"))
        );
    }

    @Test
    void shouldRejectZeroPrice() {
        assertThrows(InvalidMenuItemException.class, () ->
                new Food("F02", "Pizza", BigDecimal.ZERO)
        );
    }

    @Test
    void shouldRejectNullPrice() {
        assertThrows(InvalidMenuItemException.class, () ->
                new Food("F03", "Pasta", null)
        );
    }
}
