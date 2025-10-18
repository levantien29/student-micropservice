package com.example.api_gateway.Config;

import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Getter
@Setter
@Configuration
@ConfigurationProperties(prefix = "gateway.auth")

//lưu danh sách đường dẫn được bỏ qua xác thực jwt ttrong yaml
public class GatewayAuthProperties {
    private List<String> excludePaths = new ArrayList<>();
}