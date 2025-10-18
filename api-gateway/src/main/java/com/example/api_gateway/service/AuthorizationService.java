package com.example.api_gateway.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class AuthorizationService {

    public boolean authorize(String path, HttpMethod method, List<String> roles) {
        log.debug("Authorizing: {} {} with roles: {}", method, path, roles);

        if (path.startsWith("/api/student")) {
            return StudentAuthorization.authorize(method, roles);
        }

        if (path.startsWith("/api/teacher")) {
            return TeacherAuthorization.authorize(method, roles);
        }

        if (path.startsWith("/api/classroom")) {
            return ClassroomAuthorization.authorize(method, roles);
        }

        if (path.startsWith("/api/grade")) {
            return GradeAuthorization.authorize(method, roles);
        }

        if (path.startsWith("/api/subject")) {
            return SubjectAuthorization.authorize(method, roles);
        }
        if (path.startsWith("/api/score")) {
            return SubjectAuthorization.authorize(method, roles);
        }

        // Default: yêu cầu ít nhất một role
        return !roles.isEmpty();
    }

    /**
     * Kiểm tra user có role cụ thể không
     */
    public boolean hasRole(List<String> roles, String... requiredRoles) {
        for (String role : requiredRoles) {
            if (roles.contains(role)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Kiểm tra user có tất cả các role yêu cầu không
     */
    public boolean hasAllRoles(List<String> roles, String... requiredRoles) {
        for (String role : requiredRoles) {
            if (!roles.contains(role)) {
                return false;
            }
        }
        return true;
    }
}