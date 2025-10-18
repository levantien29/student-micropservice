package com.example.api_gateway.Config;

import com.example.api_gateway.Util.JwtUtils;
import com.example.api_gateway.Util.PathUtils;
import com.example.api_gateway.Util.ResponseUtils;
import com.example.api_gateway.service.AuthorizationService;
import io.jsonwebtoken.Claims;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Optional;

@Slf4j
@Component
public class JwtAuthenticationFilter extends AbstractGatewayFilterFactory<JwtAuthenticationFilter.Config> {

    private final GatewayAuthProperties authProperties;
    private final AuthorizationService authorizationService;
    private final String jwtSecret;

    public JwtAuthenticationFilter(
            GatewayAuthProperties authProperties,
            AuthorizationService authorizationService,
            @Value("${jwt.secret}") String jwtSecret
    ) {
        super(Config.class);
        this.authProperties = authProperties;
        this.authorizationService = authorizationService;
        this.jwtSecret = jwtSecret;
    }

    @Override
    public GatewayFilter apply(Config config) {
        return (exchange, chain) -> {
            String path = exchange.getRequest().getURI().getPath();
            HttpMethod method = exchange.getRequest().getMethod();
            log.debug("Processing request: {} {}", method, path);

            // Bỏ qua các path không cần xác thực
            if (PathUtils.isExcludedPath(path, authProperties.getExcludePaths())) {
                log.debug("Path {} is excluded from authentication", path);
                return chain.filter(exchange);
            }

            //Lấy token từ header
            String token = JwtUtils.extractToken(exchange);
            if (token == null) {
                log.warn("Missing token for path: {}", path);
                return ResponseUtils.unauthorized(exchange, "Missing Bearer token");
            }

            //Giải mã token và xác thực
            Claims claims = JwtUtils.validateToken(token, jwtSecret);
            if (claims == null) {
                log.warn("Invalid or expired token for path: {}", path);
                return ResponseUtils.unauthorized(exchange, "Invalid or expired token");
            }

            //Lấy roles từ token
            List<String> roles = Optional.ofNullable(claims.get("roles", List.class))
                    .orElse(List.of());

            //Kiểm tra quyền truy cập
            if (!authorizationService.authorize(path, method, roles)) {
                log.warn("Access denied for {} {} with roles: {}", method, path, roles);
                return ResponseUtils.forbidden(exchange, "Access denied: Insufficient permissions");
            }

            //Gắn thông tin user vào header để truyền sang service khác
            String userId = claims.getSubject();
            ServerWebExchange mutatedExchange = exchange.mutate()
                    .request(builder -> builder
                            .header("X-User-Id", userId)
                            .header("X-User-Roles", String.join(",", roles)))
                    .build();

            log.debug("✅ Authentication successful for user: {} with roles: {}", userId, roles);
            return chain.filter(mutatedExchange);
        };
    }

    public static class Config {}
}