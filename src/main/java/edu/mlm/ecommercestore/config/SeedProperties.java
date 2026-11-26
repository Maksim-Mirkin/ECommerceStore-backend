package edu.mlm.ecommercestore.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app.seed")
public record SeedProperties(boolean demoUsersEnabled, String adminPassword, String customerPassword) {
}
