
package com.restaurant.model;

import com.restaurant.exception.DuplicateMenuItemException;
import com.restaurant.exception.InvalidMenuItemException;
import com.restaurant.exception.ItemNotFoundException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MenuTest {

    private Menu menu;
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
    }

    @Test
    void shouldAddItemToMenu() {
        menu.addItem(food);

        assertTrue(menu.getMenu().contains(food));
    }

    @Test
    void shouldRejectNullMenuItem() {
        assertThrows(InvalidMenuItemException.class,
                () -> menu.addItem(null));
    }

    @Test
    void shouldRejectDuplicateItemId() {
        menu.addItem(food);

        Food duplicate = new Food(
                "F01", "Pizza",
                new BigDecimal("200.00"));

        assertThrows(DuplicateMenuItemException.class,
                () -> menu.addItem(duplicate));
    }

    @Test
    void shouldFindItemById() {
        menu.addItem(food);

        assertEquals(food, menu.getItemById("F01"));
    }

    @Test
    void shouldRejectMissingItemId() {
        assertThrows(ItemNotFoundException.class,
                () -> menu.getItemById("F99"));
    }

    @Test
    void shouldRejectEmptyItemId() {
        assertThrows(InvalidMenuItemException.class,
                () -> menu.getItemById(""));
    }

    @Test
    void shouldRejectNullItemId() {
        assertThrows(InvalidMenuItemException.class,
                () -> menu.getItemById(null));
    }

    @Test
    void shouldRemoveItemFromMenu() {
        menu.addItem(food);
        menu.removeItem("F01");

        assertTrue(menu.getMenu().isEmpty());
    }

    @Test
    void shouldRejectRemovingMissingItem() {
        assertThrows(ItemNotFoundException.class,
                () -> menu.removeItem("F99"));
    }

    @Test
    void shouldRejectRemovingInvalidId() {
        assertThrows(InvalidMenuItemException.class,
                () -> menu.removeItem(""));
    }

    @Test
    void shouldReturnAllMenuItems() {
        menu.addItem(food);
        menu.addItem(drink);

        assertEquals(
                List.of(food, drink),
                menu.getMenu());
    }

    @Test
    void shouldReturnEmptyMenu() {
        assertTrue(menu.getMenu().isEmpty());
    }

    @Test
    void shouldPreventExternalMenuModification() {
        assertThrows(UnsupportedOperationException.class,
                () -> menu.getMenu().add(food));
    }
}
