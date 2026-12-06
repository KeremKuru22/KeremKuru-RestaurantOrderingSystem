
package com.restaurant.factory;

import com.restaurant.model.*;
import com.restaurant.exception.InvalidMenuItemException;

import java.math.BigDecimal;

public final class MenuItemFactory {

    private MenuItemFactory() {
    }

    public static MenuItem createItem(
            MenuItemType type,
            String id,
            String name,
            BigDecimal price) {

        if (type == null) {
            throw new InvalidMenuItemException(
                    "Menu item type cannot be null.");
        }

        return switch (type) {
            case FOOD -> new Food(id, name, price);
            case DRINK -> new Drink(id, name, price);
            case DESSERT -> new Dessert(id, name, price);
        };
    }
}
