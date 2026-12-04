package org.example.scheduledevelop.schedule.repository;

import org.example.scheduledevelop.schedule.entity.Schedule;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ScheduleRepository extends JpaRepository<Schedule, Long> {
    Long id(Long id);
}
