
package com.restaurant.model;

import com.restaurant.exception.InvalidOrderException;
import com.restaurant.exception.InvalidOrderStateException;
import com.restaurant.exception.ItemNotFoundException;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Order {

    private final String id;
    private final Customer customer;
    private final List<MenuItem> items;
    private boolean cancelled;

    public Order(String id, Customer customer) {

        if (id == null || id.isBlank()) {
            throw new InvalidOrderException(
                    "Order ID cannot be empty.");
        }

        if (customer == null) {
            throw new InvalidOrderException(
                    "Customer cannot be null.");
        }

        this.id = id;
        this.customer = customer;
        this.items = new ArrayList<>();
        this.cancelled = false;
    }

    public void addItem(MenuItem item) {
        ensureActive();

        if (item == null) {
            throw new InvalidOrderException(
                    "Item cannot be null.");
        }

        items.add(item);
    }

    public void removeItem(MenuItem item) {
        ensureActive();

        if (item == null) {
            throw new InvalidOrderException(
                    "Item cannot be null.");
        }

        if (!items.remove(item)) {
            throw new ItemNotFoundException(
                    "Item not found in order.");
        }
    }

    public BigDecimal getTotal() {
        return items.stream()
                .map(MenuItem::getPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public void cancel() {
        ensureActive();
        cancelled = true;
    }

    private void ensureActive() {
        if (cancelled) {
            throw new InvalidOrderStateException(
                    "Order is already cancelled.");
        }
    }

    public String getId() {
        return id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public List<MenuItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    public boolean isCancelled() {
        return cancelled;
    }
}
