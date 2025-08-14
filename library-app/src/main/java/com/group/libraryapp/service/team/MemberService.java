package com.group.libraryapp.service.team;

import com.group.libraryapp.domain.team.Member;
import com.group.libraryapp.domain.team.Team;
import com.group.libraryapp.dto.team.request.MemberRequest;
import com.group.libraryapp.dto.team.response.MemberResponse;
import com.group.libraryapp.repository.team.MemberRepository;
import com.group.libraryapp.repository.team.TeamRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MemberService {
    private final TeamRepository teamRepository;
    private final MemberRepository memberRepository;

    public MemberService(TeamRepository teamRepository, MemberRepository memberRepository) {
        this.teamRepository = teamRepository;
        this.memberRepository = memberRepository;
    }

    public void saveMem(MemberRequest request) {
        teamRepository.findByTeamname(request.getTeamname())
                        .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 팀입니다."));
        memberRepository.save(new Member(request.getTeamname(), request.getMemname(), request.getRole(),
                request.getBirthday(), request.getWorkStartDate()));
    }

    public List<MemberResponse> getMembers() {
        // findAll로 데이터베이스에 있는 모든 직원 정보를 가져온다.
        return memberRepository.findAll().stream()
                // 가져온 모든 직원 정보를 하나씩 순회하며 MemberResponse로 변환.
                .map(member -> new MemberResponse(
                        // 각 직원의 이름, 소속 팀, 역할, 생일, 입사일을 가져옴.
                        member.getMemname(),
                        member.getTeamname(),
                        member.getRole(),
                        member.getBirthday(),
                        member.getWorkStartDate()
                ))
                .collect(Collectors.toList()); //모든 MemberResponse 객체들을 하나의 리스트로 변환.
    }
}
