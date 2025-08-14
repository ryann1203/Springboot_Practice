package com.group.libraryapp.domain.team;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import java.time.LocalDate;

@Entity
public class Member {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String memname;
    private String teamname;
    private String role;
    private LocalDate birthday;
    private LocalDate workStartDate;

    public Member() {}

    public Long getId() {
        return id;
    }

    public Member(String teamname, String memname, String role, LocalDate birthday,
                LocalDate workStartDate) {
        this.teamname = teamname;
        this.memname = memname;
        this.birthday = birthday;
        this.role = role;
        this.workStartDate = workStartDate;
    }

    // 추가된 getter 메서드
    public String getMemname() {
        return memname;
    }

    public String getTeamname() {
        return teamname;
    }

    public String getRole() {
        return role;
    }

    public LocalDate getBirthday() {
        return birthday;
    }

    public LocalDate getWorkStartDate() {
        return workStartDate;
    }
}
