package org.example.scheduledevelop.schedule.dto;

import lombok.Getter;
import org.example.scheduledevelop.schedule.controller.ScheduleController;
import org.example.scheduledevelop.schedule.entity.Schedule;

import java.time.LocalDateTime;

@Getter
public class CreateScheduleResponse {
    private final Long id;
    private final String userName;
    private final String scheduleTitle;
    private final String scheduleContent;
    private final LocalDateTime createAt;
    private final LocalDateTime updateAt;

    public CreateScheduleResponse(Long id, String userName, String scheduleTitle, String scheduleContent, LocalDateTime createAt, LocalDateTime updateAt) {
        this.id = id;
        this.userName = userName;
        this.scheduleTitle = scheduleTitle;
        this.scheduleContent = scheduleContent;
        this.createAt = createAt;
        this.updateAt = updateAt;
    }
}
