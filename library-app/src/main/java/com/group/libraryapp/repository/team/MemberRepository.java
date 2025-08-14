package com.group.libraryapp.repository.team;

import com.group.libraryapp.domain.team.Member;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MemberRepository extends JpaRepository<Member, Long> {

}
