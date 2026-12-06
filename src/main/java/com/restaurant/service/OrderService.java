
package com.restaurant.service;

import com.restaurant.model.Menu;
import com.restaurant.model.MenuItem;
import com.restaurant.model.Order;
import com.restaurant.model.Customer;

import com.restaurant.exception.InvalidOrderException;
import com.restaurant.exception.InvalidMenuItemException;
import com.restaurant.exception.DuplicateOrderException;
import com.restaurant.exception.OrderNotFoundException;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import com.restaurant.payment.Payment;
import com.restaurant.payment.PaymentStrategy;

public class OrderService {

    private final Menu menu;
    private final Map<String, Order> orders;

    public OrderService(Menu menu) {

        if (menu == null) {
            throw new InvalidMenuItemException(
                    "Menu cannot be null.");
        }

        this.menu = menu;
        this.orders = new LinkedHashMap<>();
    }

    public List<MenuItem> getMenu() {
        return menu.getMenu();
    }

    public Order createOrder(String id, Customer customer) {

        Order order = new Order(id, customer);

        if (orders.containsKey(id)) {
            throw new DuplicateOrderException(
                    "Order ID already exists: " + id);
        }

        orders.put(id, order);

        return order;
    }

    public Order getOrder(String orderId) {

        if (orderId == null || orderId.isBlank()) {
            throw new InvalidOrderException(
                    "Order ID cannot be empty.");
        }

        if (!orders.containsKey(orderId)) {
            throw new OrderNotFoundException(
                    "Order not found: " + orderId);
        }

        return orders.get(orderId);
    }

    public void addItemToOrder(String orderId, String itemId) {

        Order order = getOrder(orderId);
        MenuItem item = menu.getItemById(itemId);

        order.addItem(item);
    }

    public void removeItemFromOrder(String orderId, String itemId) {

        Order order = getOrder(orderId);

        if (itemId == null || itemId.isBlank()) {
            throw new InvalidMenuItemException(
                    "Menu item ID cannot be empty.");
        }

        for (MenuItem item : order.getItems()) {
            if (item.getId().equals(itemId)) {
                order.removeItem(item);
                return;
            }
        }

        throw new com.restaurant.exception.ItemNotFoundException(
                "Item not found in order: " + itemId);
    }

    public BigDecimal getOrderTotal(String orderId) {
        return getOrder(orderId).getTotal();
    }

    public void cancelOrder(String orderId) {
        getOrder(orderId).cancel();
    }

    public List<Order> getOrders() {
        return List.copyOf(orders.values());
    }

    public Payment payOrder(String orderId,
                        PaymentStrategy strategy) {

    return getOrder(orderId).pay(strategy);
    }
}
