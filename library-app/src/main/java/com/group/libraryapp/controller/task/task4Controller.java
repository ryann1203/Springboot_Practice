package com.group.libraryapp.controller.task;

//import com.group.libraryapp.dto.task2.request.FruitCreateRequest;
import com.group.libraryapp.dto.task.request.FruitRequest;
import com.group.libraryapp.dto.task.response.CountResponse;
import com.group.libraryapp.dto.task.response.FruitResponse;
import com.group.libraryapp.dto.task.response.ListResponse;
import com.group.libraryapp.service.task4.FruitService;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;

import java.sql.Date;
import java.util.List;

@RestController
public class task4Controller {

    private final FruitService fruitService;

    public task4Controller(FruitService fruitService) {
        this.fruitService = fruitService;
    }

    @PostMapping("/api/v1/fruit")
    public void saveFruit(@RequestBody FruitRequest request) {
        // LocalDate → java.sql.Date 변환
        //일단 주석! Date sqlDate = Date.valueOf(request.getWarehousingDate());
        fruitService.saveFruit(request);
    }

    @PutMapping("/api/v1/fruit")
    public void updateFruit(@RequestBody FruitRequest request) {
        fruitService.updateFruit(request);
    }

    @GetMapping("/api/v1/fruit/stat")
    public FruitResponse statFruit(@RequestParam("name") String name) {
        return fruitService.salesFruit(name);
    }

    @GetMapping("/api/v1/fruit/count")
    public CountResponse countFruit(@RequestParam("name") String name) {
        return fruitService.countFruit(name);
    }

    @GetMapping("/api/v1/fruit/list")
    public List<ListResponse> listFruit(
            @RequestParam("option") String option,
            @RequestParam("price") long price
    ) {
        return fruitService.listFruit(option, price);
    }
}

