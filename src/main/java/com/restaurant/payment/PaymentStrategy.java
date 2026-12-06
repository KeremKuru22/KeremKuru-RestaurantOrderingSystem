
package com.restaurant.payment;

import java.math.BigDecimal;

public interface PaymentStrategy {

    Payment pay(BigDecimal orderTotal);
}
