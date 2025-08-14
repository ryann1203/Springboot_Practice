package com.group.libraryapp.dto.team.response;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class TimeResponse {

    private LocalDateTime workStartTime;
    private LocalDateTime workEndTime;
    private Long workingMinutes;
    private LocalDate input;
    private Long id;
    private String date;

    public TimeResponse(LocalDateTime workStartTime, LocalDateTime workEndTime) {
        this.workStartTime = workStartTime;
        this.workEndTime = workEndTime;
    }

    public TimeResponse(Long workingMinutes) {
        this.workingMinutes = workingMinutes;
    }

    public TimeResponse(String date, Long workingMinutes) {
        this.date = date;
        this.workingMinutes = workingMinutes;
    }

    public LocalDateTime getWorkStartTime() {
        return workStartTime;
    }

    public Long getWorkingMinutes() {
        return workingMinutes;
    }

    public LocalDateTime getWorkEndTime() {
        return workEndTime;
    }

    public String getDate() {
        return date;
    }
}
