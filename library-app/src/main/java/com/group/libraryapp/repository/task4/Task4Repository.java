package com.group.libraryapp.repository.task4;

import com.group.libraryapp.dto.task.response.FruitResponse;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.Date;

public interface Task4Repository {

    boolean isFruitNotExist(long id);

    void updateFruitName(long id);

    void saveFruit(String name, Date date, long price);

    FruitResponse getFruit(String name);
}
