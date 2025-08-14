package com.group.libraryapp.service.book;

import com.group.libraryapp.domain.book.Book;
import com.group.libraryapp.domain.book.BookRepository;
import com.group.libraryapp.domain.user.User;
import com.group.libraryapp.domain.user.UserRepository;
import com.group.libraryapp.domain.user.loanhistory.UserLoanHistory;
import com.group.libraryapp.domain.user.loanhistory.UserLoanHistoryRepository;
import com.group.libraryapp.dto.book.request.BookCreateRequest;
import com.group.libraryapp.dto.book.request.BookLoanRequest;
import com.group.libraryapp.dto.book.request.BookReturnRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BookService {

    private final BookRepository bookRepository;
    private final UserLoanHistoryRepository userLoanHistoryRepository;
    private  final UserRepository userRepository;

    public BookService(BookRepository bookRepository,
                       UserLoanHistoryRepository userLoanHistoryRepository,
                       UserRepository userRepository){
        this.bookRepository = bookRepository;
        this.userLoanHistoryRepository = userLoanHistoryRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public void saveBook(BookCreateRequest request) {
        bookRepository.save(new Book(request.getName())); //생성자에 이름을 넣어서 Book 객체를 새로 만들고,
    }// 이 객체를 Book Repository.save에 넣어준다.

    @Transactional
    public void loanBook(BookLoanRequest request) {
        //1. 책 정보를 가져온다.
        Book book = bookRepository.findByName(request.getBookName())
                .orElseThrow(IllegalArgumentException::new);

        //2. 대출기록 정보를 확인해서 대출중인지 확인한다.
        //3. 만약에 확인했는데 대출 중이라면 예외를 발생시킨다.
        if (userLoanHistoryRepository.existsByBookNameAndIsReturn(book.getName(), false)) {
            // if문이 true면 대여 중인 책이 있고, false면 대여 중인 책이 없다.
            throw new IllegalArgumentException("대출중");
        }

        //4. 유저 정보를 가져온다.
        User user = userRepository.findByName(request.getUserName())
                .orElseThrow(IllegalArgumentException::new);
        user.loanBook(book.getName());

        // 이제 여까지 왔단 건 유저도 있고, 책도 있고, 대출중인 책도 아니다.
        // 빌릴 수 있다는 뜻!
        // 5. 유저 정보와 책 정보를 기반으로 UserLoanHistory를 저장한다. 당연히 첨 빌리니까 isReturn은 false이다.
        // 51번째 줄을 추가함으로써 57번째 줄은 지워도 됨.
        //userLoanHistoryRepository.save(new UserLoanHistory(user, book.getName(), false));
    } // 객체 저장.

    @Transactional
    public void returnBook(BookReturnRequest request) {
        User user = userRepository.findByName(request.getUserName())
                .orElseThrow(IllegalArgumentException::new);

        user.returnBook(request.getBookName());
        //userLoan어쩌구.save는 안해도 된다. Transactional을 사용하므로 한번에 감지하고 처리됨.
    }
}