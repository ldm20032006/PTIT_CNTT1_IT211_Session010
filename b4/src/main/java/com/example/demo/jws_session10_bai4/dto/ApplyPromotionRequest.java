package com.example.demo.jws_session10_bai4.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ApplyPromotionRequest(
        @NotNull(message = "Mã đơn hàng là bắt buộc")
        Long orderId,

        @NotBlank(message = "Mã khuyến mãi không được để trống")
        String promoCode
) {
}
