package com.vinay.SpringEcom.Model.dto;

import java.math.BigDecimal;

public record OrderItemRequest(
        int productId,
        int quantity,
        BigDecimal price
) {
}
