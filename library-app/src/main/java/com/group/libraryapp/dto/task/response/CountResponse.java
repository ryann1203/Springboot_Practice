package com.group.libraryapp.dto.task.response;

public class CountResponse {
    private long count;

    public CountResponse() {}

    public CountResponse(long count) {
        this.count = count;
    }

    public long getCount() {
        return count;
    }
}
