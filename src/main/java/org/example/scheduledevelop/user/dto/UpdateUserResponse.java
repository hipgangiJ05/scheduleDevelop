package org.example.scheduledevelop.user.dto;

import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class UpdateUserResponse {
    private final Long id;
    private final String name;
    private final String email;
    private final LocalDateTime updateAt;

    public UpdateUserResponse(Long id, String name, String email, LocalDateTime updateAt) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.updateAt = updateAt;
    }
}
