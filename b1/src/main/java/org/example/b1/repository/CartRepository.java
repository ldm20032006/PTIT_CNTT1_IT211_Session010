package org.example.b1.repository;

import org.example.b1.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CartRepository extends JpaRepository<CartItem,Long> {
    @Query("select c from CartItem c where c.productId=:productId and c.userId=:userId")
    public CartItem findByProductIdAndUserId(@Param("productId") String productId,@Param("userId") String userId);
    @Query("select c from CartItem c where c.userId=:userId")
    public List<CartItem> findByUserId(String userId);
}
