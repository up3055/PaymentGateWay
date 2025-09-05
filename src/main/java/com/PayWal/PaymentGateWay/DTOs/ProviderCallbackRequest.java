package com.PayWal.PaymentGateWay.DTOs;

import com.PayWal.PaymentGateWay.Enums.PaymentStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/** Generic callback payload that a provider would POST back. */
public record ProviderCallbackRequest(
        @NotBlank String provider,
        @NotBlank String transactionId,
        @NotBlank String providerReference,
        @NotNull PaymentStatus status
        ) {
}
