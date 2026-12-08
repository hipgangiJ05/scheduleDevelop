package org.example.scheduledevelop.user.dto;

import lombok.Getter;

@Getter
public class LoginRequest {
    private String name;
    private String email;
    private String password;
}
