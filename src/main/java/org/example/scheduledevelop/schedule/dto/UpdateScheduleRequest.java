package org.example.scheduledevelop.schedule.dto;

import lombok.Getter;
import org.example.scheduledevelop.schedule.entity.Schedule;

@Getter
public class UpdateScheduleRequest {
    private String scheduleTitle;
    private String scheduleContent;
}
