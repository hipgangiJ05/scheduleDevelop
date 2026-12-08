package org.example.scheduledevelop.schedule.dto;

import lombok.Getter;
import org.example.scheduledevelop.user.entity.User;

@Getter
public class CreateSchduleRequest {
    private User user;
    private String scheduleTitle;
    private String scheduleContent;
}
