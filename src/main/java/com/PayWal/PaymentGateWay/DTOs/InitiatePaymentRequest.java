package com.PayWal.PaymentGateWay.DTOs;

import com.PayWal.PaymentGateWay.Enums.PaymentProviderType;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record InitiatePaymentRequest(@NotBlank String walletUserId,
                                     @NotNull @Positive BigDecimal amount,
                                     @NotBlank @Size(min=3, max=3) String currency,
                                     @NotNull PaymentProviderType provider,
                                     String description) {
}
