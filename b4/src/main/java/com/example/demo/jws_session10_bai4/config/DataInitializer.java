package com.example.demo.jws_session10_bai4.config;

import com.example.demo.jws_session10_bai4.entity.Order;
import com.example.demo.jws_session10_bai4.entity.Promotion;
import com.example.demo.jws_session10_bai4.repository.OrderRepository;
import com.example.demo.jws_session10_bai4.repository.PromotionRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner seedData(PromotionRepository promotionRepository, OrderRepository orderRepository) {
        return args -> {
            if (promotionRepository.count() == 0) {
                promotionRepository.save(new Promotion("SALE10", 10, true));
                promotionRepository.save(new Promotion("INACTIVE20", 20, false));
            }

            if (orderRepository.count() == 0) {
                orderRepository.save(new Order(100000.0, 0.0, 100000.0));
                orderRepository.save(new Order(250000.0, 0.0, 250000.0));
            }
        };
    }
}
