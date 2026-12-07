package org.example.scheduledevelop.schedule.dto;

import lombok.Getter;
import org.example.scheduledevelop.user.entity.User;

@Getter
public class CreateScheduleRequest {
    private User user;
    private String scheduleTitle;
    private String scheduleContent;
}
