package com.flourscm.security;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Data
@ConfigurationProperties(prefix = "app.security")
public class JwtProperties {

    private String jwtSecret = "change_me_please_change_me_please";
    private Long accessTokenExpireMinutes = 120L;
    private Long refreshTokenExpireDays = 15L;
}
