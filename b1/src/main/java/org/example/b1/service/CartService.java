package org.example.b1.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.b1.dto.Cartdto;
import org.example.b1.entity.CartItem;
import org.example.b1.repository.CartRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class CartService {
    private final CartRepository cartRepository;
    public CartItem save(Cartdto cartdto){
        log.info("Saving cart item {}", cartdto);
        CartItem cartItem1=cartRepository.findByProductIdAndUserId(cartdto.getProductId(),cartdto.getUserId());
        if(cartItem1!=null){
            cartItem1.setQuantity(cartItem1.getQuantity()+cartdto.getQuantity());
            return cartRepository.save(cartItem1);
        }
        CartItem cartItem=new CartItem();
        cartItem.setProductId(cartdto.getProductId());
        cartItem.setUserId(cartdto.getUserId());
        cartItem.setQuantity(cartdto.getQuantity());
        return cartRepository.save(cartItem);
    }
    public List<CartItem> findByUserId(String userId){
        log.info("Finding cart items by userId {}", userId);
        return cartRepository.findByUserId(userId);
    }

}
