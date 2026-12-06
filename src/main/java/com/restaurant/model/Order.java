
package com.restaurant.model;

import com.restaurant.exception.InvalidOrderException;
import com.restaurant.exception.InvalidOrderStateException;
import com.restaurant.exception.ItemNotFoundException;
import com.restaurant.exception.InvalidPaymentException;

import com.restaurant.payment.Payment;
import com.restaurant.payment.PaymentStrategy;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Order {

    private final String id;
    private final Customer customer;
    private final List<MenuItem> items;

    private OrderStatus status;
    private Payment payment;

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
        this.status = OrderStatus.ACTIVE;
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

    public Payment pay(PaymentStrategy strategy) {
        ensureActive();

        if (strategy == null) {
            throw new InvalidPaymentException(
                    "Payment strategy cannot be null.");
        }

        if (items.isEmpty()) {
            throw new InvalidOrderStateException(
                    "Empty order cannot be paid.");
        }

        BigDecimal total = getTotal();
        Payment result = strategy.pay(total);

        if (result == null ||
                result.getOrderTotal().compareTo(total) != 0) {
            throw new InvalidPaymentException(
                    "Invalid payment result.");
        }

        this.payment = result;
        this.status = OrderStatus.PAID;

        return payment;
    }

    public void cancel() {
        ensureActive();
        status = OrderStatus.CANCELLED;
    }

    private void ensureActive() {
        if (status != OrderStatus.ACTIVE) {
            throw new InvalidOrderStateException(
                    "Order is not active: " + status);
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

    public OrderStatus getStatus() {
        return status;
    }

    public boolean isCancelled() {
        return status == OrderStatus.CANCELLED;
    }

    public boolean isPaid() {
        return status == OrderStatus.PAID;
    }

    public Payment getPayment() {
        if (!isPaid()) {
            throw new InvalidOrderStateException(
                    "Order has not been paid.");
        }

        return payment;
    }
}
