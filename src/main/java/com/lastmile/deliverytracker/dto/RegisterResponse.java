package com.lastmile.deliverytracker.dto;

import com.lastmile.deliverytracker.enums.Role;

public class RegisterResponse {

    private Long userId;
    private String name;
    private String email;
    private Role role;

    public RegisterResponse(
            Long userId,
            String name,
            String email,
            Role role
    ) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.role = role;
    }

    public Long getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public Role getRole() {
        return role;
    }
}