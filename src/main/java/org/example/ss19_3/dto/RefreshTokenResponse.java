package org.example.ss19_3.dto;

import java.time.Instant;

public class RefreshTokenResponse {

    private Long userId;
    private String token;
    private String deviceId;
    private Instant expiryDate;

    public RefreshTokenResponse(Long userId, String token, String deviceId, Instant expiryDate) {
        this.userId = userId;
        this.token = token;
        this.deviceId = deviceId;
        this.expiryDate = expiryDate;
    }

    public Long getUserId() {
        return userId;
    }

    public String getToken() {
        return token;
    }

    public String getDeviceId() {
        return deviceId;
    }

    public Instant getExpiryDate() {
        return expiryDate;
    }
}
