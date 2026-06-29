package com.ticketbooking.modules.auth.repository;

import java.util.Date;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.ticketbooking.modules.auth.entity.RefreshToken;
import com.ticketbooking.modules.user.entity.User;

public interface RefreshTokenRepository extends JpaRepository<RefreshToken, String> {
    Optional<RefreshToken> findByTokenIdAndRevokedFalse(String tokenId);

    @Modifying
    @Query("UPDATE RefreshToken r SET r.revoked = true WHERE r.tokenId = :tokenId AND r.revoked = false")
    int revokeByTokenId(@Param("tokenId") String tokenId);

    // Logout tất cả thiết bị — revoke hết token của 1 user
    @Modifying
    @Query("UPDATE RefreshToken rt SET rt.revoked = true WHERE rt.user = :user AND rt.revoked = false")
    void revokeAllByUser(@Param("user") User user);

    // Dọn dẹp token hết hạn (dùng cho scheduled job sau này)
    void deleteByExpiryTimeBefore(Date date);
}
