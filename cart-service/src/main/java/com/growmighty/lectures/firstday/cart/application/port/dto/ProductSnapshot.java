package com.growmighty.lectures.firstday.cart.application.port.dto;

import java.math.BigDecimal;

public record ProductSnapshot(
    Long productId,
    String name,
    BigDecimal price,
    boolean orderable
) {
}
