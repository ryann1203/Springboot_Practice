package com.group.libraryapp.domain.team;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import java.time.LocalDate;

@Entity
public class Team {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String teamname;
    private String memname;
    private String role;
    private LocalDate birthday;
    private LocalDate workStartDate;

    protected Team() {}

    public Team(String teamname) {
        this.teamname = teamname;
    }

    public Long getId() {
        return id;
    }

    public String getTeamname() {
        return teamname;
    }

}
