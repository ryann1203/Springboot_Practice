package com.group.libraryapp.repository.book;

import org.springframework.stereotype.Repository;

import java.awt.print.Book;
import java.util.ArrayList;
import java.util.List;
@Repository
public class BookMemoryRepository implements BookRepository {
    //private final List<String> books = new ArrayList();
    //final : 불변성. 상속하지 못하고 변경하지 못한다.

    @Override
    public void saveBook() {
        System.out.println("MemoryRepository");
    }
}
