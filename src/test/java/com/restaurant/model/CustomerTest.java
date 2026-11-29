
package com.restaurant.model;

import com.restaurant.exception.InvalidCustomerException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CustomerTest {

    @Test
    void shouldCreateValidCustomer() {
        Customer customer = new Customer("C01", "Kerem");

        assertEquals("C01", customer.getId());
        assertEquals("Kerem", customer.getName());
    }

    @Test
    void shouldRejectEmptyCustomerId() {
        assertThrows(InvalidCustomerException.class, () ->
                new Customer("", "Kerem")
        );
    }

    @Test
    void shouldRejectNullCustomerId() {
        assertThrows(InvalidCustomerException.class, () ->
                new Customer(null, "Kerem")
        );
    }

    @Test
    void shouldRejectEmptyCustomerName() {
        assertThrows(InvalidCustomerException.class, () ->
                new Customer("C01", "")
        );
    }

    @Test
    void shouldRejectNullCustomerName() {
        assertThrows(InvalidCustomerException.class, () ->
                new Customer("C01", null)
        );
    }

    @Test
    void shouldRejectBlankCustomerName() {
        assertThrows(InvalidCustomerException.class, () ->
                new Customer("C01", "   ")
        );
    }
}