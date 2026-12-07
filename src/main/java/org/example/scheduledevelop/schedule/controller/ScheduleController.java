package org.example.scheduledevelop.schedule.controller;

import lombok.RequiredArgsConstructor;
import org.example.scheduledevelop.schedule.dto.*;
import org.example.scheduledevelop.schedule.service.ScheduleService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class ScheduleController {
    private final ScheduleService scheduleService;

    @PostMapping("/user/{userId}/schedules")
    public ResponseEntity<CreateScheduleResponse> save(@RequestBody CreateScheduleRequest request){
        return ResponseEntity.status(HttpStatus.CREATED).body(scheduleService.save(request));
    }

    @GetMapping("/user/{userId}/schedules")
    public ResponseEntity<List<GetScheduleResponse>> findAll() {
        return ResponseEntity.status(HttpStatus.OK).body(scheduleService.getAll());
    }

    @GetMapping("/user/{userId}/schedules/{schduleId}")
    public ResponseEntity<GetScheduleResponse> findOne(@PathVariable Long schduleId) {
        return ResponseEntity.status(HttpStatus.OK).body(scheduleService.getOne(schduleId));
    }

    @PutMapping("/user/{userId}/schedules/{schduleId}")
    public ResponseEntity<UpdateScheduleResponse> update(@PathVariable Long schduleId, @RequestBody UpdateScheduleRequest request) {
            return ResponseEntity.status(HttpStatus.OK).body(scheduleService.update(schduleId, request));
    }

    @DeleteMapping("/user/{userId}/schedules/{schduleId}")
    public ResponseEntity<Void> delete(@PathVariable Long schduleId) {
        scheduleService.delete(schduleId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
