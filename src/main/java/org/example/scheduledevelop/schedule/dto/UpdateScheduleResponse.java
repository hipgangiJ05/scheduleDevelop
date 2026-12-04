package org.example.scheduledevelop.schedule.dto;

import lombok.Getter;
import org.example.scheduledevelop.schedule.entity.Schedule;

import java.time.LocalDateTime;

@Getter
public class UpdateScheduleResponse {
    private final Long id;
    private final String scheduleTitle;
    private final LocalDateTime updateAt;

    public UpdateScheduleResponse(Long id, String scheduleTitle, LocalDateTime updateAt) {
        this.id = id;
        this.scheduleTitle = scheduleTitle;
        this.updateAt = updateAt;
    }
}
