package com.group.libraryapp.dto.team.request;

import java.time.LocalDate;

public class MemberRequest {

    private String teamname;
    private String memname;
    private String role;
    private LocalDate birthday;
    private LocalDate workStartDate;

    public String getTeamname() {
        return teamname;
    }

    public String getMemname() {
        return memname;
    }

    public LocalDate getWorkStartDate() {
        return workStartDate;
    }

    public LocalDate getBirthday() {
        return birthday;
    }

    public String getRole() {
        return role;
    }
}
