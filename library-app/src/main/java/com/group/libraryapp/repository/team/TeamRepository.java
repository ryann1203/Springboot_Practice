package com.group.libraryapp.repository.team;

import com.group.libraryapp.domain.fruit.Fruit;
import com.group.libraryapp.domain.team.Team;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TeamRepository extends JpaRepository<Team, Long> {

    Optional<Team> findByTeamname(String teamname);
}
