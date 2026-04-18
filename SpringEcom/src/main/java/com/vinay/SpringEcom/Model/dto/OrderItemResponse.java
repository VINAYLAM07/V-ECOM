package com.vinay.SpringEcom.Model.dto;

import java.math.BigDecimal;

public record OrderItemResponse(
        String productname,
        int quantity,
        BigDecimal totalPrice
) {
}
