package com.group.libraryapp.dto.task.request;

import java.time.LocalDate;
import java.util.Date;

public class FruitRequest {
    private int id;

    public long getId() {
        return id;
    }

    private String name;
    private LocalDate warehousingDate;
    private long price;

    public long getPrice() {
        return price;
    }

    public LocalDate getWarehousingDate() {
        return warehousingDate;
    }

    public String getName() {
        return name;
    }

    // 기본 생성자
    public FruitRequest() {}

    // Setter 메서드들
    public void setName(String name) {
        this.name = name;
    }

    public void setWarehousingDate(LocalDate warehousingDate) {
        this.warehousingDate = warehousingDate;
    }

    public void setPrice(long price) {
        this.price = price;
    }

}
