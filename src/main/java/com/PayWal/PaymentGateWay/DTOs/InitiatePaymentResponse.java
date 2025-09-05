package com.PayWal.PaymentGateWay.DTOs;

import com.PayWal.PaymentGateWay.Enums.PaymentProviderType;
import com.PayWal.PaymentGateWay.Enums.PaymentStatus;

import java.math.BigDecimal;
import java.util.UUID;

public record InitiatePaymentResponse(UUID transactionId,
                                      PaymentStatus status,
                                      PaymentProviderType provider,
                                      BigDecimal amount,
                                      String currency,
                                      String providerRedirectUrl) {
}
