package org.example.b1.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.b1.dto.Cartdto;
import org.example.b1.entity.CartItem;
import org.example.b1.service.CartService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/cart")
public class CartController {
    private final CartService cartService;
    @PostMapping("/add")
    public ResponseEntity<Cartdto> addToCart(@Valid @RequestBody Cartdto cartdto) {
        CartItem cartItem = cartService.save(cartdto);
        Cartdto cartdto1 = new Cartdto();
        cartdto1.setProductId(cartItem.getProductId());
        cartdto1.setQuantity(cartItem.getQuantity());
        cartdto1.setUserId(cartItem.getUserId());
        return ResponseEntity.status(HttpStatus.CREATED).body(cartdto1);
    }
    @GetMapping("/{id}")
    public ResponseEntity<List<CartItem>> findById(@PathVariable String id){
        return ResponseEntity.ok(cartService.findByUserId(id));
    }

}
