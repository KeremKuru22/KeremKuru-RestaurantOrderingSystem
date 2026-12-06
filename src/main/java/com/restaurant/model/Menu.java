
package com.restaurant.model;

import com.restaurant.exception.DuplicateMenuItemException;
import com.restaurant.exception.InvalidMenuItemException;
import com.restaurant.exception.ItemNotFoundException;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Menu {

    private final Map<String, MenuItem> items;

    public Menu() {
        this.items = new LinkedHashMap<>();
    }

    public void addItem(MenuItem item) {

        if (item == null) {
            throw new InvalidMenuItemException(
                    "Menu item cannot be null.");
        }

        if (items.containsKey(item.getId())) {
            throw new DuplicateMenuItemException(
                    "Menu item ID already exists.");
        }

        items.put(item.getId(), item);
    }

    public void removeItem(String id) {
        getItemById(id);
        items.remove(id);
    }

    public MenuItem getItemById(String id) {

        if (id == null || id.isBlank()) {
            throw new InvalidMenuItemException(
                    "Menu item ID cannot be empty.");
        }

        if (!items.containsKey(id)) {
            throw new ItemNotFoundException(
                    "Menu item not found: " + id);
        }

        return items.get(id);
    }

    public List<MenuItem> getMenu() {
        return List.copyOf(items.values());
    }
}
