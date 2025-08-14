package com.group.libraryapp.repository.team;

import com.group.libraryapp.domain.team.Time;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface TimeRepository extends JpaRepository<Time, Long> {
    Time findFirstByMemIdAndWorkEndTimeIsNullOrderByWorkStartTimeDesc(Long memId);
    List<Time> findByMemIdAndWorkStartTimeBetween(Long memId, LocalDateTime start, LocalDateTime end);

}
