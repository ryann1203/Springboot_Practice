package com.group.libraryapp.controller.team;

import com.group.libraryapp.dto.team.request.TimeRequest;
import com.group.libraryapp.service.team.TimeService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TimeController {
    private final TimeService timeService;

    public TimeController(TimeService timeService) {
        this.timeService = timeService;
    }

    @PostMapping("/api/v1/workstart")
    public void workStart(@RequestBody TimeRequest request) {
        timeService.workStart(request);
    }

    @PostMapping("/api/v1/workend")
    public void workEnd(@RequestBody TimeRequest request) {
        timeService.workEnd(request);
    }
}
