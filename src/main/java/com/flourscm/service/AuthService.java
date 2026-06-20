package com.flourscm.service;

import com.flourscm.dto.LoginRequestDTO;
import com.flourscm.vo.CurrentUserVO;
import com.flourscm.vo.LoginResponseVO;

public interface AuthService {

    LoginResponseVO adminLogin(LoginRequestDTO requestDTO);

    LoginResponseVO portalLogin(LoginRequestDTO requestDTO);

    CurrentUserVO adminCurrentUser();

    CurrentUserVO portalCurrentUser();

    void logout();
}