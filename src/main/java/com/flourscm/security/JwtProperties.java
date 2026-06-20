package com.flourscm.security;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Data
@ConfigurationProperties(prefix = "app.security")
public class JwtProperties {

    private String jwtSecret = "flour-scm-jwt-secret-key-for-default-env-2026";
    private Long accessTokenExpireMinutes = 120L;
    private Long refreshTokenExpireDays = 15L;
}

