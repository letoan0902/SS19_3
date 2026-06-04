package org.example.ss19_3.service;

import java.time.Duration;
import java.time.Instant;
import java.util.UUID;
import org.example.ss19_3.entity.RefreshToken;
import org.example.ss19_3.repository.RefreshTokenRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

@Service
public class RefreshTokenService {

    private final RefreshTokenRepository refreshTokenRepository;
    private final Duration refreshTokenDuration = Duration.ofDays(7);

    public RefreshTokenService(RefreshTokenRepository refreshTokenRepository) {
        this.refreshTokenRepository = refreshTokenRepository;
    }

    @Transactional
    public RefreshToken createRefreshToken(Long userId, String deviceId) {
        String resolvedDeviceId = StringUtils.hasText(deviceId) ? deviceId : UUID.randomUUID().toString();

        RefreshToken refreshToken = new RefreshToken();
        refreshToken.setUserId(userId);
        refreshToken.setDeviceId(resolvedDeviceId);
        refreshToken.setToken(UUID.randomUUID().toString());
        refreshToken.setExpiryDate(Instant.now().plus(refreshTokenDuration));

        return refreshTokenRepository.save(refreshToken);
    }

    @Transactional
    public void logoutCurrentDevice(Long userId, String deviceId) {
        refreshTokenRepository.deleteByUserIdAndDeviceId(userId, deviceId);
    }

    @Transactional
    public void logoutAllDevices(Long userId) {
        refreshTokenRepository.deleteByUserId(userId);
    }

    @Transactional
    public void removeExpiredRefreshTokens() {
        refreshTokenRepository.deleteByExpiryDateBefore(Instant.now());
    }
}
