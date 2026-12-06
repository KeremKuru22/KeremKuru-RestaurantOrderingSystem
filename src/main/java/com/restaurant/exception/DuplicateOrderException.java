package com.restaurant.exception;

public class DuplicateOrderException extends RestaurantException {

    public DuplicateOrderException(String message) {
        super(message);
    }
}