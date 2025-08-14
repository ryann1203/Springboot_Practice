package com.group.libraryapp.domain.team;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class Time {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long memId;
    private LocalDateTime workStartTime;
    private LocalDateTime workEndTime;

    protected Time() {}

    public Time(LocalDateTime workStartTime) {
        this.workStartTime = workStartTime;
    }

    public Time(Long memId, LocalDateTime now) {
        this.memId = memId;
        this.workStartTime = now;
    }

    public Long getId() {
        return id;
    }

    public Long getMemId() {
        return memId;
    }

    public LocalDateTime getWorkStartTime() {
        return workStartTime;
    }

    public LocalDateTime getWorkEndTime() {
        return workEndTime;
    }

    public void setWorkEndTime(LocalDateTime now) {
        this.workEndTime = workEndTime;
    }
}
