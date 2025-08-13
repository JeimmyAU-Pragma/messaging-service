package com.pragma.notification.application.dto.request;

import jakarta.validation.constraints.NotNull;

public record OrderReadyRequestDto(
        @NotNull Long orderId,
        @NotNull Long customerId,
        @NotNull String pin
) { }