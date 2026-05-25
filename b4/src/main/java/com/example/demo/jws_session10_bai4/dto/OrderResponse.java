package com.example.demo.jws_session10_bai4.dto;

import com.example.demo.jws_session10_bai4.entity.Order;

public record OrderResponse(
        Long id,
        Double totalAmount,
        Double discountAmount,
        Double finalAmount
) {

    public static OrderResponse from(Order order) {
        return new OrderResponse(
                order.getId(),
                order.getTotalAmount(),
                order.getDiscountAmount(),
                order.getFinalAmount()
        );
    }
}
