package com.group.libraryapp.domain.user;

import javax.persistence.*;

@Entity
public class User {

    @Id //이 필드는 아이디야~ 라고 알려줌. javax.persistence를 써야함.
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id = null;

    @Column(nullable = false, length = 20) // name varchar(20)
    private String name;

    private Integer age;

    protected User() { //JPA를 사용하기 위해서는 기본 생성자가 꼭 필요하다!
    }

    public User(String name, Integer age) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(String.format("잘못된 name(%s)이 들어왔습니다", name));
        }
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public Integer getAge() {
        return age;
    }

    public Long getId() {
        return id;
    }

    public void updateName(String name) {
        this.name = name;
    }

}

