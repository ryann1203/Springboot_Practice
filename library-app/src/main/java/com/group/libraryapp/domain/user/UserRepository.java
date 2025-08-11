package com.group.libraryapp.domain.user;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

//레포지토리 어노테이션이 없어도 JpaRepository를 상속한 것 만으로도 스프링 빈으로 관리가 된다.
public interface UserRepository extends JpaRepository<User, Long> {
    //<>에는  객체인 User, 그리고 User의 ID인 Long이 들어간다.
    Optional<User> findByName(String name);

}
