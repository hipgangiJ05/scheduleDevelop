package org.example.scheduledevelop.schedule.dto;

import lombok.Getter;
import org.example.scheduledevelop.schedule.controller.ScheduleController;
import org.example.scheduledevelop.schedule.entity.Schedule;
import org.example.scheduledevelop.user.entity.User;

import java.time.LocalDateTime;

@Getter
public class CreateScheduleResponse {
    private final Long id;
    private final User user;
    private final String scheduleTitle;
    private final String scheduleContent;
    private final LocalDateTime createAt;
    private final LocalDateTime updateAt;

    public CreateScheduleResponse(Long id, User user, String scheduleTitle, String scheduleContent, LocalDateTime createAt, LocalDateTime updateAt) {
        this.id = id;
        this.user = user;
        this.scheduleTitle = scheduleTitle;
        this.scheduleContent = scheduleContent;
        this.createAt = createAt;
        this.updateAt = updateAt;
    }
}
