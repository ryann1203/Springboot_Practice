package com.group.libraryapp.dto.task.request;

import java.time.LocalDate;
import java.util.Date;

public class FruitRequest {
    private int id;

    public int getId() {
        return id;
    }

    private String name;
    private Date warehousingDate;
    private long price;

    public long getPrice() {
        return price;
    }

    public Date getWarehousingDate() {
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

    public void setWarehousingDate(Date warehousingDate) {
        this.warehousingDate = warehousingDate;
    }

    public void setPrice(long price) {
        this.price = price;
    }

}
