package com.example.sentinel112.dto;

import com.example.sentinel112.enums.Role;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class AuthResponse {

    private String token;
    private Long userId;
    private  String name;
    private String email;
    private Role role;
}
