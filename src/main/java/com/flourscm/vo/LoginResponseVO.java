package com.flourscm.vo;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class LoginResponseVO {

    private String token;
    private String tokenType;
    private Long expiresIn;
    private Long userId;
    private String username;
    private String displayName;
    private String roleCode;
    private String userType;
}
