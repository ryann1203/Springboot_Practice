package com.group.libraryapp.domain.fruit;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import java.time.LocalDate;
import java.util.Date;

@Entity
public class Fruit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String name;
    private LocalDate warehousingDate;
    private long price;
    private boolean isSold = false;

    protected Fruit() {}

    public Fruit(String name, LocalDate warehousingDate, long price) {
        this.name = name;
        this.warehousingDate = warehousingDate;
        this.price = price;
    }

    public long getId() {return id;}

    public long getPrice() {return price;}

    public LocalDate getWarehousingDate() {return warehousingDate;}

    public String getName() {return name;}

    //put으로 과일을 판매됐다고 기록하는 메소드
    public void updateFruitName(long id) {this.id = id;}

    //과일을 판매 상태로 변경하는 메소드: isSold 필드 값을 false에서 true로 변경한다.
    public void markAsSold() {this.isSold = true;}

    //과일의 현재 판매 상태를 저장
    public boolean isSold() {
        return this.isSold;
    }
}
