package com.flourscm.service;

import com.flourscm.dto.LoginRequestDTO;
import com.flourscm.vo.CurrentUserVO;
import com.flourscm.vo.LoginResponseVO;

public interface AuthService {

    LoginResponseVO adminLogin(LoginRequestDTO requestDTO);

    LoginResponseVO clientLogin(LoginRequestDTO requestDTO);

    CurrentUserVO adminCurrentUser();

    CurrentUserVO clientCurrentUser();

    void logout();
}
