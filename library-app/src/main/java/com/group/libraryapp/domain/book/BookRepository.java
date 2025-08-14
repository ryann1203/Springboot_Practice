package com.group.libraryapp.domain.book;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

//JpaRepository에서 Book 객체 뒤에 Long을 쓰는 이유 -> id 타입이 Long이었기 때문에.
public interface BookRepository extends JpaRepository<Book, Long> {
    Optional<Book> findByName(String name);

}
