package com.example.demo.jws_session10_bai4.dto;

import com.example.demo.jws_session10_bai4.entity.Promotion;

public record PromotionResponse(
        Long id,
        String code,
        Integer discountPercent,
        Boolean isActive
) {

    public static PromotionResponse from(Promotion promotion) {
        return new PromotionResponse(
                promotion.getId(),
                promotion.getCode(),
                promotion.getDiscountPercent(),
                promotion.getActive()
        );
    }
}
