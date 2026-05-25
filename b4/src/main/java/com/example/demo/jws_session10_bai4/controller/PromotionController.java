package com.example.demo.jws_session10_bai4.controller;

import com.example.demo.jws_session10_bai4.dto.ApplyPromotionRequest;
import com.example.demo.jws_session10_bai4.dto.CreatePromotionRequest;
import com.example.demo.jws_session10_bai4.dto.OrderResponse;
import com.example.demo.jws_session10_bai4.dto.PromotionResponse;
import com.example.demo.jws_session10_bai4.service.PromotionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/promo")
public class PromotionController {

    private final PromotionService promotionService;

    public PromotionController(PromotionService promotionService) {
        this.promotionService = promotionService;
    }

    @PostMapping
    public ResponseEntity<PromotionResponse> createPromotion(@Valid @RequestBody CreatePromotionRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(promotionService.createPromotion(request));
    }

    @PostMapping("/apply")
    public ResponseEntity<OrderResponse> applyPromotion(@Valid @RequestBody ApplyPromotionRequest request) {
        return ResponseEntity.ok(promotionService.applyPromotion(request));
    }
}
