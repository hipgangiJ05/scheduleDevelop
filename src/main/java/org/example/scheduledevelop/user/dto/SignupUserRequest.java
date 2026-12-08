package org.example.scheduledevelop.user.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;

@Getter
public class SignupUserRequest {
    @NotBlank
    private String name;
    private String email;
    @Size(min = 8, message = "비밀번호는 8자 이상이어야 합니다.")
    private String password;
}
