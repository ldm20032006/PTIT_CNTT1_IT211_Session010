package org.example.b2.controller;

import lombok.RequiredArgsConstructor;
import org.example.b2.dto.PaymentDto;
import org.example.b2.entity.UserAccount;
import org.example.b2.service.UserAccountService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/payment/pay")
@RequiredArgsConstructor
public class PaymentController {
    private final UserAccountService userAccountService;
    @PostMapping
    public ResponseEntity<UserAccount> pay(@RequestBody PaymentDto paymentDto){
        return ResponseEntity.ok(userAccountService.payment(paymentDto));

    }
}
