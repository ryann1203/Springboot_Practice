package com.group.libraryapp.dto.task.response;

public class FruitResponse {
    private long salesAmount;
    private long notSalesAmount;

    //생성자
    public FruitResponse(long salesAmount, long notSalesAmount) {
        this.salesAmount = salesAmount;
        this.notSalesAmount = notSalesAmount;
    }

    public long getSalesAmount() {
        return salesAmount;
    }

    public long getNotSalesAmount() {
        return notSalesAmount;
    }
}


