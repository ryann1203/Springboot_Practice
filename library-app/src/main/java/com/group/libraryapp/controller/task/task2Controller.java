package com.group.libraryapp.controller.task;

import com.group.libraryapp.dto.task.request.Task2Request;
import com.group.libraryapp.dto.task.response.Task2Response;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class task2Controller {
    int sum = 0;

    @PostMapping("/api/v1/sum")
    public int addnum(@RequestBody Task2Request request) {
        for(int num : request.getNumbers()){
            sum += num;
        }
        return new Task2Response(sum).getAns();
    }
}
