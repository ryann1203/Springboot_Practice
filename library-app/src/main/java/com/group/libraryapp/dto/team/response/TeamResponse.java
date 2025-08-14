package com.group.libraryapp.dto.team.response;

public class TeamResponse {

    private String name;
    private String manager;
    private long memberCount;

    public TeamResponse(String name, String manager, long memberCount) {
        this.name = name;
        this.manager = manager;
        this.memberCount = memberCount;
    }

    public String getName() {
        return name;
    }

    public String getManager() {
        return manager;
    }

    public long getMemberCount() {
        return memberCount;
    }
}