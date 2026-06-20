package com.flourscm.controller.admin;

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
@RequestMapping("/admin/auth")
@RequiredArgsConstructor
public class AdminAuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public Result<LoginResponseVO> login(@Valid @RequestBody LoginRequestDTO requestDTO) {
        return Result.success(authService.adminLogin(requestDTO));
    }

    @GetMapping({"/me", "/info"})
    public Result<CurrentUserVO> me() {
        return Result.success(authService.adminCurrentUser());
    }

    @PostMapping("/logout")
    public Result<Void> logout() {
        authService.logout();
        return Result.success();
    }
}