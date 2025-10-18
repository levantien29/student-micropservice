package com.example.auth_service.Service;

import java.time.Instant;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.auth_service.Config.JwtTokenProvider;
import com.example.auth_service.Dto.AuthResponse;
import com.example.auth_service.Dto.RefreshRequest;
import com.example.auth_service.Model.RefreshToken;
import com.example.auth_service.Model.User;
import com.example.auth_service.Repository.RefreshTokenRepository;
import com.example.auth_service.Repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final RefreshTokenRepository refreshTokenRepository;
    private final JwtTokenProvider jwtTokenProvider;

    @Value("${jwt.refresh-expiration-ms}")
    private long refreshTokenExpiration;

    public void saveRefreshToken(User user, String refreshToken, Instant createAt) {
        RefreshToken token = refreshTokenRepository.findByUser(user)
                .orElse(new RefreshToken());
        token.setUser(user);
        token.setToken(refreshToken);
        token.setExpiryDate(createAt.plusMillis(refreshTokenExpiration));
        refreshTokenRepository.save(token);
    }

    public User getUserByUsername(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User " + email + " not found"));
    }

    public ResponseEntity<?> refreshAccessToken(RefreshRequest request) {
        String refreshToken = request.getRefreshToken();
        Optional<RefreshToken> storedTokenOpt = refreshTokenRepository.findByToken(refreshToken);
        if (storedTokenOpt.isEmpty()) {
            return ResponseEntity.badRequest().body("Refresh token không tồn tại trong DB");
        }
        RefreshToken storedToken = storedTokenOpt.get();
        if (!jwtTokenProvider.validateToken(refreshToken)) {
            return ResponseEntity.badRequest().body("Refresh token không hợp lệ (signature sai hoặc bị sửa)");
        }
        if (storedToken.getExpiryDate().isBefore(Instant.now())) {
            return ResponseEntity.badRequest().body("Refresh token đã hết hạn");
        }
        User user = storedToken.getUser();
        String newAccessToken = jwtTokenProvider.generateAccessToken(user);
        return ResponseEntity.ok(new AuthResponse("Cập nhật Token thành công", newAccessToken, refreshToken));
    }
}
