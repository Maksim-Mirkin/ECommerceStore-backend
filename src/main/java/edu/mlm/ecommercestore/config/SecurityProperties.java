package edu.mlm.ecommercestore.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.time.Duration;
import java.util.List;

@ConfigurationProperties(prefix = "app.security")
public record SecurityProperties(List<String> allowedOrigins, Duration jwtTtl) {
}
