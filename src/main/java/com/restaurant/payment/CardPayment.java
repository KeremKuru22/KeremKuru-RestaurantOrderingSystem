
package com.restaurant.payment;

import com.restaurant.exception.InvalidPaymentException;
import com.restaurant.exception.InsufficientPaymentException;

import java.math.BigDecimal;

public class CardPayment implements PaymentStrategy {

    private final BigDecimal paymentAmount;

    public CardPayment(String cardNumber,
                       BigDecimal paymentAmount) {

        if (cardNumber == null ||
                !cardNumber.matches("[0-9]{16}")) {
            throw new InvalidPaymentException(
                    "Card number must contain 16 digits.");
        }

        if (paymentAmount == null ||
                paymentAmount.signum() <= 0) {
            throw new InvalidPaymentException(
                    "Payment amount must be positive.");
        }

        this.paymentAmount = paymentAmount;
    }

    @Override
    public Payment pay(BigDecimal orderTotal) {

        if (orderTotal == null || orderTotal.signum() <= 0) {
            throw new InvalidPaymentException(
                    "Order total must be positive.");
        }

        if (paymentAmount.compareTo(orderTotal) < 0) {
            throw new InsufficientPaymentException(
                    "Insufficient card payment amount.");
        }

        if (paymentAmount.compareTo(orderTotal) > 0) {
            throw new InvalidPaymentException(
                    "Card payment must equal order total.");
        }

        return new Payment("CARD", orderTotal, paymentAmount);
    }
}
