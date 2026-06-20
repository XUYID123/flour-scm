package com.flourscm.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.flourscm.common.constant.SecurityConstants;
import com.flourscm.dto.LoginRequestDTO;
import com.flourscm.entity.Customer;
import com.flourscm.entity.Employee;
import com.flourscm.exception.BusinessException;
import com.flourscm.mapper.CustomerMapper;
import com.flourscm.mapper.EmployeeMapper;
import com.flourscm.security.JwtTokenProvider;
import com.flourscm.security.LoginUser;
import com.flourscm.security.SecurityUtils;
import com.flourscm.service.AuthService;
import com.flourscm.vo.CurrentUserVO;
import com.flourscm.vo.LoginResponseVO;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final EmployeeMapper employeeMapper;
    private final CustomerMapper customerMapper;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;

    @Override
    public LoginResponseVO adminLogin(LoginRequestDTO requestDTO) {
        Employee employee = employeeMapper.selectOne(new LambdaQueryWrapper<Employee>()
                .eq(Employee::getUsername, requestDTO.getUsername())
                .eq(Employee::getDeleted, 0)
                .last("limit 1"));
        if (employee == null) {
            throw new BusinessException(401, "用户名或密码错误");
        }
        if (employee.getStatus() == null || employee.getStatus() != 1) {
            throw new BusinessException(403, "员工账号已禁用");
        }
        if (!SecurityConstants.ADMIN_ROLE_CODES.contains(employee.getRoleCode())) {
            throw new BusinessException(403, "该账号没有商家端登录权限");
        }
        validatePassword(requestDTO.getPassword(), employee.getPassword());
        LoginUser loginUser = buildLoginUser(
                employee.getId(),
                employee.getUsername(),
                employee.getRealName(),
                employee.getRoleCode(),
                SecurityConstants.USER_TYPE_EMPLOYEE
        );
        return buildLoginResponse(loginUser);
    }

    @Override
    public LoginResponseVO portalLogin(LoginRequestDTO requestDTO) {
        Customer customer = customerMapper.selectOne(new LambdaQueryWrapper<Customer>()
                .eq(Customer::getUsername, requestDTO.getUsername())
                .eq(Customer::getDeleted, 0)
                .last("limit 1"));
        if (customer == null) {
            throw new BusinessException(401, "用户名或密码错误");
        }
        if (customer.getStatus() == null || customer.getStatus() != 1) {
            throw new BusinessException(403, "客户账号已禁用");
        }
        validatePassword(requestDTO.getPassword(), customer.getPassword());
        LoginUser loginUser = buildLoginUser(
                customer.getId(),
                customer.getUsername(),
                customer.getCustomerName(),
                customer.getRoleCode(),
                SecurityConstants.USER_TYPE_CUSTOMER
        );
        return buildLoginResponse(loginUser);
    }

    @Override
    public CurrentUserVO adminCurrentUser() {
        LoginUser loginUser = SecurityUtils.getLoginUser();
        if (!SecurityConstants.USER_TYPE_EMPLOYEE.equals(loginUser.getUserType())) {
            throw new BusinessException(403, "当前账号不是商家身份用户");
        }
        return buildCurrentUser(loginUser);
    }

    @Override
    public CurrentUserVO portalCurrentUser() {
        LoginUser loginUser = SecurityUtils.getLoginUser();
        if (!SecurityConstants.USER_TYPE_CUSTOMER.equals(loginUser.getUserType())) {
            throw new BusinessException(403, "当前账号不是客户身份用户");
        }
        return buildCurrentUser(loginUser);
    }

    @Override
    public void logout() {
        // 当前阶段使用纯 JWT 无状态认证，退出登录由前端删除本地 Token 即可。
    }

    private void validatePassword(String rawPassword, String encodedPassword) {
        if (!passwordEncoder.matches(rawPassword, encodedPassword)) {
            throw new BusinessException(401, "用户名或密码错误");
        }
    }

    private LoginUser buildLoginUser(Long userId, String username, String displayName, String roleCode, String userType) {
        return LoginUser.builder()
                .userId(userId)
                .username(username)
                .displayName(displayName)
                .roleCode(roleCode)
                .userType(userType)
                .authorities(List.of(new SimpleGrantedAuthority("ROLE_" + roleCode)))
                .build();
    }

    private LoginResponseVO buildLoginResponse(LoginUser loginUser) {
        String token = jwtTokenProvider.createToken(loginUser);
        return LoginResponseVO.builder()
                .token(token)
                .tokenType("Bearer")
                .expiresIn(jwtTokenProvider.getExpireSeconds())
                .userId(loginUser.getUserId())
                .username(loginUser.getUsername())
                .displayName(loginUser.getDisplayName())
                .roleCode(loginUser.getRoleCode())
                .userType(loginUser.getUserType())
                .build();
    }

    private CurrentUserVO buildCurrentUser(LoginUser loginUser) {
        return CurrentUserVO.builder()
                .userId(loginUser.getUserId())
                .username(loginUser.getUsername())
                .displayName(loginUser.getDisplayName())
                .roleCode(loginUser.getRoleCode())
                .userType(loginUser.getUserType())
                .build();
    }
}