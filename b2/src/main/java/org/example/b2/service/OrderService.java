package org.example.b2.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.b2.dto.OrderDto;
import org.example.b2.entity.Order;
import org.example.b2.entity.User;
import org.example.b2.repository.OrderRepository;
import org.example.b2.repository.UserRepository;
import org.springframework.data.domain.jaxb.SpringDataJaxb;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
@Slf4j
public class OrderService {
    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    public Order createOrder(OrderDto orderDto) {
        log.info("Order create");
        Order order = new Order();
        User user=userRepository.findById(orderDto.getUserId()).orElse(null);
        if(user==null){
            log.warn("User not found");
            return null;
        }
        order.setUser(user);
        order.setStatus("PENDING");
        order.setTotalAmount(orderDto.getTotalPrice());
        return orderRepository.save(order);
    }
}
