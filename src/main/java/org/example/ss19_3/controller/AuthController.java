package org.example.ss19_3.controller;

import org.example.ss19_3.dto.CreateRefreshTokenRequest;
import org.example.ss19_3.dto.LogoutAllDevicesRequest;
import org.example.ss19_3.dto.LogoutRequest;
import org.example.ss19_3.dto.RefreshTokenResponse;
import org.example.ss19_3.entity.RefreshToken;
import org.example.ss19_3.service.RefreshTokenService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final RefreshTokenService refreshTokenService;

    public AuthController(RefreshTokenService refreshTokenService) {
        this.refreshTokenService = refreshTokenService;
    }

    @PostMapping("/refresh-token")
    public ResponseEntity<RefreshTokenResponse> createRefreshToken(@RequestBody CreateRefreshTokenRequest request) {
        RefreshToken refreshToken = refreshTokenService.createRefreshToken(request.getUserId(), request.getDeviceId());
        RefreshTokenResponse response = new RefreshTokenResponse(
                refreshToken.getUserId(),
                refreshToken.getToken(),
                refreshToken.getDeviceId(),
                refreshToken.getExpiryDate()
        );

        return ResponseEntity.ok(response);
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout(@RequestBody LogoutRequest request) {
        refreshTokenService.logoutCurrentDevice(request.getUserId(), request.getDeviceId());
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/logoutAllDevices")
    public ResponseEntity<Void> logoutAllDevices(@RequestBody LogoutAllDevicesRequest request) {
        refreshTokenService.logoutAllDevices(request.getUserId());
        return ResponseEntity.noContent().build();
    }
}
