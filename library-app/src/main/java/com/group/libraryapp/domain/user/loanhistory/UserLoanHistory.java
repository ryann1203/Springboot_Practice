package com.group.libraryapp.domain.user.loanhistory;

import com.group.libraryapp.domain.user.User;

import javax.persistence.*;

@Entity
public class UserLoanHistory {

    @Id //이 Id는 javax.persistence를 써야한다.
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id = null;

    protected UserLoanHistory() {}

    @JoinColumn(nullable = false)
    @ManyToOne //대출 기록은 여러개이고, 그 대출 기록을 소유하는 사람은 한 명.
    //내가 n, 너가 1개.
    private User user;

    private String bookName;

    private boolean isReturn;

    public UserLoanHistory(User user, String bookName, boolean isReturn) {
        this.user = user;
        this.bookName = bookName;
        this.isReturn = false;
    }

    public UserLoanHistory(User user, String bookName) {
    }

    public void doReturn(){
        this.isReturn = true;
    }

    public String getBookName() {
        return this.bookName;
    }
}
