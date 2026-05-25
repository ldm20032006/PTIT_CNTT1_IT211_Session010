package com.example.demo.jws_session10_bai4.service;

import com.example.demo.jws_session10_bai4.dto.ApplyPromotionRequest;
import com.example.demo.jws_session10_bai4.dto.CreatePromotionRequest;
import com.example.demo.jws_session10_bai4.dto.OrderResponse;
import com.example.demo.jws_session10_bai4.dto.PromotionResponse;
import com.example.demo.jws_session10_bai4.entity.Order;
import com.example.demo.jws_session10_bai4.entity.Promotion;
import com.example.demo.jws_session10_bai4.exception.BusinessException;
import com.example.demo.jws_session10_bai4.repository.OrderRepository;
import com.example.demo.jws_session10_bai4.repository.PromotionRepository;
import java.util.Locale;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PromotionService {

    private static final String PROMO_INVALID = "PROMO_INVALID";

    private final PromotionRepository promotionRepository;
    private final OrderRepository orderRepository;

    public PromotionService(PromotionRepository promotionRepository, OrderRepository orderRepository) {
        this.promotionRepository = promotionRepository;
        this.orderRepository = orderRepository;
    }

    @Transactional
    public PromotionResponse createPromotion(CreatePromotionRequest request) {
        String code = normalizeCode(request.code());

        if (promotionRepository.existsByCodeIgnoreCase(code)) {
            throw new BusinessException(PROMO_INVALID, "Mã khuyến mãi đã tồn tại");
        }

        Promotion promotion = new Promotion(code, request.discountPercent(), request.isActive());
        return PromotionResponse.from(promotionRepository.save(promotion));
    }

    @Transactional
    public OrderResponse applyPromotion(ApplyPromotionRequest request) {
        String promoCode = normalizeCode(request.promoCode());

        if ("CRASH".equals(promoCode)) {
            throw new NullPointerException("Simulated system crash for testing global exception handling");
        }

        if ("EXPIRED".equals(promoCode)) {
            throw new BusinessException(PROMO_INVALID, "Mã khuyến mãi đã hết hạn hoặc bị vô hiệu hóa");
        }

        Order order = orderRepository.findById(request.orderId())
                .orElseThrow(() -> new BusinessException(PROMO_INVALID, "Đơn hàng không tồn tại"));

        Promotion promotion = promotionRepository.findByCodeIgnoreCase(promoCode)
                .orElseThrow(() -> new BusinessException(PROMO_INVALID, "Mã khuyến mãi không tồn tại"));

        if (!Boolean.TRUE.equals(promotion.getActive())) {
            throw new BusinessException(PROMO_INVALID, "Mã khuyến mãi đã hết hạn hoặc bị vô hiệu hóa");
        }

        double discountAmount = order.getTotalAmount() * promotion.getDiscountPercent() / 100.0;
        double finalAmount = order.getTotalAmount() - discountAmount;

        order.setDiscountAmount(discountAmount);
        order.setFinalAmount(finalAmount);

        return OrderResponse.from(orderRepository.save(order));
    }

    private String normalizeCode(String code) {
        return code.trim().toUpperCase(Locale.ROOT);
    }
}
