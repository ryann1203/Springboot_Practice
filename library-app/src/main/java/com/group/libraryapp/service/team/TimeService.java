package com.group.libraryapp.service.team;

import com.group.libraryapp.domain.team.Time;
import com.group.libraryapp.dto.task.response.ListResponse;
import com.group.libraryapp.dto.team.request.TimeRequest;
import com.group.libraryapp.dto.team.response.TimeResponse;
import com.group.libraryapp.dto.team.response.WorkingMinutesDetail;
import com.group.libraryapp.dto.team.response.WorkingMinutesResponse;
import com.group.libraryapp.repository.team.TimeRepository;
import org.springframework.stereotype.Service;

import java.time.*;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class TimeService {
    private final TimeRepository timeRepository;

    public TimeService(TimeRepository timeRepository) {
        this.timeRepository = timeRepository;
    }

    public void workStart(TimeRequest request) {
        Long memId = request.getMemId();

        LocalDateTime now = LocalDateTime.now();

        Time timeRecord = new Time(memId, now);

        timeRepository.save(timeRecord);
    }

    public void workEnd(TimeRequest request) {
        Long memId = request.getMemId();

        //아직 종료 시간이 기록되지 않은 가장 최근의 근무 시작 기록을 찾아서, 현재 시간 저장
        Time latestStartTime = timeRepository.findFirstByMemIdAndWorkEndTimeIsNullOrderByWorkStartTimeDesc(memId);
        if (latestStartTime != null) {
            latestStartTime.setWorkEndTime(LocalDateTime.now());
            timeRepository.save(latestStartTime);
        }
    }

    public TimeResponse getWorkingMinutes(LocalDateTime workStartTime, LocalDateTime workEndTime) {
        LocalTime start = workStartTime.toLocalTime();
        LocalTime end = workEndTime.toLocalTime();
        Duration diff = Duration.between(start, end);
        long workingMinutes = diff.toMinutes();

        return new TimeResponse(workingMinutes);
    }

    public WorkingMinutesResponse listTime(String yearMonth, Long id) {
        YearMonth ym = YearMonth.parse(yearMonth);
        LocalDateTime startOfMonth = ym.atDay(1).atStartOfDay();
        LocalDateTime endOfMonth = ym.atEndOfMonth().atTime(23,59,59);

        List<Time> timeList = timeRepository.findByMemIdAndWorkStartTimeBetween(id, startOfMonth, endOfMonth);

        Map<LocalDate, Long> dailyWorkingMinutes = new HashMap<>();

        for (Time time : timeList) {
            if (time.getWorkStartTime() != null && time.getWorkEndTime() != null) {
                long minutes = ChronoUnit.MINUTES.between(time.getWorkStartTime(), time.getWorkEndTime());
                LocalDate date = time.getWorkStartTime().toLocalDate();

                //해당 날짜의 총 근무 시간을 저장한다.(분 단위, minutes를 value로.)
                dailyWorkingMinutes.put(date, minutes);
            }
        }

        // 결과 DTO 리스트로 변환
        List<WorkingMinutesDetail> detailList = new ArrayList<>();
        long totalMinutes = 0;
        for (Map.Entry<LocalDate, Long> entry : dailyWorkingMinutes.entrySet()) {
            detailList.add(new WorkingMinutesDetail(entry.getKey().toString(), entry.getValue()));
            totalMinutes += entry.getValue();
        }

        return new WorkingMinutesResponse(detailList, totalMinutes);
    }
}
