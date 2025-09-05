package com.PayWal.PaymentGateWay.DTOs;

import com.PayWal.PaymentGateWay.Enums.PaymentStatus;

import java.math.BigDecimal;
import java.util.UUID;

public record PaymentStatusResponse(UUID transactionId ,
                                    PaymentStatus status,
                                    String providerReference,
                                    BigDecimal amount ,
                                    String currency) {
}
