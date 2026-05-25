package org.example.b2.repository;

import org.example.b2.entity.UserAccount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface UserAccountRepository extends JpaRepository<UserAccount,Long> {
    @Query("select u from UserAccount u where u.user.id=:userId")
    public UserAccount findByUserId(@Param("userId") Long userId);
}
