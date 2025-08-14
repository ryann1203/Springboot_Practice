package com.group.libraryapp.controller.team;

import com.group.libraryapp.dto.task.response.ListResponse;
import com.group.libraryapp.dto.team.request.MemberRequest;
import com.group.libraryapp.dto.team.request.TeamRequest;
import com.group.libraryapp.dto.team.response.TeamResponse;
import com.group.libraryapp.service.team.TeamService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class TeamController {
    private final TeamService teamService;

    public TeamController(TeamService teamService) {
        this.teamService = teamService;
    }

    @PostMapping("/api/v1/team")
    public void saveTeam(@RequestBody TeamRequest request) {
        teamService.saveTeam(request);
    }

    @GetMapping("/api/v1/team")
    public List<TeamResponse> getTeams() {
        return teamService.getTeams();
    }

}
