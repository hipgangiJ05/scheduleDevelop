package org.example.scheduledevelop.schedule.dto;

import lombok.Getter;

@Getter
public class CreateScheduleRequest {
    private String userName;
    private String scheduleTitle;
    private String scheduleContent;
}
