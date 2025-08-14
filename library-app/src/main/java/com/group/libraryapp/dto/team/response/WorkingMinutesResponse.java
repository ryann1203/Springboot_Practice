package com.group.libraryapp.dto.team.response;

import java.util.List;

public class WorkingMinutesResponse {
    private List<WorkingMinutesDetail> detail;
    private long sum;

    public WorkingMinutesResponse(List<WorkingMinutesDetail> detail, long sum) {
        this.detail = detail;
        this.sum = sum;
    }
    // getter
}

