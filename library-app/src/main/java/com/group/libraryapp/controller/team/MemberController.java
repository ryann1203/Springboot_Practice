package com.group.libraryapp.controller.team;

import com.group.libraryapp.dto.team.request.MemberRequest;
import com.group.libraryapp.dto.team.response.MemberResponse;
import com.group.libraryapp.repository.team.MemberRepository;
import com.group.libraryapp.service.team.MemberService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class MemberController {

    private final MemberService memberService;

    public MemberController(MemberService memberService) {
        this.memberService = memberService;
    }

    @PostMapping("/api/v1/team/member")
    public void saveMem(@RequestBody MemberRequest request) {
        memberService.saveMem(request);
    }

    @GetMapping("/api/v1/team/member")
    public List<MemberResponse> getMembers() {
        return memberService.getMembers();
    }
}
