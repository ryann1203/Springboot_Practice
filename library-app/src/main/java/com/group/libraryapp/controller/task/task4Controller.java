package com.group.libraryapp.controller.task;

//import com.group.libraryapp.dto.task2.request.FruitCreateRequest;
import com.group.libraryapp.dto.task.request.FruitRequest;
import com.group.libraryapp.dto.task.response.FruitResponse;
import com.group.libraryapp.service.task4.Task4Service;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;

import java.sql.Date;
import java.util.List;

@RestController
public class task4Controller {

    private final Task4Service task4Service;

    public task4Controller(Task4Service task4Service) {
        this.task4Service = task4Service;
    }

    @PostMapping("/api/v1/fruit")
    public void saveFruit(@RequestBody FruitRequest request) {
        // LocalDate → java.sql.Date 변환
        //일단 주석! Date sqlDate = Date.valueOf(request.getWarehousingDate());
        task4Service.saveFruit(request);
    }

    @PutMapping("/api/v1/fruit")
    public void updateFruit(@RequestBody FruitRequest request) {
        task4Service.updateFruit(request);
    }

    @GetMapping("/api/v1/fruit/stat")
    public FruitResponse statFruit(@RequestParam("name") String name) {
        return task4Service.getFruit(name);
    }
}

