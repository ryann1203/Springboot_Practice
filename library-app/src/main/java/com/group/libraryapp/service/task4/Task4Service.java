//package com.group.libraryapp.service.task4;
//
//import com.group.libraryapp.dto.task.request.FruitRequest;
//import com.group.libraryapp.dto.task.response.FruitResponse;
//import com.group.libraryapp.repository.task4.Task4Repository;
//import org.springframework.jdbc.core.JdbcTemplate;
//import org.springframework.stereotype.Service;
//
//@Service
//public class Task4Service {
//    private final Task4Repository task4Repository;
//
//    public Task4Service(Task4Repository task4Repository) {
//        this.task4Repository = task4Repository;
//    }
//
//    public void updateFruit(FruitRequest request) {
//        boolean existsById = task4Repository.existsById(request.getId());
//        if (existsById) {
//            throw new IllegalArgumentException();
//        }
//
//        task4Repository.updateFruitName(request.getId());
//    }
//
//    public void saveFruit(FruitRequest request) {
//        task4Repository.saveFruit(request.getName(), request.getWarehousingDate(), request.getPrice());
//    }
//
//    public FruitResponse getFruit(String name) {
//        return task4Repository.getFruit(name);
//    }
//}
