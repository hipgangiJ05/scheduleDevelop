package org.example.scheduledevelop.user.dto;

import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class GetUserResponse {
    private final Long id;
    private final String name;
    private final String email;
    private final LocalDateTime createAt;
    private final LocalDateTime updateAt;

    public GetUserResponse(Long id, String userName, String email, LocalDateTime createAt, LocalDateTime updateAt) {
        this.id = id;
        this.name = userName;
        this.email = email;
        this.createAt = createAt;
        this.updateAt = updateAt;
    }
}
