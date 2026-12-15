package com.learning.payment;

import java.math.BigDecimal;

public interface PaymentMethod {

    void processPayment(BigDecimal amount);

}
