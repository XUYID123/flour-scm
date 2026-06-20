package com.flourscm.common.constant;

import java.util.Set;

public final class SecurityConstants {

    public static final String TOKEN_PREFIX = "Bearer ";
    public static final String TOKEN_HEADER = "Authorization";

    public static final String USER_TYPE_EMPLOYEE = "EMPLOYEE";
    public static final String USER_TYPE_CUSTOMER = "CUSTOMER";

    public static final Set<String> ADMIN_ROLE_CODES = Set.of("ADMIN", "WAREHOUSE", "FINANCE");

    private SecurityConstants() {
    }
}
