
package com.restaurant.factory;

import com.restaurant.model.*;
import com.restaurant.exception.InvalidMenuItemException;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class MenuItemFactoryTest {

    @Test
    void shouldCreateFoodItem() {
        MenuItem item = MenuItemFactory.createItem(
                MenuItemType.FOOD,
                "F01",
                "Hamburger",
                new BigDecimal("150.00"));

        assertInstanceOf(Food.class, item);
        assertEquals("F01", item.getId());
        assertEquals("Hamburger", item.getName());
        assertEquals(new BigDecimal("150.00"),
                item.getPrice());
    }

    @Test
    void shouldCreateDrinkItem() {
        MenuItem item = MenuItemFactory.createItem(
                MenuItemType.DRINK,
                "D01",
                "Cola",
                new BigDecimal("50.00"));

        assertInstanceOf(Drink.class, item);
    }

    @Test
    void shouldCreateDessertItem() {
        MenuItem item = MenuItemFactory.createItem(
                MenuItemType.DESSERT,
                "DS01",
                "Cheesecake",
                new BigDecimal("100.00"));

        assertInstanceOf(Dessert.class, item);
    }

    @Test
    void shouldRejectNullItemType() {
        assertThrows(InvalidMenuItemException.class, () ->
                MenuItemFactory.createItem(
                        null,
                        "F01",
                        "Hamburger",
                        BigDecimal.TEN));
    }

    @Test
    void shouldRejectInvalidItemId() {
        assertThrows(InvalidMenuItemException.class, () ->
                MenuItemFactory.createItem(
                        MenuItemType.FOOD,
                        "",
                        "Hamburger",
                        BigDecimal.TEN));
    }

    @Test
    void shouldRejectInvalidItemName() {
        assertThrows(InvalidMenuItemException.class, () ->
                MenuItemFactory.createItem(
                        MenuItemType.DRINK,
                        "D01",
                        "",
                        BigDecimal.TEN));
    }

    @Test
    void shouldRejectInvalidItemPrice() {
        assertThrows(InvalidMenuItemException.class, () ->
                MenuItemFactory.createItem(
                        MenuItemType.DESSERT,
                        "DS01",
                        "Cake",
                        BigDecimal.ZERO));
    }
}
