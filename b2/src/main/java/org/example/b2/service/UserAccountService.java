package org.example.b2.service;


import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.b2.dto.AccountDto;
import org.example.b2.dto.PaymentDto;
import org.example.b2.entity.Order;
import org.example.b2.entity.User;
import org.example.b2.entity.UserAccount;
import org.example.b2.repository.OrderRepository;
import org.example.b2.repository.UserAccountRepository;
import org.example.b2.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserAccountService {
    private final UserAccountRepository userAccountRepository;
    private final UserRepository userRepository;
    private final OrderRepository orderRepository;
    public UserAccount save(AccountDto accountDto) {
        User user=userRepository.findById(accountDto.getUserId()).orElse(null);
        if(user==null){
            log.warn("User not found");
            return null;
        }
        if (accountDto.getBalance()<1){
            log.warn("Balance is negative");
            return null;
        }
        UserAccount userAccount = new UserAccount();
        userAccount.setBalance(accountDto.getBalance());
        userAccount.setUser(user);
        return userAccountRepository.save(userAccount);
    }
    @Transactional
    public UserAccount payment(PaymentDto paymentDto) {
        try {
            UserAccount user = userAccountRepository
                    .findByUserId(paymentDto.getUserId());

            if (user == null) {
                log.warn("User not found");
                throw new RuntimeException("User not found");
            }


            Order order = orderRepository
                    .findById(paymentDto.getOrderId())
                    .orElseThrow(() -> {
                        log.warn("Order not found");
                        return new RuntimeException("Order not found");
                    });
            if (order.getTotalAmount() == 9999) {
                throw new RuntimeException("Đứt kết nối DB");
            }
            if (user.getBalance() < order.getTotalAmount()) {
                log.warn("Balance is negative");
                throw new RuntimeException("Insufficient balance");
            }

            user.setBalance(
                    user.getBalance() - order.getTotalAmount()
            );
            order.setStatus("PAID");
            orderRepository.save(order);
            return userAccountRepository.save(user);
        } catch (Exception e) {
            log.error("Payment failed: {}", e.getMessage(), e);
            throw new RuntimeException(e.getMessage());
        }
    }
}
