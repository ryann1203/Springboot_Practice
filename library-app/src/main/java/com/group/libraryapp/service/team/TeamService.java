package com.group.libraryapp.service.team;

import com.group.libraryapp.domain.team.Member;
import com.group.libraryapp.domain.team.Team;
import com.group.libraryapp.dto.team.request.MemberRequest;
import com.group.libraryapp.dto.team.request.TeamRequest;
import com.group.libraryapp.dto.team.response.TeamResponse;
import com.group.libraryapp.repository.team.MemberRepository;
import com.group.libraryapp.repository.team.TeamRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TeamService {

    private final TeamRepository teamRepository;
    private final MemberRepository memberRepository;

    public TeamService(TeamRepository teamRepository, MemberRepository memberRepository) {
        this.teamRepository = teamRepository;
        this.memberRepository = memberRepository;
    }

    public void saveTeam(TeamRequest request) {
        teamRepository.save(new Team(request.getTeamname()));
    }

    public List<TeamResponse> getTeams() {
        List<Team> teams = teamRepository.findAll();
        List<Member> members = memberRepository.findAll();

        //모든 팀을 하나씩 순회한다.
        return teams.stream()
                // 각 팀을 'TeamResponse'의 형태로 변환한다.
                .map(team -> {
                    String managerName = members.stream()
                            .filter(member -> member.getTeamname().equals(team.getTeamname())
                            && "MANAGER".equals(member.getRole()))
                            .map(Member::getMemname)
                            .findFirst() //조건을 만족하는 요소 중 첫 번째 요소를 찾아 반환
                            .orElse(null);

                    // 모든 직원들 중 현재 팀에 속하는 직원 수를 계산한다.
                    long memberCount = members.stream()
                            .filter(member -> member.getTeamname().equals(team.getTeamname()))
                            .count();

                    // 위에서 찾은 정보들로 새로운 TeamResponse 객체를 만들어 반환한다.
                    return new TeamResponse(team.getTeamname(), managerName, memberCount);
                })
                .collect(Collectors.toList()); //모든 TeamResponse 객체들을 하나의 리스트로 반환.
    }

}
