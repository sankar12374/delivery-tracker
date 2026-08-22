package com.lastmile.deliverytracker.controller;

import com.lastmile.deliverytracker.dto.LoginRequest;
import com.lastmile.deliverytracker.dto.LoginResponse;
import com.lastmile.deliverytracker.dto.RegisterRequest;
import com.lastmile.deliverytracker.dto.RegisterResponse;
import com.lastmile.deliverytracker.entity.User;
import com.lastmile.deliverytracker.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public RegisterResponse register(
            @Valid @RequestBody RegisterRequest request
    ) {

        User user = authService.register(request);

        return new RegisterResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getRole()
        );
    }

    @PostMapping("/login")
    public LoginResponse login(
            @Valid @RequestBody LoginRequest request
    ) {

        User user = authService.login(request);

        String token = authService.generateToken(user);

return new LoginResponse(
        token,
        user.getId(),
        user.getName(),
        user.getEmail(),
        user.getRole()
);
    }
}