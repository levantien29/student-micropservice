package com.example.auth_service.Controller;

import java.time.Instant;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.auth_service.Config.JwtTokenProvider;
import com.example.auth_service.Dto.AuthResponse;
import com.example.auth_service.Dto.LoginRequest;
import com.example.auth_service.Dto.RefreshRequest;
import com.example.auth_service.Dto.RegisterRequest;
import com.example.auth_service.Model.User;
import com.example.auth_service.Service.AuthService;
import com.example.auth_service.Service.UserService;
import com.example.auth_service.exception.BadRequestException;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Validated
@Slf4j
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final AuthService authService;
    private final JwtTokenProvider jwtTokenProvider;
    private final UserService userService;

    @PostMapping("/register/user")
    public ResponseEntity<String> registerUser(@Valid @RequestBody RegisterRequest request) {
        try {
            userService.registerUser(request.getEmail(), request.getPassword());
            log.info("User [{}] registered successfully at {}", request.getEmail(), Instant.now());
            return ResponseEntity.status(HttpStatus.CREATED).body("Đăng ký thành công");

        } catch (IllegalArgumentException e) {
            throw new BadRequestException("email", e.getMessage());
        } catch (Exception e) {
            log.error("Unexpected error during registration for [{}]: {}", request.getEmail(), e.getMessage(), e);
            throw e;
        }
    }

    @PostMapping("/register/teacher")
    public ResponseEntity<String> registerTeacher(@Valid @RequestBody RegisterRequest request) {
        try {
            userService.registerTeacher(request.getEmail(), request.getPassword());
            log.info("User [{}] registered successfully at {}", request.getEmail(), Instant.now());
            return ResponseEntity.status(HttpStatus.CREATED).body("Đăng ký thành công");

        } catch (IllegalArgumentException e) {
            throw new BadRequestException("email", e.getMessage());
        } catch (Exception e) {
            log.error("Unexpected error during registration for [{}]: {}", request.getEmail(), e.getMessage(), e);
            throw e;
        }
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            request.getEmail(),
                            request.getPassword()));
            User user = authService.getUserByUsername(request.getEmail());
            String accessToken = jwtTokenProvider.generateAccessToken(user);
            String refreshToken = jwtTokenProvider.generateRefreshToken(user);
            authService.saveRefreshToken(user, refreshToken, Instant.now());
            return ResponseEntity.ok(
                    new AuthResponse("Đăng nhập thành công", accessToken, refreshToken));
        } catch (BadCredentialsException e) {
            throw new BadRequestException("email", "Email hoặc mật khẩu không đúng");
        }
    }

    @PostMapping("/refresh")
    public ResponseEntity<AuthResponse> refresh(@Valid @RequestBody RefreshRequest request) {
        try {
            ResponseEntity<?> response = authService.refreshAccessToken(request);
            if (response.getStatusCode().is2xxSuccessful()) {
                log.info("Access token refreshed successfully at {}", Instant.now());
                return ResponseEntity.ok((AuthResponse) response.getBody());
            } else {
                throw new BadRequestException("refreshToken", "Không thể làm mới token");
            }
        } catch (Exception e) {
            log.error("Error while refreshing token: {}", e.getMessage(), e);
            throw e;
        }
    }
}

