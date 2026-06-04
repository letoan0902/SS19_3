package org.example.ss19_3.repository;

import java.time.Instant;
import java.util.Optional;
import org.example.ss19_3.entity.RefreshToken;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long> {

    Optional<RefreshToken> findByToken(String token);

    void deleteByUserIdAndDeviceId(Long userId, String deviceId);

    void deleteByUserId(Long userId);

    void deleteByExpiryDateBefore(Instant now);
}
