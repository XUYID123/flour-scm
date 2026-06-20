package com.flourscm.controller.client;

import com.flourscm.common.result.Result;
import com.flourscm.dto.LoginRequestDTO;
import com.flourscm.service.AuthService;
import com.flourscm.vo.CurrentUserVO;
import com.flourscm.vo.LoginResponseVO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/client/auth")
@RequiredArgsConstructor
public class ClientAuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public Result<LoginResponseVO> login(@Valid @RequestBody LoginRequestDTO requestDTO) {
        return Result.success(authService.clientLogin(requestDTO));
    }

    @GetMapping("/info")
    public Result<CurrentUserVO> info() {
        return Result.success(authService.clientCurrentUser());
    }

    @PostMapping("/logout")
    public Result<Void> logout() {
        authService.logout();
        return Result.success();
    }
}
