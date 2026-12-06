
package com.restaurant.payment;

import com.restaurant.exception.InvalidPaymentException;
import java.math.BigDecimal;

public final class Payment {

    private final String method;
    private final BigDecimal orderTotal;
    private final BigDecimal paidAmount;
    private final BigDecimal change;

    public Payment(String method,
                   BigDecimal orderTotal,
                   BigDecimal paidAmount) {

        if (method == null || method.isBlank()) {
            throw new InvalidPaymentException(
                    "Payment method cannot be empty.");
        }

        if (orderTotal == null || orderTotal.signum() <= 0) {
            throw new InvalidPaymentException(
                    "Order total must be positive.");
        }

        if (paidAmount == null ||
                paidAmount.compareTo(orderTotal) < 0) {
            throw new InvalidPaymentException(
                    "Invalid paid amount.");
        }

        this.method = method;
        this.orderTotal = orderTotal;
        this.paidAmount = paidAmount;
        this.change = paidAmount.subtract(orderTotal);
    }

    public String getMethod() {
        return method;
    }

    public BigDecimal getOrderTotal() {
        return orderTotal;
    }

    public BigDecimal getPaidAmount() {
        return paidAmount;
    }

    public BigDecimal getChange() {
        return change;
    }
}
