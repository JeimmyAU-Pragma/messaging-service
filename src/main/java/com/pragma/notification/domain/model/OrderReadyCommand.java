package com.pragma.notification.domain.model;

public record OrderReadyCommand(
        Long orderId,
        Long customerId,
        String pin
) {
}
