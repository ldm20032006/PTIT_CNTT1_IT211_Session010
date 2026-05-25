package com.example.demo.jws_session10_bai4.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreatePromotionRequest(
        @NotBlank(message = "Mã khuyến mãi không được để trống")
        String code,

        @NotNull(message = "Phần trăm giảm giá là bắt buộc")
        @Min(value = 1, message = "Phần trăm giảm giá phải từ 1 đến 100")
        @Max(value = 100, message = "Phần trăm giảm giá phải từ 1 đến 100")
        Integer discountPercent,

        @NotNull(message = "Trạng thái kích hoạt là bắt buộc")
        Boolean isActive
) {
}
