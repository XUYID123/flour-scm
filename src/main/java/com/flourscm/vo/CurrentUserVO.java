package com.flourscm.vo;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CurrentUserVO {

    private Long userId;
    private String username;
    private String displayName;
    private String roleCode;
    private String userType;
}
