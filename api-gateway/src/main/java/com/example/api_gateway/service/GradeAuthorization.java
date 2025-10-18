package com.example.api_gateway.service;

import org.springframework.http.HttpMethod;

import java.util.List;

public class GradeAuthorization {

    private static final String ADMIN = "ADMIN";
    private static final String TEACHER = "TEACHER";
    private static final String USER = "USER";

    public static boolean authorize(HttpMethod method, List<String> roles) {
        if (method == HttpMethod.GET) {
            return authorizeGet(roles);
        }

        if (method == HttpMethod.POST) {
            return authorizePost(roles);
        }

        if (method == HttpMethod.PUT || method == HttpMethod.PATCH) {
            return authorizePut(roles);
        }

        if (method == HttpMethod.DELETE) {
            return authorizeDelete(roles);
        }

        return false;
    }

    private static boolean authorizeGet(List<String> roles) {
        return roles.contains(ADMIN) ||
                roles.contains(TEACHER) ||
                roles.contains(USER);
    }

    private static boolean authorizePost(List<String> roles) {
        return roles.contains(ADMIN) || roles.contains(TEACHER);
    }

    private static boolean authorizePut(List<String> roles) {
        return roles.contains(ADMIN) || roles.contains(TEACHER);
    }

    private static boolean authorizeDelete(List<String> roles) {
        return roles.contains(ADMIN) || roles.contains(TEACHER);

    }
}