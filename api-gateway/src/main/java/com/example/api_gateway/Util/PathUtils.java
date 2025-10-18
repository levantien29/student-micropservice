package com.example.api_gateway.Util;

import org.springframework.util.AntPathMatcher;

import java.util.List;

public class PathUtils {
    private static final AntPathMatcher matcher = new AntPathMatcher();

    // Kiểm tra path có nằm trong danh sách exclude không
    public static boolean isExcludedPath(String path, List<String> excludePaths) {
        for (String pattern : excludePaths) {
            if (matcher.match(pattern, path)) {
                return true;
            }
        }
        return false;
    }
}