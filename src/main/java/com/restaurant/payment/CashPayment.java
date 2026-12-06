
package com.restaurant.payment;

import com.restaurant.exception.InvalidPaymentException;
import com.restaurant.exception.InsufficientPaymentException;

import java.math.BigDecimal;

public class CashPayment implements PaymentStrategy {

    private final BigDecimal cashAmount;

    public CashPayment(BigDecimal cashAmount) {

        if (cashAmount == null || cashAmount.signum() <= 0) {
            throw new InvalidPaymentException(
                    "Cash amount must be positive.");
        }

        this.cashAmount = cashAmount;
    }

    @Override
    public Payment pay(BigDecimal orderTotal) {

        if (orderTotal == null || orderTotal.signum() <= 0) {
            throw new InvalidPaymentException(
                    "Order total must be positive.");
        }

        if (cashAmount.compareTo(orderTotal) < 0) {
            throw new InsufficientPaymentException(
                    "Insufficient cash amount.");
        }

        return new Payment("CASH", orderTotal, cashAmount);
    }
}
