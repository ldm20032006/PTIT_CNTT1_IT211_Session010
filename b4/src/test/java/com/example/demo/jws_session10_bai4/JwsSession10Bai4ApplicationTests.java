package com.example.demo.jws_session10_bai4;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.assertj.MockMvcTester;

@SpringBootTest
@AutoConfigureMockMvc
class JwsSession10Bai4ApplicationTests {

    @Autowired
    private MockMvcTester mockMvcTester;

    @Test
    void contextLoads() {
    }

    @Test
    void createPromotionReturnsBadRequestWhenDiscountPercentIsInvalid() {
        mockMvcTester.post()
                .uri("/api/promo")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {
                            "code": "BAD",
                            "discountPercent": 0,
                            "isActive": true
                        }
                        """)
                .assertThat()
                .hasStatus(400)
                .bodyJson()
                .extractingPath("$.errorCode")
                .isEqualTo("PROMO_INVALID");
    }

    @Test
    void applyPromotionReturnsBadRequestForExpiredPromoCode() {
        mockMvcTester.post()
                .uri("/api/promo/apply")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {
                            "orderId": 1,
                            "promoCode": "EXPIRED"
                        }
                        """)
                .assertThat()
                .hasStatus(400)
                .bodyJson()
                .extractingPath("$.errorCode")
                .isEqualTo("PROMO_INVALID");
    }

    @Test
    void applyPromotionReturnsInternalServerErrorForCrashPromoCode() {
        mockMvcTester.post()
                .uri("/api/promo/apply")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {
                            "orderId": 1,
                            "promoCode": "CRASH"
                        }
                        """)
                .assertThat()
                .hasStatus(500)
                .bodyJson()
                .extractingPath("$.message")
                .isEqualTo("Lỗi máy chủ nội bộ. Vui lòng liên hệ quản trị viên");
    }

}
