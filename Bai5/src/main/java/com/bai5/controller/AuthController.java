package com.bai5.controller;


import com.bai5.dto.LoginRequest;
import com.bai5.dto.LogoutRequest;
import com.bai5.dto.RefreshTokenRequest;
import com.bai5.dto.RevokeRequest;
import com.bai5.service.AuthService;
import com.bai5.service.RefreshTokenService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;
    private final RefreshTokenService refreshTokenService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }

    @PostMapping("/refresh")
    public ResponseEntity<?> refresh(@RequestBody RefreshTokenRequest request) {
        return ResponseEntity.ok(authService.refresh(request.getRefreshToken()));
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout(@RequestBody LogoutRequest request) {
        refreshTokenService.revokeToken(request.getRefreshToken());

        return ResponseEntity.ok("Logged out");
    }

    @PostMapping("/revoke")
    public ResponseEntity<?> revoke(@RequestBody RevokeRequest request) {
        refreshTokenService.revokeAllUserTokens(request.getUserId());

        return ResponseEntity.ok("All tokens revoked");
    }
}